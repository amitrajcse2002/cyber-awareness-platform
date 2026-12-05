-- Seed data for VTU Cyber Security Awareness Platform (Topic 19)
-- Note: The Spring Boot DataInitializer also seeds this data automatically if tables are empty.

INSERT INTO awareness_content (title, category, summary, body, red_flags_json, prevention_steps_json, source_url)
SELECT
    'Spotting Phishing Links & Fake Banking SMS',
    'PHISHING',
    'Learn how attackers imitate trusted banks, delivery services, and UPI apps to steal credentials.',
    'Phishing attacks use deceptive emails, SMS messages, or WhatsApp texts that appear to come from trusted banks, government portals, or e-commerce brands. Their goal is to make you click a lookalike link and enter your net-banking password, UPI PIN, card details, or OTP.',
    '["Lookalike domains such as sbi-kyc-update.xyz instead of official bank domains","Shortened links (bit.ly, tinyurl) asking for urgent account verification","Links using raw IP addresses (e.g., http://192.168.1.50/login) or @ symbols","Urgent threats that your KYC will expire or account will be blocked within hours"]',
    '["Never click links inside unexpected KYC, electricity-bill, or reward SMS messages","Type the official bank or government URL directly in your browser or use the official app","Check for spelling errors and unexpected top-level domains before entering any data","Report financial phishing or fraud immediately on cybercrime.gov.in or helpline 1930"]',
    'https://www.cert-in.org.in/s2cMainServlet?VLCODE=CIAD-2024-0050&pageid=PUBVLNOTES02'
WHERE NOT EXISTS (SELECT 1 FROM awareness_content WHERE title = 'Spotting Phishing Links & Fake Banking SMS');

INSERT INTO awareness_content (title, category, summary, body, red_flags_json, prevention_steps_json, source_url)
SELECT
    'Understanding Digital Arrest Scams',
    'DIGITAL_ARREST',
    'Recognise fake law-enforcement video calls claiming your parcel, Aadhaar, or bank account is under investigation.',
    'In a Digital Arrest scam, fraudsters impersonate police, CBI, NCB, TRAI, or customs officials over phone or video calls. They falsely accuse you of receiving an illegal parcel or being linked to money laundering, demand you stay on a continuous video call, and pressure you to transfer money to a "verification account". Indian law enforcement never conducts arrests or collects bail/verification funds over video calls.',
    '["Claims that an illegal courier/parcel or SIM card is registered in your Aadhaar number","Threats of immediate arrest unless you join a Skype/WhatsApp video call","Caller wearing fake police uniform or displaying forged FIR/warrant documents","Pressure to keep the call secret from family and transfer money to clear your name"]',
    '["Disconnect the call immediately—no Indian agency conducts digital arrests over video calls","Never transfer money or share bank/Aadhaar details for verification","Verify independently by calling local police or checking official portals","Call 1930 or report at cybercrime.gov.in if someone attempts extortion"]',
    'https://cybercrime.gov.in/'
WHERE NOT EXISTS (SELECT 1 FROM awareness_content WHERE title = 'Understanding Digital Arrest Scams');

INSERT INTO awareness_content (title, category, summary, body, red_flags_json, prevention_steps_json, source_url)
SELECT
    'Protecting Yourself from Malicious Apps & APK Scams',
    'MALICIOUS_APPS',
    'Avoid sideloaded .apk files, fake loan/reward apps, and screen-sharing traps used to hijack phones.',
    'Attackers frequently send fake wedding invitation APKs, RTO challan APKs, bank-support APKs, or fake loan apps via WhatsApp. Installing apps outside official stores or granting Accessibility, SMS-read, and screen-sharing permissions allows attackers to intercept OTPs and control your device remotely.',
    '["Receiving .apk files directly on WhatsApp or Telegram (e.g., Challan.apk, BankSupport.apk)","Strangers asking you to install AnyDesk, TeamViewer, or QuickSupport to receive a refund","Apps requesting SMS, Contacts, or Accessibility permissions unrelated to their purpose","Prompts asking you to enable Install from Unknown Sources"]',
    '["Install apps only from Google Play Store or Apple App Store and check developer reviews","Never install .apk files sent via chat apps, even from known contacts whose accounts may be hacked","Never share your screen or install remote-support tools for customer care refunds or KYC","Review and revoke unnecessary SMS/Accessibility permissions in Phone Settings"]',
    'https://www.cert-in.org.in/PDF/CSH_Booklet25.pdf'
WHERE NOT EXISTS (SELECT 1 FROM awareness_content WHERE title = 'Protecting Yourself from Malicious Apps & APK Scams');
