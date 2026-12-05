package com.vtu.cyberawareness.rule;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class UrlRuleEngineTest {

    private final UrlRuleEngine engine = new UrlRuleEngine();

    @ParameterizedTest(name = "URL case {index}: {0} -> minScore={1}, maxScore={2}")
    @CsvSource({
            "https://www.onlinesbi.sbi/, 0, 19",
            "https://cybercrime.gov.in/, 0, 19",
            "https://www.cert-in.org.in/, 0, 19",
            "https://www.wikipedia.org/wiki/Phishing, 0, 19",
            "https://vtu.ac.in/en/examination/, 0, 19",
            "http://192.168.1.45/login, 25, 100",
            "http://10.0.0.12/verify-kyc, 50, 100",
            "https://sbi.co.in@evil-phish.xyz/login, 50, 100",
            "https://bit.ly/3xFakeKyc, 10, 49",
            "https://tinyurl.com/update-upi-now, 20, 100",
            "https://xn--sbi-9ta.com/login, 35, 100",
            "https://sbi.kyc.verify.portal.example.com/update, 25, 100",
            "https://fast-loan-offer.xyz/claim, 15, 49",
            "https://portal.example.com/downloads/RTO_Challan.apk, 45, 100",
            "http://bank-kyc-verify-now.top/aadhaar, 40, 100",
            "https://example.com/path/%76%65%72%69%66%79/kyc, 25, 100",
            "https://very-long-suspicious-domain.example.com/account/session/verification/step1/confirm/details/now/submit, 10, 49",
            "http://paytm-cashback-claim.click/upi, 40, 100",
            "https://hdfc-pan-update.tk/verify, 30, 100",
            "htp://malformed-host/verify-pan, 15, 49"
    })
    void evaluateTwentySyntheticUrls(String url, int minExpectedScore, int maxExpectedScore) {
        UrlRuleEngine.UrlEvaluation result = engine.evaluate(url);
        assertTrue(result.cappedScore() >= minExpectedScore && result.cappedScore() <= maxExpectedScore,
                "Unexpected score " + result.cappedScore() + " for URL: " + url);
        assertTrue(result.cappedScore() <= 100);
    }

    @Test
    void capsScoreAtOneHundredEvenWhenManyRulesMatch() {
        String extremeUrl = "http://192.168.0.1/sbi@verify.kyc.update-pan.xyz/login/RTO_Challan.apk?token=%61%62%63%64&pad=12345678901234567890";
        UrlRuleEngine.UrlEvaluation result = engine.evaluate(extremeUrl);
        assertEquals(100, result.cappedScore());
        assertFalse(result.indicators().isEmpty());
    }
}
