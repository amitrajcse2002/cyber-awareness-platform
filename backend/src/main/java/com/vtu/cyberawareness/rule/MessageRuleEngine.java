package com.vtu.cyberawareness.rule;

import com.vtu.cyberawareness.dto.MatchedIndicator;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Pure rule-based message inspector for phishing, digital-arrest coercion,
 * and malicious-app / screen-share lures.
 */
@Component
public class MessageRuleEngine {

    private static final Pattern OTP_PIN_PATTERN = Pattern.compile(
            "\\b(otp|pin|cvv|password|passcode|mpin|upi\\s*pin|net\\s*banking)\\b",
            Pattern.CASE_INSENSITIVE
    );

    private static final Pattern URGENCY_THREAT_PATTERN = Pattern.compile(
            "(account\\s+(will\\s+be\\s+)?(blocked|suspended|frozen|deactivated)|(kyc|pan|aadhaar)\\s*(is\\s+)?(expired|pending|update|suspended)|within\\s+\\d+\\s*(hours?|hrs?|minutes?|mins?)|immediate\\s+action|electricity\\s+(will\\s+be\\s+)?disconnected|last\\s+warning)",
            Pattern.CASE_INSENSITIVE
    );

    private static final Pattern DIGITAL_ARREST_PATTERN = Pattern.compile(
            "(digital\\s+arrest|cyber\\s*crime\\s*cell|cbi\\b|ncb\\b|trai\\b|ed\\s+notice|money\\s+laundering|illegal\\s+parcel|fedex\\s+parcel|customs\\s+seized|arrest\\s+warrant|fir\\s+registered|stay\\s+on\\s+(video|skype)\\s+call|verification\\s+account|clear\\s+your\\s+name)",
            Pattern.CASE_INSENSITIVE
    );

    private static final Pattern MALICIOUS_APP_PATTERN = Pattern.compile(
            "(\\.apk\\b|unknown\\s+sources|anydesk|teamviewer|quicksupport|rustdesk|screen\\s*shar(e|ing)|install\\s+(this|the)\\s+app|download\\s+apk)",
            Pattern.CASE_INSENSITIVE
    );

    private static final Pattern REWARD_LURE_PATTERN = Pattern.compile(
            "(congratulations|you\\s+(have\\s+)?won|lottery|cashback|free\\s+gift|lucky\\s+winner|claim\\s+your\\s+(prize|reward|bonus)|unclaimed\\s+refund)",
            Pattern.CASE_INSENSITIVE
    );

    private static final Pattern SECRECY_OR_PRESSURE_PATTERN = Pattern.compile(
            "(do\\s+not\\s+(tell|inform|share\\s+with)\\s+(anyone|family|police)|keep\\s+(this\\s+)?confidential|transfer\\s+(immediately|now)|pay\\s+fine\\s+now)",
            Pattern.CASE_INSENSITIVE
    );

    private static final Pattern EMBEDDED_URL_PATTERN = Pattern.compile(
            "(https?://\\S+|www\\.\\S+|\\b(bit\\.ly|tinyurl\\.com|t\\.co|rb\\.gy|cutt\\.ly)/\\S+|\\b[a-z0-9-]+\\.(xyz|top|tk|ml|ga|cf|gq|click)\\S*)",
            Pattern.CASE_INSENSITIVE
    );

    public record MessageEvaluation(int cappedScore, List<MatchedIndicator> indicators) {}

    public MessageEvaluation evaluate(String rawMessage) {
        String text = rawMessage == null ? "" : rawMessage.trim();
        String lower = text.toLowerCase(Locale.ROOT);
        List<MatchedIndicator> indicators = new ArrayList<>();

        if (OTP_PIN_PATTERN.matcher(lower).find()) {
            indicators.add(new MatchedIndicator(
                    "MSG-01", "PHISHING",
                    "Requests or mentions OTP, PIN, CVV, or password",
                    30,
                    "Banks, UPI apps, and government agencies never ask you to share OTPs, PINs, or passwords."
            ));
        }

        if (DIGITAL_ARREST_PATTERN.matcher(lower).find()) {
            indicators.add(new MatchedIndicator(
                    "MSG-02", "DIGITAL_ARREST",
                    "Contains Digital Arrest / fake law-enforcement coercion terms",
                    35,
                    "Law enforcement agencies in India do not conduct 'digital arrests' or demand verification transfers over calls."
            ));
        }

        if (MALICIOUS_APP_PATTERN.matcher(lower).find()) {
            indicators.add(new MatchedIndicator(
                    "MSG-03", "MALICIOUS_APPS",
                    "Promotes .apk sideloading or remote screen-sharing apps",
                    30,
                    "Installing .apk files from messages or sharing your screen via AnyDesk/TeamViewer lets scammers steal OTPs and money."
            ));
        }

        if (URGENCY_THREAT_PATTERN.matcher(lower).find()) {
            indicators.add(new MatchedIndicator(
                    "MSG-04", "PHISHING",
                    "Uses urgency or account-blocking/disconnection threats",
                    15,
                    "Artificial deadlines pressure victims into acting quickly without verifying through official apps or helplines."
            ));
        }

        if (REWARD_LURE_PATTERN.matcher(lower).find()) {
            indicators.add(new MatchedIndicator(
                    "MSG-05", "PHISHING",
                    "Promises unexpected prize, lottery, refund, or cashback",
                    10,
                    "Unexpected reward messages are common lures to collect fees, UPI approvals, or personal details."
            ));
        }

        if (SECRECY_OR_PRESSURE_PATTERN.matcher(lower).find()) {
            indicators.add(new MatchedIndicator(
                    "MSG-06", "DIGITAL_ARREST",
                    "Demands secrecy or immediate payment/transfer",
                    20,
                    "Scammers isolate targets from family or friends and demand instant transfers before verification."
            ));
        }

        Matcher urlMatcher = EMBEDDED_URL_PATTERN.matcher(text);
        if (urlMatcher.find()) {
            indicators.add(new MatchedIndicator(
                    "MSG-07", "PHISHING",
                    "Contains an embedded web link",
                    10,
                    "Inspect any link inside a message separately or visit the official website directly instead of tapping."
            ));
        }

        int total = indicators.stream().mapToInt(MatchedIndicator::points).sum();
        int capped = Math.min(total, 100);
        return new MessageEvaluation(capped, indicators);
    }
}
