package com.vtu.cyberawareness.rule;

import com.vtu.cyberawareness.dto.MatchedIndicator;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Pure lexical and structural URL inspector.
 * Never connects to, resolves, fetches, or executes the submitted URL.
 */
@Component
public class UrlRuleEngine {

    private static final Pattern IPV4_PATTERN =
            Pattern.compile("^(?:\\d{1,3}\\.){3}\\d{1,3}$");

    private static final Pattern ENCODED_OBFUSCATION_PATTERN =
            Pattern.compile("(%[0-9a-fA-F]{2}){3,}");

    private static final Set<String> SHORTENERS = Set.of(
            "bit.ly", "tinyurl.com", "t.co", "goo.gl", "ow.ly", "is.gd",
            "buff.ly", "cutt.ly", "rb.gy", "shorturl.at", "tiny.cc"
    );

    private static final Set<String> HIGH_RISK_TLDS = Set.of(
            ".xyz", ".top", ".tk", ".ml", ".ga", ".cf", ".gq", ".click", ".buzz", ".work", ".loan"
    );

    private static final List<String> BRAND_OR_SENSITIVE_TOKENS = List.of(
            "kyc", "verify", "update-pan", "pan-update", "aadhaar", "upi",
            "sbi", "hdfc", "icici", "axis", "paytm", "phonepe", "gpay",
            "refund", "challan", "epfo", "incometax", "login", "secure-account"
    );

    public record UrlEvaluation(int cappedScore, List<MatchedIndicator> indicators) {}

    public UrlEvaluation evaluate(String rawUrl) {
        String trimmed = rawUrl == null ? "" : rawUrl.trim();
        String lower = trimmed.toLowerCase(Locale.ROOT);
        List<MatchedIndicator> indicators = new ArrayList<>();

        String normalizedForParse = (lower.startsWith("http://") || lower.startsWith("https://"))
                ? trimmed
                : "http://" + trimmed;

        String host = extractHostSafely(normalizedForParse);
        String lowerHost = host.toLowerCase(Locale.ROOT);

        if (!lowerHost.isEmpty() && (IPV4_PATTERN.matcher(lowerHost).matches() || lowerHost.contains(":"))) {
            indicators.add(new MatchedIndicator(
                    "URL-01", "PHISHING",
                    "URL host is an IP address instead of a domain name",
                    25,
                    "Legitimate banks and government portals rarely ask users to log in via raw IP addresses."
            ));
        }

        if (trimmed.length() > 75) {
            indicators.add(new MatchedIndicator(
                    "URL-02", "PHISHING",
                    "Unusually long URL (" + trimmed.length() + " characters)",
                    10,
                    "Phishing links often pad query parameters or subdomains to hide the real destination."
            ));
        }

        if (lower.contains("@")) {
            indicators.add(new MatchedIndicator(
                    "URL-03", "PHISHING",
                    "Contains '@' symbol in URL",
                    25,
                    "Text before '@' in a URL can mislead readers while the browser connects to the host after '@'."
            ));
        }

        if (SHORTENERS.stream().anyMatch(s -> lowerHost.equals(s) || lowerHost.endsWith("." + s))) {
            indicators.add(new MatchedIndicator(
                    "URL-04", "PHISHING",
                    "Uses a URL shortener (" + lowerHost + ")",
                    10,
                    "Shortened URLs hide the final destination domain; treat unsolicited short links with caution."
            ));
        }

        if (lowerHost.contains("xn--")) {
            indicators.add(new MatchedIndicator(
                    "URL-05", "PHISHING",
                    "Uses Punycode / IDN prefix ('xn--')",
                    20,
                    "Attackers sometimes use lookalike international characters (homographs) disguised with 'xn--'."
            ));
        }

        long dotCount = lowerHost.chars().filter(ch -> ch == '.').count();
        if (dotCount >= 3 && !IPV4_PATTERN.matcher(lowerHost).matches()) {
            indicators.add(new MatchedIndicator(
                    "URL-06", "PHISHING",
                    "Multiple subdomains detected (" + dotCount + " dots in host)",
                    10,
                    "Extra subdomains like 'bank.verify.example.com' can mimic trusted brand names."
            ));
        }

        if (HIGH_RISK_TLDS.stream().anyMatch(lowerHost::endsWith)) {
            indicators.add(new MatchedIndicator(
                    "URL-07", "PHISHING",
                    "Uses a top-level domain frequently abused in spam/phishing",
                    15,
                    "Check carefully whether the organisation officially uses this domain extension."
            ));
        }

        if (lower.endsWith(".apk") || lower.contains(".apk?")) {
            indicators.add(new MatchedIndicator(
                    "URL-08", "MALICIOUS_APPS",
                    "Direct Android APK download link",
                    30,
                    "Downloading .apk files from links instead of official app stores carries high malware risk."
            ));
        }

        List<String> matchedTokens = BRAND_OR_SENSITIVE_TOKENS.stream()
                .filter(lower::contains)
                .toList();
        if (!matchedTokens.isEmpty()) {
            indicators.add(new MatchedIndicator(
                    "URL-09", "PHISHING",
                    "Contains sensitive or impersonation keywords: " + String.join(", ", matchedTokens),
                    15,
                    "Scam URLs commonly combine brand or KYC/refund terms with unrelated domains."
            ));
        }

        if (lower.startsWith("http://") && !matchedTokens.isEmpty()) {
            indicators.add(new MatchedIndicator(
                    "URL-10", "PHISHING",
                    "Insecure HTTP scheme combined with sensitive keywords",
                    15,
                    "Legitimate login, KYC, and payment portals use HTTPS encryption."
            ));
        }

        if (ENCODED_OBFUSCATION_PATTERN.matcher(trimmed).find()) {
            indicators.add(new MatchedIndicator(
                    "URL-11", "PHISHING",
                    "Heavy percent-encoding obfuscation detected",
                    10,
                    "Repeated hex encoding (%XX) is sometimes used to disguise keywords or redirects."
            ));
        }

        int total = indicators.stream().mapToInt(MatchedIndicator::points).sum();
        int capped = Math.min(total, 100);
        return new UrlEvaluation(capped, indicators);
    }

    private String extractHostSafely(String urlString) {
        try {
            URI uri = URI.create(urlString);
            if (uri.getHost() != null) {
                return uri.getHost();
            }
        } catch (IllegalArgumentException ignored) {
            // Fall back to lightweight manual extraction for malformed demo inputs
        }
        String withoutScheme = urlString.replaceFirst("^[a-zA-Z]+://", "");
        int slashIdx = withoutScheme.indexOf('/');
        String authority = slashIdx >= 0 ? withoutScheme.substring(0, slashIdx) : withoutScheme;
        int atIdx = authority.lastIndexOf('@');
        String hostPort = atIdx >= 0 ? authority.substring(atIdx + 1) : authority;
        int colonIdx = hostPort.indexOf(':');
        return colonIdx >= 0 ? hostPort.substring(0, colonIdx) : hostPort;
    }
}
