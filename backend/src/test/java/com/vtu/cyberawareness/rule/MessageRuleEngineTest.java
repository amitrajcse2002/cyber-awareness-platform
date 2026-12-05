package com.vtu.cyberawareness.rule;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class MessageRuleEngineTest {

    private final MessageRuleEngine engine = new MessageRuleEngine();

    @ParameterizedTest(name = "Message case {index}: expected band [{1}, {2}]")
    @CsvSource({
            "'Hello team, our VTU project review meeting is tomorrow at 10 AM in Lab 2.', 0, 19",
            "'Please submit the assignment before Friday evening. Thank you.', 0, 19",
            "'Urgent: please bring your college ID card for the seminar tomorrow.', 0, 19",
            "'Your package from Bengaluru bookstore has been delivered at the gate.', 0, 19",
            "'Happy birthday! Wishing you a great year ahead.', 0, 19",
            "'Share your OTP immediately to stop your bank account from being blocked within 2 hours.', 45, 100",
            "'Dear customer, your KYC is expired. Click http://sbi-kyc.xyz and enter UPI PIN.', 50, 100",
            "'This is CBI Cyber Crime Cell. A FedEx parcel in your Aadhaar is seized. Stay on Skype video call for digital arrest.', 35, 100",
            "'TRAI notice: your SIM will be disconnected in 2 hours. Do not tell anyone and transfer money to verification account.', 50, 100",
            "'Install RTO_Challan.apk from this link http://challan-pay.xyz/app.apk to view fine.', 40, 100",
            "'Download AnyDesk and share the 9-digit code so customer support can refund your cashback.', 40, 100",
            "'Enable unknown sources and install BankSupport.apk to avoid account suspended alert.', 45, 100",
            "'Congratulations! You have won a lottery prize. Click bit.ly/claim-prize to claim your reward.', 20, 100",
            "'Electricity will be disconnected tonight at 9 PM. Pay fine now or share CVV.', 45, 100",
            "'Your PAN update is pending. Enter netbanking password at http://pan-verify.top', 50, 100",
            "'Keep this confidential. Do not inform your family. Transfer immediately to clear your name in money laundering FIR.', 55, 100",
            "'Use TeamViewer or QuickSupport for instant KYC verification and share your mpin.', 60, 100",
            "'You received an unclaimed refund! Click www.refund-offer.click to claim cashback.', 20, 100",
            "'Last warning: your account will be frozen in 30 minutes unless you confirm OTP.', 45, 100",
            "'Reminder: never share your password or PIN with anyone.', 15, 49"
    })
    void evaluateTwentySyntheticMessages(String message, int minExpectedScore, int maxExpectedScore) {
        MessageRuleEngine.MessageEvaluation result = engine.evaluate(message);
        assertTrue(result.cappedScore() >= minExpectedScore && result.cappedScore() <= maxExpectedScore,
                "Unexpected score " + result.cappedScore() + " for message: " + message);
        assertTrue(result.cappedScore() <= 100);
    }

    @Test
    void detectsDigitalArrestAndSecrecyIndicators() {
        String scam = "CBI officer calling: your parcel is seized for money laundering. Stay on video call, do not tell family, transfer immediately.";
        MessageRuleEngine.MessageEvaluation result = engine.evaluate(scam);
        assertTrue(result.cappedScore() >= 50);
        assertTrue(result.indicators().stream().anyMatch(i -> "DIGITAL_ARREST".equals(i.category())));
    }
}
