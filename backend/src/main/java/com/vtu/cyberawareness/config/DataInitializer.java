package com.vtu.cyberawareness.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vtu.cyberawareness.model.AdminUser;
import com.vtu.cyberawareness.model.AwarenessContent;
import com.vtu.cyberawareness.model.QuizQuestion;
import com.vtu.cyberawareness.model.SurveyQuestion;
import com.vtu.cyberawareness.repository.AdminUserRepository;
import com.vtu.cyberawareness.repository.AwarenessContentRepository;
import com.vtu.cyberawareness.repository.QuizQuestionRepository;
import com.vtu.cyberawareness.repository.SurveyQuestionRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AwarenessContentRepository awarenessRepo;
    private final SurveyQuestionRepository surveyRepo;
    private final QuizQuestionRepository quizRepo;
    private final AdminUserRepository adminRepo;
    private final PasswordEncoder passwordEncoder;
    private final ObjectMapper objectMapper;

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:Admin@123}")
    private String adminPassword;

    public DataInitializer(
            AwarenessContentRepository awarenessRepo,
            SurveyQuestionRepository surveyRepo,
            QuizQuestionRepository quizRepo,
            AdminUserRepository adminRepo,
            PasswordEncoder passwordEncoder,
            ObjectMapper objectMapper
    ) {
        this.awarenessRepo = awarenessRepo;
        this.surveyRepo = surveyRepo;
        this.quizRepo = quizRepo;
        this.adminRepo = adminRepo;
        this.passwordEncoder = passwordEncoder;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        seedAdmin();
        if (awarenessRepo.count() == 0) {
            seedAwarenessContent();
        }
        if (surveyRepo.count() == 0) {
            seedSurveyQuestions();
        }
        if (quizRepo.count() == 0) {
            seedQuizQuestions();
        }
    }

    private void seedAdmin() {
        if (adminRepo.findByUsername(adminUsername).isEmpty()) {
            AdminUser admin = new AdminUser();
            admin.setUsername(adminUsername);
            admin.setPasswordHash(passwordEncoder.encode(adminPassword));
            admin.setRole("ROLE_ADMIN");
            adminRepo.save(admin);
        }
    }

    private void seedAwarenessContent() throws Exception {
        saveAwareness(
                "Spotting Phishing Links & Fake Bank Domains",
                "PHISHING",
                "Learn how attackers imitate trusted banks and UPI apps using lookalike domain names.",
                "Phishing messages imitate banks, telecom providers, or payment apps to steal your net-banking credentials, card numbers, or OTPs. Attackers register lookalike domains or insert brand names as subdomains before an unrelated domain.",
                List.of(
                        "Misspelled or hyphenated domains like sbi-kyc-verify.xyz instead of the bank's official domain",
                        "Links containing '@' symbols or raw IP addresses such as http://192.168.1.25/login",
                        "Shortened URLs (bit.ly, tinyurl) attached to urgent financial alerts"
                ),
                List.of(
                        "Type the official website URL manually or use your bank's verified mobile app",
                        "Check the root domain carefully before entering any password or OTP",
                        "Report suspicious phishing links or financial fraud at cybercrime.gov.in"
                ),
                "https://www.cert-in.org.in/s2cMainServlet?VLCODE=CIAD-2024-0050&pageid=PUBVLNOTES02"
        );

        saveAwareness(
                "Urgent KYC, PAN & Electricity Disconnection Scams",
                "PHISHING",
                "Recognise fake SMS threats claiming your bank KYC, PAN, or power connection will stop tonight.",
                "Fraudsters send bulk SMS or WhatsApp alerts claiming your bank account, SIM card, or electricity meter will be deactivated within hours unless you click a link or call a personal mobile number.",
                List.of(
                        "Deadlines such as 'within 2 hours' or 'tonight at 9:30 PM'",
                        "Messages sent from ordinary 10-digit mobile numbers instead of official sender IDs",
                        "Requests to share OTP, ATM PIN, or debit card expiry/CVV to 'complete KYC'"
                ),
                List.of(
                        "Do not call personal numbers listed inside unexpected disconnection messages",
                        "Verify KYC status inside your official banking app or electricity provider portal",
                        "Never share an OTP—an OTP is used to authorise a transaction, not stop one"
                ),
                "https://www.cert-in.org.in/PDF/CSH_Booklet25.pdf"
        );

        saveAwareness(
                "UPI Collect-Request & QR Code Payment Traps",
                "PHISHING",
                "Understand why you never enter your UPI PIN to receive money.",
                "Scammers pretending to be buyers on marketplaces or customer-care agents send a UPI 'Collect Request' or QR code claiming you must scan and enter your PIN to receive a refund or prize.",
                List.of(
                        "Someone asking you to scan a QR code or approve a request to RECEIVE money",
                        "Messages promising cashback, lottery winnings, or refunds via a payment link",
                        "Pressure to enter your UPI PIN quickly before the 'refund expires'"
                ),
                List.of(
                        "Remember the golden rule: UPI PIN is ONLY needed to SEND money, never to receive it",
                        "Decline unexpected collect requests inside your UPI app immediately",
                        "Call 1930 immediately if an unauthorised UPI debit occurs"
                ),
                "https://cybercrime.gov.in/"
        );

        saveAwareness(
                "Fake Delivery, Courier & Traffic Challan Links",
                "PHISHING",
                "Stay cautious of unexpected parcel-delivery fee and e-challan SMS links.",
                "Attackers impersonate courier companies or traffic police, claiming a small fee is pending or a challan was issued, leading to credential-harvesting forms or malicious downloads.",
                List.of(
                        "Unexpected courier tracking links asking for a small ₹10–₹50 card payment",
                        "Traffic e-challan links hosted on non-government domains instead of parivahan.gov.in",
                        "Forms asking for full card details and OTP for a tiny re-delivery fee"
                ),
                List.of(
                        "Verify traffic challans only on official government portals (parivahan.gov.in)",
                        "Track parcels directly on the courier or shopping app where you placed the order",
                        "Ignore delivery SMS messages when you have not ordered anything"
                ),
                "https://www.cert-in.org.in/"
        );

        saveAwareness(
                "What Is a 'Digital Arrest' Scam?",
                "DIGITAL_ARREST",
                "Know why Indian police, CBI, TRAI, and Customs never arrest or interrogate citizens via video call.",
                "In a Digital Arrest scam, callers impersonate CBI, Narcotics Control Bureau (NCB), TRAI, Customs, or local police. They claim a parcel containing drugs, fake passports, or illegal SIM cards was linked to your Aadhaar, demand you stay on a continuous video call, and pressure you to pay money into a 'government verification account'.",
                List.of(
                        "Pre-recorded IVR claims your mobile number will be disconnected in 2 hours by TRAI",
                        "Caller switches to Skype/WhatsApp video in fake police uniform with forged logos",
                        "Threats of immediate arrest unless you transfer funds to 'prove innocence' or 'verify accounts'"
                ),
                List.of(
                        "Disconnect the call immediately—no Indian law-enforcement agency conducts digital arrests",
                        "Never transfer money for 'RBI/police verification' or 'bail' over a phone call",
                        "Inform family members immediately and report extortion attempts at 1930 or cybercrime.gov.in"
                ),
                "https://cybercrime.gov.in/"
        );

        saveAwareness(
                "Psychological Pressure & Secrecy Tactics in Video Scams",
                "DIGITAL_ARREST",
                "Spot how scammers isolate victims by demanding confidentiality and continuous surveillance.",
                "Digital arrest scammers rely on panic and isolation. They show forged Supreme Court orders or FIRs containing your name, instruct you not to inform your family or friends ('national security secrecy'), and keep you on video call for hours so you cannot verify the claim.",
                List.of(
                        "Orders like 'Do not tell your parents or friends, this is confidential'",
                        "Fake arrest warrants or RBI notices sent as PDFs over WhatsApp",
                        "Demands to keep your camera on continuously while visiting your bank or using net banking"
                ),
                List.of(
                        "Break isolation immediately—speak to a family member, faculty member, or local police station",
                        "Official notices are never served exclusively as threats on WhatsApp video calls",
                        "Block the caller and preserve screenshots/call logs to submit on cybercrime.gov.in"
                ),
                "https://www.cert-in.org.in/"
        );

        saveAwareness(
                "Fake Parcel, Aadhaar & SIM Misuse Claims",
                "DIGITAL_ARREST",
                "Verify claims about illegal couriers or SIM cards safely without engaging the caller.",
                "Scammers often begin with a fake courier alert ('FedEx/DHL parcel from Mumbai to Taiwan seized by Customs') or a telecom alert claiming multiple SIMs were issued on your Aadhaar.",
                List.of(
                        "Callers claiming they are transferring your call directly to 'Mumbai Cyber Crime' or 'CBI'",
                        "Asking you to read out your Aadhaar number, bank balances, or investment details",
                        "Claiming your bank accounts will be frozen unless audited via an instant transfer"
                ),
                List.of(
                        "Hang up instead of letting an unknown caller 'transfer' you to another alleged officer",
                        "Check your SIMs independently only via the official Government Sanchar Saathi portal",
                        "Never share bank balances or Aadhaar details with unverified callers"
                ),
                "https://cybercrime.gov.in/"
        );

        saveAwareness(
                "Why WhatsApp '.apk' Files Are Dangerous",
                "MALICIOUS_APPS",
                "Understand the risk of installing Android APK files sent in chats instead of official app stores.",
                "Scammers distribute malicious Android packages disguised as 'WeddingInvitation.apk', 'RTO_Challan.apk', 'PM_Yojana.apk', or 'BankSupport.apk'. Once installed, these apps silently read incoming SMS messages—including bank OTPs—and forward them to attackers.",
                List.of(
                        "Files ending in .apk shared via WhatsApp, Telegram, or SMS links",
                        "Prompts asking you to enable 'Install unknown apps' or 'Install from unknown sources'",
                        "Apps asking for SMS, Contacts, and Notification permissions right after installation"
                ),
                List.of(
                        "Never download or open .apk files received through messaging apps",
                        "Install apps strictly from Google Play Store or Apple App Store",
                        "Enable Google Play Protect and keep 'Install unknown apps' turned OFF"
                ),
                "https://www.cert-in.org.in/PDF/CSH_Booklet25.pdf"
        );

        saveAwareness(
                "Remote Screen-Sharing Scams (AnyDesk / TeamViewer)",
                "MALICIOUS_APPS",
                "Protect your device from fraudsters posing as customer support asking you to share your screen.",
                "Fake customer-care executives (for banks, e-commerce refunds, or hotel bookings) ask users to install legitimate remote-support apps such as AnyDesk, TeamViewer, or QuickSupport and share the 9-digit pairing code. With screen access, scammers view OTPs and guide victims into transferring funds.",
                List.of(
                        "Any caller asking you to install AnyDesk, TeamViewer, QuickSupport, or RustDesk for a refund",
                        "Requests to share a 9-digit remote-access code or turn on screen sharing during a call",
                        "Instructions to open your UPI or banking app while screen sharing is active"
                ),
                List.of(
                        "Customer support never needs remote control of your phone to send a refund",
                        "Uninstall unused remote-access apps and never share pairing codes with strangers",
                        "If compromised, turn off internet/Wi-Fi immediately, uninstall the app, and call 1930"
                ),
                "https://www.cert-in.org.in/s2cMainServlet?VLCODE=CIAD-2024-0050&pageid=PUBVLNOTES02"
        );

        saveAwareness(
                "Checking App Permissions & Fake Loan / Utility Apps",
                "MALICIOUS_APPS",
                "Review dangerous permissions like Accessibility, SMS access, and Contacts before trusting an app.",
                "Predatory loan apps and malicious utilities abuse unnecessary permissions—such as Contacts, Gallery, Location, and Accessibility Services—to harvest personal data for blackmail or automated clicks.",
                List.of(
                        "A flashlight, wallpaper, or calculator app requesting Contacts, SMS, or Microphone access",
                        "Loan apps promising instant approval without standard verification, outside RBI-regulated lenders",
                        "Requests to grant 'Accessibility Service' permission to third-party apps"
                ),
                List.of(
                        "Check developer name, download history, and critical reviews before installing",
                        "Deny SMS, Contacts, and Accessibility permissions unless strictly required",
                        "Report predatory or malicious apps via Google Play and cybercrime.gov.in"
                ),
                "https://www.cert-in.org.in/PDF/CSH_Booklet25.pdf"
        );
    }

    private void saveAwareness(
            String title,
            String category,
            String summary,
            String body,
            List<String> redFlags,
            List<String> preventionSteps,
            String sourceUrl
    ) throws Exception {
        AwarenessContent item = new AwarenessContent();
        item.setTitle(title);
        item.setCategory(category);
        item.setSummary(summary);
        item.setBody(body);
        item.setRedFlagsJson(objectMapper.writeValueAsString(redFlags));
        item.setPreventionStepsJson(objectMapper.writeValueAsString(preventionSteps));
        item.setSourceUrl(sourceUrl);
        awarenessRepo.save(item);
    }

    private void seedSurveyQuestions() throws Exception {
        saveSurvey(1, "Which age group do you belong to?",
                List.of("Below 18", "18–25", "26–40", "Above 40"));
        saveSurvey(2, "How often do you use UPI or other online payment services?",
                List.of("Daily", "Weekly", "Occasionally", "Never"));
        saveSurvey(3, "Have you heard of phishing?",
                List.of("Yes", "No", "Not sure"));
        saveSurvey(4, "Can you identify a suspicious website link?",
                List.of("Yes", "No", "Not sure"));
        saveSurvey(5, "Have you received a suspicious SMS, WhatsApp message or email?",
                List.of("Yes", "No", "Prefer not to say"));
        saveSurvey(6, "Are you aware of digital-arrest scams?",
                List.of("Yes", "No", "Heard of them"));
        saveSurvey(7, "Do you check app permissions and the source before installing an application?",
                List.of("Always", "Sometimes", "Never"));
        saveSurvey(8, "Would you verify an urgent payment request through a separate trusted channel?",
                List.of("Always", "Sometimes", "Never"));
        saveSurvey(9, "Do you know how to report a cyber financial fraud in India?",
                List.of("Yes", "No", "Not sure"));
        saveSurvey(10, "Would you use a website that explains warning signs in suspicious messages and URLs?",
                List.of("Yes", "No", "Maybe"));
        saveSurvey(11, "What online-safety topic concerns you most?",
                List.of("UPI fraud", "Fake links", "Account takeover", "Digital-arrest scams", "Malicious apps", "Other"));
        saveSurvey(12, "Would you attend a short cybersecurity awareness session?",
                List.of("Yes", "No", "Maybe"));
    }

    private void saveSurvey(int order, String text, List<String> options) throws Exception {
        SurveyQuestion q = new SurveyQuestion();
        q.setDisplayOrder(order);
        q.setQuestionText(text);
        q.setQuestionType("SINGLE_CHOICE");
        q.setOptionsJson(objectMapper.writeValueAsString(options));
        q.setActive(true);
        surveyRepo.save(q);
    }

    private void seedQuizQuestions() throws Exception {
        saveQuiz(1, "PHISHING",
                "You receive an SMS saying your bank account will be blocked in 2 hours unless you click a shortened link (bit.ly) to update KYC. What should you do?",
                options("A", "Click the link quickly and enter your net-banking details",
                        "B", "Ignore the link and verify KYC status directly inside your official bank app or branch",
                        "C", "Reply to the SMS with your PAN number",
                        "D", "Forward the link to friends to check if it opens"),
                "B",
                "Urgent deadlines and shortened links are classic phishing signs. Always verify independently using the official bank app or website.");

        saveQuiz(2, "PHISHING",
                "Which of the following URL features is a strong warning sign of a deceptive link?",
                options("A", "The URL uses an IP address (e.g., http://192.168.10.5/bank) or an '@' symbol",
                        "B", "The URL starts with https:// and matches the official bank domain",
                        "C", "The website loads quickly on mobile data",
                        "D", "The website displays the bank's logo"),
                "A",
                "Legitimate banks do not serve login pages from raw IP addresses or use '@' tricks; logos can easily be copied on fake pages.");

        saveQuiz(3, "PHISHING",
                "Someone buying an item from you online sends a QR code and asks you to enter your UPI PIN to receive ₹5,000. What happens if you enter your PIN?",
                options("A", "₹5,000 will be credited to your bank account",
                        "B", "Money will be debited from your account instead",
                        "C", "Your bank will verify your identity",
                        "D", "Nothing happens"),
                "B",
                "A UPI PIN is only required to authorise outgoing payments, never to receive money.");

        saveQuiz(4, "DIGITAL_ARREST",
                "A caller claiming to be from CBI/TRAI says your Aadhaar is linked to an illegal parcel and orders you to stay on a Skype video call for 'Digital Arrest' until you transfer verification money. What is true?",
                options("A", "Indian agencies regularly perform digital arrests over Skype",
                        "B", "You must transfer money first and get a refund later",
                        "C", "It is a scam—Indian law enforcement never conducts digital arrests or demands verification transfers over video calls",
                        "D", "You should share your bank balance on video call to prove innocence"),
                "C",
                "Digital Arrest is completely fake. Hang up immediately, talk to family, and report on 1930 or cybercrime.gov.in.");

        saveQuiz(5, "DIGITAL_ARREST",
                "Why do digital-arrest scammers tell victims 'Do not inform your family or friends'?",
                options("A", "Because of a real Supreme Court secrecy rule",
                        "B", "To isolate the victim so nobody helps them verify the scam",
                        "C", "To improve mobile network speed",
                        "D", "Because banks require silent video calls"),
                "B",
                "Isolation prevents victims from consulting relatives or police who would immediately recognise the fraud.");

        saveQuiz(6, "MALICIOUS_APPS",
                "A stranger on WhatsApp sends a file named 'RTO_Challan_2026.apk' and asks you to install it to see your fine. What is the safest action?",
                options("A", "Enable 'Install from unknown sources' and open it",
                        "B", "Install it only if you have antivirus",
                        "C", "Delete the file without installing and check challans only on parivahan.gov.in",
                        "D", "Forward it to a WhatsApp group"),
                "C",
                "Sideloaded .apk files sent in chat messages often contain malware that reads SMS OTPs and hijacks accounts.");

        saveQuiz(7, "MALICIOUS_APPS",
                "A fake customer-care agent tells you to install AnyDesk or TeamViewer and share the 9-digit code so they can process a refund. Why is this dangerous?",
                options("A", "It slows down your charger",
                        "B", "It gives the scammer live remote view/control of your phone screen and incoming OTPs",
                        "C", "It updates your phone OS automatically",
                        "D", "It deletes your contacts only"),
                "B",
                "Remote-access apps allow scammers to watch your screen, capture OTPs, and trick you into authorising transfers.");

        saveQuiz(8, "MALICIOUS_APPS",
                "Which permission combination is most suspicious for a simple calculator or wallpaper app?",
                options("A", "Network state only",
                        "B", "Vibration control",
                        "C", "Read SMS, Contacts, and Accessibility Service access",
                        "D", "Dark mode preference"),
                "C",
                "Simple utility apps have no legitimate need for SMS, Contacts, or Accessibility access, which malware uses to steal OTPs.");

        saveQuiz(9, "REPORTING",
                "In India, which national helpline number should you call immediately to report an online financial cyber fraud?",
                options("A", "1930",
                        "B", "108",
                        "C", "139",
                        "D", "198"),
                "A",
                "Dial 1930 immediately or submit a complaint at cybercrime.gov.in—reporting quickly improves the chance of freezing fraudulent transfers.");

        saveQuiz(10, "REPORTING",
                "If a rule-based URL checker shows 'Low indicator score (0–19)', what does that mean?",
                options("A", "The link is 100% guaranteed safe by the government",
                        "B", "Few configured warning patterns were detected, but it is NOT proof of safety—verify independently",
                        "C", "You can safely enter your ATM PIN on the page",
                        "D", "The website has been scanned by antivirus"),
                "B",
                "Rule-based checkers are educational indicators only; absence of matched rules never guarantees that a site is safe.");
    }

    private void saveQuiz(
            int order,
            String category,
            String text,
            Map<String, String> opts,
            String correct,
            String explanation
    ) throws Exception {
        QuizQuestion q = new QuizQuestion();
        q.setDisplayOrder(order);
        q.setCategory(category);
        q.setQuestionText(text);
        q.setOptionsJson(objectMapper.writeValueAsString(opts));
        q.setCorrectOption(correct);
        q.setExplanation(explanation);
        q.setActive(true);
        quizRepo.save(q);
    }

    private Map<String, String> options(
            String k1, String v1,
            String k2, String v2,
            String k3, String v3,
            String k4, String v4
    ) {
        Map<String, String> map = new LinkedHashMap<>();
        map.put(k1, v1);
        map.put(k2, v2);
        map.put(k3, v3);
        map.put(k4, v4);
        return map;
    }
}
