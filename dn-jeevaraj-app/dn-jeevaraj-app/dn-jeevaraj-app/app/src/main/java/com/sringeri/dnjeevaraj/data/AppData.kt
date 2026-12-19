package com.sringeri.dnjeevaraj.data

enum class AppLanguage(val label: String) {
    EN("EN"),
    KN("ಕನ್ನಡ")
}

data class BilingualText(
    val en: String,
    val kn: String
) {
    fun get(lang: AppLanguage): String = if (lang == AppLanguage.EN) en else kn
}

data class LeaderProfile(
    val name: BilingualText,
    val title: BilingualText,
    val party: BilingualText,
    val constituency: BilingualText,
    val districtState: BilingualText,
    val dateOfBirth: BilingualText,
    val placeOfBirth: BilingualText,
    val biography: BilingualText,
    val highlights: List<BilingualText>,
    val sources: List<BilingualText>
)

data class DevelopmentItem(
    val id: String,
    val year: Int,
    val periodLabel: String,
    val title: BilingualText,
    val category: BilingualText,
    val description: BilingualText,
    val source: BilingualText,
    val isVerifiedPublicRecord: Boolean = true
)

data class TimelineMilestone(
    val year: String,
    val heading: BilingualText,
    val detail: BilingualText,
    val source: BilingualText
)

data class NewsItem(
    val id: String,
    val date: BilingualText,
    val headline: BilingualText,
    val summary: BilingualText,
    val source: BilingualText
)

object AppData {

    val profile = LeaderProfile(
        name = BilingualText("D. N. Jeevaraj", "ಡಿ. ಎನ್. ಜೀವರಾಜ್"),
        title = BilingualText(
            "MLA, Sringeri Constituency | Former Cabinet Minister",
            "ಶಾಸಕರು, ಶೃಂಗೇರಿ ವಿಧಾನಸಭಾ ಕ್ಷೇತ್ರ | ಮಾಜಿ ಸಚಿವರು"
        ),
        party = BilingualText(
            "Bharatiya Janata Party (BJP)",
            "ಭಾರತೀಯ ಜನತಾ ಪಾರ್ಟಿ (ಬಿಜೆಪಿ)"
        ),
        constituency = BilingualText(
            "Sringeri (Assembly Constituency)",
            "ಶೃಂಗೇರಿ (ವಿಧಾನಸಭಾ ಕ್ಷೇತ್ರ)"
        ),
        districtState = BilingualText(
            "Chikkamagaluru District, Karnataka",
            "ಚಿಕ್ಕಮಗಳೂರು ಜಿಲ್ಲೆ, ಕರ್ನಾಟಕ"
        ),
        dateOfBirth = BilingualText("October 3, 1964", "ಅಕ್ಟೋಬರ್ 3, 1964"),
        placeOfBirth = BilingualText("Thirthahalli, Karnataka", "ತೀರ್ಥಹಳ್ಳಿ, ಕರ್ನಾಟಕ"),
        biography = BilingualText(
            "D. N. Jeevaraj is an Indian politician affiliated with the Bharatiya Janata Party (BJP) in Karnataka. " +
                "He entered mainstream electoral politics in the 1990s from the Sringeri constituency and went on to win " +
                "three consecutive Karnataka Legislative Assembly elections (2004, 2008, and 2013). In July 2012, he was " +
                "inducted into Chief Minister Jagadish Shettar's cabinet as Minister of Food, Civil Supplies & Consumer Affairs, " +
                "serving until May 2013. He later served as Political Secretary to the Chief Minister of Karnataka under " +
                "both B. S. Yediyurappa and Basavaraj Bommai. Following the 2023 election petition and a court-directed " +
                "postal ballot recount, he was declared winner from Sringeri by 52 votes and took oath as MLA in 2026.",
            "ಡಿ. ಎನ್. ಜೀವರಾಜ್ ಅವರು ಕರ್ನಾಟಕದ ಭಾರತೀಯ ಜನತಾ ಪಾರ್ಟಿಯ (ಬಿಜೆಪಿ) ಪ್ರಮುಖ ರಾಜಕಾರಣಿ. " +
                "1990ರ ದಶಕದಲ್ಲಿ ಶೃಂಗೇರಿ ಕ್ಷೇತ್ರದಿಂದ ಚುನಾವಣಾ ರಾಜಕೀಯಕ್ಕೆ ಪ್ರವೇಶಿಸಿದ ಅವರು, 2004, 2008 ಮತ್ತು 2013ರಲ್ಲಿ " +
                "ಸತತ ಮೂರು ಬಾರಿ ಶೃಂಗೇರಿ ವಿಧಾನಸಭಾ ಕ್ಷೇತ್ರದ ಶಾಸಕರಾಗಿ ಆಯ್ಕೆಯಾದರು. ಜುಲೈ 2012ರಿಂದ ಮೇ 2013ರವರೆಗೆ " +
                "ಮುಖ್ಯಮಂತ್ರಿ ಜಗದೀಶ್ ಶೆಟ್ಟರ್ ಅವರ ಸಂಪುಟದಲ್ಲಿ ಆಹಾರ, ನಾಗರಿಕ ಸರಬರಾಜು ಮತ್ತು ಗ್ರಾಹಕ ವ್ಯವಹಾರಗಳ ಸಚಿವರಾಗಿ ಸೇವೆ ಸಲ್ಲಿಸಿದರು. " +
                "ನಂತರ ಬಿ. ಎಸ್. ಯಡಿಯೂರಪ್ಪ ಮತ್ತು ಬಸವರಾಜ ಬೊಮ್ಮಾಯಿ ಅವರ ಅವಧಿಯಲ್ಲಿ ಮುಖ್ಯಮಂತ್ರಿಗಳ ರಾಜಕೀಯ ಕಾರ್ಯದರ್ಶಿಯಾಗಿ ಕಾರ್ಯನಿರ್ವಹಿಸಿದರು. " +
                "2023ರ ಚುನಾವಣಾ ಅರ್ಜಿ ಹಾಗೂ ನ್ಯಾಯಾಲಯದ ಆದೇಶದಂತೆ ನಡೆದ ಅಂಚೆ ಮತಗಳ ಮರು ಎಣಿಕೆಯ ನಂತರ 52 ಮತಗಳ ಅಂತರದಿಂದ ವಿಜೇತರಾಗಿ ಘೋಷಿಸಲ್ಪಟ್ಟು 2026ರಲ್ಲಿ ಶಾಸಕರಾಗಿ ಪ್ರಮಾಣ ವಚನ ಸ್ವೀಕರಿಸಿದರು."
        ),
        highlights = listOf(
            BilingualText(
                "Won Sringeri Assembly seat consecutively in 2004, 2008, and 2013",
                "2004, 2008 ಮತ್ತು 2013ರಲ್ಲಿ ಸತತ ಮೂರು ಬಾರಿ ಶೃಂಗೇರಿ ಶಾಸಕರಾಗಿ ಆಯ್ಕೆ"
            ),
            BilingualText(
                "Cabinet Minister: Food, Civil Supplies & Consumer Affairs (July 2012 – May 2013)",
                "ಸಚಿವರು: ಆಹಾರ, ನಾಗರಿಕ ಸರಬರಾಜು ಮತ್ತು ಗ್ರಾಹಕ ವ್ಯವಹಾರಗಳ ಇಲಾಖೆ (ಜುಲೈ 2012 – ಮೇ 2013)"
            ),
            BilingualText(
                "Political Secretary to the Chief Minister of Karnataka (2021 – 2023)",
                "ಕರ್ನಾಟಕ ಮುಖ್ಯಮಂತ್ರಿಗಳ ರಾಜಕೀಯ ಕಾರ್ಯದರ್ಶಿ (2021 – 2023)"
            ),
            BilingualText(
                "Declared Sringeri MLA following Karnataka High Court-directed postal ballot recount (2026)",
                "ಹೈಕೋರ್ಟ್ ಆದೇಶದಂತೆ ನಡೆದ ಅಂಚೆ ಮತ ಮರು ಎಣಿಕೆಯಲ್ಲಿ ಶೃಂಗೇರಿ ಶಾಸಕರಾಗಿ ಘೋಷಣೆ (2026)"
            )
        ),
        sources = listOf(
            BilingualText(
                "Wikipedia — D. N. Jeevaraj biography & electoral history",
                "ವಿಕಿಪೀಡಿಯಾ — ಡಿ. ಎನ್. ಜೀವರಾಜ್ ಜೀವನ ಚರಿತ್ರೆ ಮತ್ತು ಚುನಾವಣಾ ಇತಿಹಾಸ"
            ),
            BilingualText(
                "MyNeta — Sringeri Assembly Constituency candidate affidavit records",
                "ಮೈನೆಟಾ — ಶೃಂಗೇರಿ ವಿಧಾನಸಭಾ ಕ್ಷೇತ್ರದ ಅಭ್ಯರ್ಥಿ ಅಫಿಡವಿಟ್ ದಾಖಲೆಗಳು"
            ),
            BilingualText(
                "The Indian Express — 2023 Sringeri election petition & 2026 postal ballot recount",
                "ದಿ ಇಂಡಿಯನ್ ಎಕ್ಸ್‌ಪ್ರೆಸ್ — 2023ರ ಶೃಂಗೇರಿ ಚುನಾವಣಾ ಅರ್ಜಿ ಮತ್ತು 2026ರ ಮರು ಎಣಿಕೆ"
            ),
            BilingualText(
                "BJP Official Website — Oath of office announcement for Sringeri MLA",
                "ಬಿಜೆಪಿ ಅಧಿಕೃತ ವೆಬ್‌ಸೈಟ್ — ಶೃಂಗೇರಿ ಶಾಸಕರ ಪ್ರಮಾಣ ವಚನ ಪ್ರಕಟಣೆ"
            )
        )
    )

    val periodFilters = listOf(
        "All",
        "2004–2007",
        "2008–2011",
        "2012–2013",
        "2013–2017",
        "2018–2022",
        "2023–2026"
    )

    val developments = listOf(
        DevelopmentItem(
            id = "dev-2004",
            year = 2004,
            periodLabel = "2004–2007",
            title = BilingualText(
                "First Legislative Term — Sringeri Representation",
                "ಮೊದಲ ಶಾಸಕ ಅವಧಿ — ಶೃಂಗೇರಿ ಪ್ರಾತಿನಿಧ್ಯ"
            ),
            category = BilingualText("Governance", "ಆಡಳಿತ"),
            description = BilingualText(
                "Elected MLA from Sringeri for the first time, defeating sitting Congress MLA D. B. Chandregowda by 18,221 votes. Focused on representing Malnad rural infrastructure and constituency issues in the Karnataka Legislative Assembly.",
                "ಹಾಲಿ ಕಾಂಗ್ರೆಸ್ ಶಾಸಕ ಡಿ. ಬಿ. ಚಂದ್ರೇಗೌಡ ಅವರನ್ನು 18,221 ಮತಗಳಿಂದ ಪರಾಭವಗೊಳಿಸಿ ಮೊದಲ ಬಾರಿಗೆ ಶೃಂಗೇರಿ ಶಾಸಕರಾಗಿ ಆಯ್ಕೆಯಾದರು. ಮಲೆನಾಡು ಭಾಗದ ಗ್ರಾಮೀಣ ಮೂಲಸೌಕರ್ಯ ಮತ್ತು ಕ್ಷೇತ್ರದ ಸಮಸ್ಯೆಗಳನ್ನು ವಿಧಾನಸಭೆಯಲ್ಲಿ ಪ್ರತಿನಿಧಿಸಿದರು."
            ),
            source = BilingualText("Wikipedia / Election Records", "ವಿಕಿಪೀಡಿಯಾ / ಚುನಾವಣಾ ದಾಖಲೆಗಳು"),
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2005",
            year = 2005,
            periodLabel = "2004–2007",
            title = BilingualText(
                "Rural Roads & Connectivity Focus",
                "ಗ್ರಾಮೀಣ ರಸ್ತೆಗಳು ಮತ್ತು ಸಂಪರ್ಕ ಅಭಿವೃದ್ಧಿ"
            ),
            category = BilingualText("Roads & Bridges", "ರಸ್ತೆ ಮತ್ತು ಸೇತುವೆಗಳು"),
            description = BilingualText(
                "Prioritized road maintenance and bridge connectivity across hilly Malnad stretches of Sringeri constituency. Specific project costs and village-level works can be appended from official PWD records.",
                "ಶೃಂಗೇರಿ ಕ್ಷೇತ್ರದ ಮಲೆನಾಡು ಗುಡ್ಡಗಾಡು ಪ್ರದೇಶಗಳಲ್ಲಿ ರಸ್ತೆ ದುರಸ್ತಿ ಮತ್ತು ಸೇತುವೆ ಸಂಪರ್ಕಕ್ಕೆ ಆದ್ಯತೆ. ಅಧಿಕೃತ ಲೋಕೋಪಯೋಗಿ ಇಲಾಖೆಯ ದಾಖಲೆಗಳಿಂದ ಗ್ರಾಮವಾರು ಕಾಮಗಾರಿಗಳ ವಿವರಗಳನ್ನು ಇಲ್ಲಿ ಸೇರಿಸಬಹುದು."
            ),
            source = BilingualText("Public Constituency Focus Area", "ಕ್ಷೇತ್ರದ ಆದ್ಯತಾ ವಲಯ"),
            isVerifiedPublicRecord = false
        ),
        DevelopmentItem(
            id = "dev-2008",
            year = 2008,
            periodLabel = "2008–2011",
            title = BilingualText(
                "Second Consecutive Term as Sringeri MLA",
                "ಸತತ ಎರಡನೇ ಬಾರಿ ಶೃಂಗೇರಿ ಶಾಸಕರಾಗಿ ಆಯ್ಕೆ"
            ),
            category = BilingualText("Governance", "ಆಡಳಿತ"),
            description = BilingualText(
                "Retained the Sringeri Assembly seat in the 2008 Karnataka Legislative Assembly election, continuing constituency representation during the BJP's expanded presence in Karnataka.",
                "2008ರ ಕರ್ನಾಟಕ ವಿಧಾನಸಭಾ ಚುನಾವಣೆಯಲ್ಲಿ ಶೃಂಗೇರಿ ಕ್ಷೇತ್ರವನ್ನು ಉಳಿಸಿಕೊಂಡು, ಸತತ ಎರಡನೇ ಅವಧಿಗೆ ಕ್ಷೇತ್ರವನ್ನು ಪ್ರತಿನಿಧಿಸಿದರು."
            ),
            source = BilingualText("Wikipedia / Election Records", "ವಿಕಿಪೀಡಿಯಾ / ಚುನಾವಣಾ ದಾಖಲೆಗಳು"),
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2009",
            year = 2009,
            periodLabel = "2008–2011",
            title = BilingualText(
                "Drinking Water & Civic Facilities",
                "ಕುಡಿಯುವ ನೀರು ಮತ್ತು ನಾಗರಿಕ ಸೌಲಭ್ಯಗಳು"
            ),
            category = BilingualText("Water Supply", "ಕುಡಿಯುವ ನೀರು"),
            description = BilingualText(
                "Ongoing legislative focus on rural drinking water supply, local civic infrastructure, and healthcare access in Sringeri taluk and surrounding regions.",
                "ಶೃಂಗೇರಿ ತಾಲೂಕು ಮತ್ತು ಸುತ್ತಮುತ್ತಲಿನ ಪ್ರದೇಶಗಳಲ್ಲಿ ಗ್ರಾಮೀಣ ಕುಡಿಯುವ ನೀರು, ಸ್ಥಳೀಯ ಮೂಲಸೌಕರ್ಯ ಮತ್ತು ಆರೋಗ್ಯ ಸೌಲಭ್ಯಗಳ ಮೇಲೆ ನಿರಂತರ ಗಮನ."
            ),
            source = BilingualText("Public Constituency Focus Area", "ಕ್ಷೇತ್ರದ ಆದ್ಯತಾ ವಲಯ"),
            isVerifiedPublicRecord = false
        ),
        DevelopmentItem(
            id = "dev-2012",
            year = 2012,
            periodLabel = "2012–2013",
            title = BilingualText(
                "Inducted as Cabinet Minister (Food & Civil Supplies)",
                "ಸಂಪುಟ ಸಚಿವರಾಗಿ ನೇಮಕ (ಆಹಾರ ಮತ್ತು ನಾಗರಿಕ ಸರಬರಾಜು)"
            ),
            category = BilingualText("Food & Civil Supplies", "ಆಹಾರ ಮತ್ತು ನಾಗರಿಕ ಸರಬರಾಜು"),
            description = BilingualText(
                "Appointed Minister of Food, Civil Supplies & Consumer Affairs in Chief Minister Jagadish Shettar's cabinet in July 2012, overseeing statewide public distribution and consumer affairs administration until May 2013.",
                "ಜುಲೈ 2012ರಲ್ಲಿ ಮುಖ್ಯಮಂತ್ರಿ ಜಗದೀಶ್ ಶೆಟ್ಟರ್ ಅವರ ಸಂಪುಟದಲ್ಲಿ ಆಹಾರ, ನಾಗರಿಕ ಸರಬರಾಜು ಮತ್ತು ಗ್ರಾಹಕ ವ್ಯವಹಾರಗಳ ಸಚಿವರಾಗಿ ನೇಮಕಗೊಂಡು ಮೇ 2013ರವರೆಗೆ ರಾಜ್ಯದ ಸಾರ್ವಜನಿಕ ವಿತರಣಾ ವ್ಯವಸ್ಥೆಯ ಆಡಳಿತ ನಡೆಸಿದರು."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ"),
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2013",
            year = 2013,
            periodLabel = "2013–2017",
            title = BilingualText(
                "Third Consecutive Term as Sringeri MLA",
                "ಸತತ ಮೂರನೇ ಬಾರಿ ಶೃಂಗೇರಿ ಶಾಸಕರಾಗಿ ಆಯ್ಕೆ"
            ),
            category = BilingualText("Governance", "ಆಡಳಿತ"),
            description = BilingualText(
                "Secured a third straight victory in the Sringeri Assembly constituency in the 2013 Karnataka Legislative Assembly elections, continuing as the constituency's elected representative through 2018.",
                "2013ರ ಕರ್ನಾಟಕ ವಿಧಾನಸಭಾ ಚುನಾವಣೆಯಲ್ಲಿ ಶೃಂಗೇರಿ ಕ್ಷೇತ್ರದಿಂದ ಸತತ ಮೂರನೇ ಬಾರಿ ಜಯಗಳಿಸಿ 2018ರವರೆಗೆ ಶಾಸಕರಾಗಿ ಸೇವೆ ಸಲ್ಲಿಸಿದರು."
            ),
            source = BilingualText("Wikipedia / Election Records", "ವಿಕಿಪೀಡಿಯಾ / ಚುನಾವಣಾ ದಾಖಲೆಗಳು"),
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2015",
            year = 2015,
            periodLabel = "2013–2017",
            title = BilingualText(
                "Healthcare & Education Support",
                "ಆರೋಗ್ಯ ಮತ್ತು ಶಿಕ್ಷಣ ಕ್ಷೇತ್ರಕ್ಕೆ ಬೆಂಬಲ"
            ),
            category = BilingualText("Healthcare", "ಆರೋಗ್ಯ"),
            description = BilingualText(
                "Continued advocacy for government hospital upgrades, rural primary health centres, and educational facilities across Sringeri, Koppa, and Narasimharajapura areas.",
                "ಶೃಂಗೇರಿ, ಕೊಪ್ಪ ಮತ್ತು ನರಸಿಂಹರಾಜಪುರ ಭಾಗಗಳಲ್ಲಿ ಸರ್ಕಾರಿ ಆಸ್ಪತ್ರೆಗಳ ಮೇಲ್ದರ್ಜೆಗೇರಿಸುವಿಕೆ, ಪ್ರಾಥಮಿಕ ಆರೋಗ್ಯ ಕೇಂದ್ರಗಳು ಮತ್ತು ಶೈಕ್ಷಣಿಕ ಸೌಲಭ್ಯಗಳಿಗಾಗಿ ನಿರಂತರ ಒತ್ತು."
            ),
            source = BilingualText("Public Constituency Focus Area", "ಕ್ಷೇತ್ರದ ಆದ್ಯತಾ ವಲಯ"),
            isVerifiedPublicRecord = false
        ),
        DevelopmentItem(
            id = "dev-2021",
            year = 2021,
            periodLabel = "2018–2022",
            title = BilingualText(
                "Political Secretary to the Chief Minister",
                "ಮುಖ್ಯಮಂತ್ರಿಗಳ ರಾಜಕೀಯ ಕಾರ್ಯದರ್ಶಿ"
            ),
            category = BilingualText("Administration", "ಆಡಳಿತ ಸೇವೆ"),
            description = BilingualText(
                "Served as Political Secretary to the Chief Minister of Karnataka (2021–2023) under Chief Ministers B. S. Yediyurappa and Basavaraj Bommai, coordinating administrative and political matters at the state level.",
                "ಬಿ. ಎಸ್. ಯಡಿಯೂರಪ್ಪ ಮತ್ತು ಬಸವರಾಜ ಬೊಮ್ಮಾಯಿ ಅವರ ಅವಧಿಯಲ್ಲಿ (2021–2023) ಕರ್ನಾಟಕ ಮುಖ್ಯಮಂತ್ರಿಗಳ ರಾಜಕೀಯ ಕಾರ್ಯದರ್ಶಿಯಾಗಿ ರಾಜ್ಯ ಮಟ್ಟದ ಆಡಳಿತ ಮತ್ತು ರಾಜಕೀಯ ಸಮನ್ವಯ ಕಾರ್ಯ ನಿರ್ವಹಿಸಿದರು."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ"),
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2023",
            year = 2023,
            periodLabel = "2023–2026",
            title = BilingualText(
                "Sringeri Election Petition & Legal Review",
                "ಶೃಂಗೇರಿ ಚುನಾವಣಾ ಅರ್ಜಿ ಮತ್ತು ಕಾನೂನು ಪರಿಶೀಲನೆ"
            ),
            category = BilingualText("Governance", "ಆಡಳಿತ"),
            description = BilingualText(
                "Following the May 2023 assembly election where the initial margin was 201 votes, filed an election petition in the Karnataka High Court seeking re-verification and recount of postal ballots.",
                "ಮೇ 2023ರ ವಿಧಾನಸಭಾ ಚುನಾವಣೆಯಲ್ಲಿ ಆರಂಭಿಕ 201 ಮತಗಳ ಅಂತರದ ನಂತರ, ಅಂಚೆ ಮತಗಳ ಮರು ಪರಿಶೀಲನೆ ಮತ್ತು ಮರು ಎಣಿಕೆಗಾಗಿ ಕರ್ನಾಟಕ ಹೈಕೋರ್ಟ್‌ನಲ್ಲಿ ಚುನಾವಣಾ ಅರ್ಜಿ ಸಲ್ಲಿಸಿದರು."
            ),
            source = BilingualText("The Indian Express", "ದಿ ಇಂಡಿಯನ್ ಎಕ್ಸ್‌ಪ್ರೆಸ್"),
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2026",
            year = 2026,
            periodLabel = "2023–2026",
            title = BilingualText(
                "Declared MLA After Recount & Oath of Office",
                "ಮರು ಎಣಿಕೆಯ ನಂತರ ಶಾಸಕರಾಗಿ ಘೋಷಣೆ ಮತ್ತು ಪ್ರಮಾಣ ವಚನ"
            ),
            category = BilingualText("Governance", "ಆಡಳಿತ"),
            description = BilingualText(
                "After court-directed recounting of postal votes revealed tallies placing D. N. Jeevaraj ahead by 52 votes, he was declared winner from Sringeri and took the oath of office as MLA.",
                "ನ್ಯಾಯಾಲಯದ ಆದೇಶದಂತೆ ನಡೆದ ಅಂಚೆ ಮತಗಳ ಮರು ಎಣಿಕೆಯಲ್ಲಿ 52 ಮತಗಳ ಮುನ್ನಡೆಯೊಂದಿಗೆ ವಿಜೇತರಾಗಿ ಘೋಷಿಸಲ್ಪಟ್ಟು ಶೃಂಗೇರಿ ಶಾಸಕರಾಗಿ ಪ್ರಮಾಣ ವಚನ ಸ್ವೀಕರಿಸಿದರು."
            ),
            source = BilingualText(
                "The Indian Express / BJP Official Website",
                "ದಿ ಇಂಡಿಯನ್ ಎಕ್ಸ್‌ಪ್ರೆಸ್ / ಬಿಜೆಪಿ ಅಧಿಕೃತ ವೆಬ್‌ಸೈಟ್"
            ),
            isVerifiedPublicRecord = true
        )
    )

    val timeline = listOf(
        TimelineMilestone(
            year = "1994",
            heading = BilingualText("First Assembly Contest", "ಮೊದಲ ವಿಧಾನಸಭಾ ಸ್ಪರ್ಧೆ"),
            detail = BilingualText(
                "Contested from Sringeri Assembly constituency; finished behind H. G. Govinda Gowda (Janata Dal).",
                "ಶೃಂಗೇರಿ ವಿಧಾನಸಭಾ ಕ್ಷೇತ್ರದಿಂದ ಸ್ಪರ್ಧೆ; ಎಚ್. ಜಿ. ಗೋವಿಂದ ಗೌಡ (ಜನತಾ ದಳ) ವಿರುದ್ಧ ಪರಾಭವ."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        ),
        TimelineMilestone(
            year = "1999",
            heading = BilingualText("Second Assembly Contest", "ಎರಡನೇ ವಿಧಾನಸಭಾ ಸ್ಪರ್ಧೆ"),
            detail = BilingualText(
                "Contested from Sringeri; finished behind veteran leader D. B. Chandregowda (INC).",
                "ಶೃಂಗೇರಿ ಕ್ಷೇತ್ರದಿಂದ ಸ್ಪರ್ಧೆ; ಹಿರಿಯ ನಾಯಕ ಡಿ. ಬಿ. ಚಂದ್ರೇಗೌಡ (ಕಾಂಗ್ರೆಸ್) ವಿರುದ್ಧ ಪರಾಭವ."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        ),
        TimelineMilestone(
            year = "2004",
            heading = BilingualText("First MLA Victory", "ಮೊದಲ ಶಾಸಕ ಗೆಲುವು"),
            detail = BilingualText(
                "Won Sringeri seat by defeating sitting Congress MLA D. B. Chandregowda by 18,221 votes.",
                "ಹಾಲಿ ಕಾಂಗ್ರೆಸ್ ಶಾಸಕ ಡಿ. ಬಿ. ಚಂದ್ರೇಗೌಡ ಅವರನ್ನು 18,221 ಮತಗಳ ಅಂತರದಿಂದ ಸೋಲಿಸಿ ಗೆಲುವು."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        ),
        TimelineMilestone(
            year = "2008",
            heading = BilingualText("Re-elected (2nd Term)", "ಪುನರಾಯ್ಕೆ (2ನೇ ಅವಧಿ)"),
            detail = BilingualText(
                "Successfully retained Sringeri Assembly constituency for a second consecutive term.",
                "ಸತತ ಎರಡನೇ ಅವಧಿಗೆ ಶೃಂಗೇರಿ ವಿಧಾನಸಭಾ ಕ್ಷೇತ್ರವನ್ನು ಯಶಸ್ವಿಯಾಗಿ ಉಳಿಸಿಕೊಂಡರು."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        ),
        TimelineMilestone(
            year = "2012–2013",
            heading = BilingualText("Cabinet Minister", "ಸಂಪುಟ ಸಚಿವರು"),
            detail = BilingualText(
                "Served as Minister of Food, Civil Supplies & Consumer Affairs under CM Jagadish Shettar.",
                "ಮುಖ್ಯಮಂತ್ರಿ ಜಗದೀಶ್ ಶೆಟ್ಟರ್ ಅವರ ಸಂಪುಟದಲ್ಲಿ ಆಹಾರ, ನಾಗರಿಕ ಸರಬರಾಜು ಮತ್ತು ಗ್ರಾಹಕ ವ್ಯವಹಾರಗಳ ಸಚಿವರಾಗಿ ಸೇವೆ."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        ),
        TimelineMilestone(
            year = "2013",
            heading = BilingualText("Re-elected (3rd Term)", "ಪುನರಾಯ್ಕೆ (3ನೇ ಅವಧಿ)"),
            detail = BilingualText(
                "Won third consecutive term representing Sringeri in the Karnataka Legislative Assembly.",
                "ಕರ್ನಾಟಕ ವಿಧಾನಸಭೆಯಲ್ಲಿ ಸತತ ಮೂರನೇ ಬಾರಿ ಶೃಂಗೇರಿ ಕ್ಷೇತ್ರದಿಂದ ಗೆಲುವು."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        ),
        TimelineMilestone(
            year = "2018",
            heading = BilingualText("Close Electoral Contest", "ತೀವ್ರ ಪೈಪೋಟಿಯ ಚುನಾವಣೆ"),
            detail = BilingualText(
                "Narrowly lost Sringeri to T. D. Rajegowda (INC) by 1,989 votes.",
                "ಟಿ. ಡಿ. ರಾಜೇಗೌಡ (ಕಾಂಗ್ರೆಸ್) ವಿರುದ್ಧ ಕೇವಲ 1,989 ಮತಗಳ ಅಂತರದಿಂದ ಪರಾಭವ."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        ),
        TimelineMilestone(
            year = "2021–2023",
            heading = BilingualText("Political Secretary to CM", "ಮುಖ್ಯಮಂತ್ರಿಗಳ ರಾಜಕೀಯ ಕಾರ್ಯದರ್ಶಿ"),
            detail = BilingualText(
                "Served under Chief Ministers B. S. Yediyurappa and Basavaraj Bommai.",
                "ಮುಖ್ಯಮಂತ್ರಿಗಳಾದ ಬಿ. ಎಸ್. ಯಡಿಯೂರಪ್ಪ ಮತ್ತು ಬಸವರಾಜ ಬೊಮ್ಮಾಯಿ ಅವರ ಅವಧಿಯಲ್ಲಿ ಸೇವೆ."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        ),
        TimelineMilestone(
            year = "2023–2026",
            heading = BilingualText("Recount & Return to Assembly", "ಮರು ಎಣಿಕೆ ಮತ್ತು ವಿಧಾನಸಭೆಗೆ ಮರಳುವಿಕೆ"),
            detail = BilingualText(
                "Following High Court-ordered postal ballot recount of the 2023 election, declared winner by 52 votes and took oath as Sringeri MLA.",
                "2023ರ ಚುನಾವಣೆಯ ಅಂಚೆ ಮತಗಳ ಮರು ಎಣಿಕೆಯ ನಂತರ 52 ಮತಗಳ ಅಂತರದಿಂದ ವಿಜೇತರಾಗಿ ಘೋಷಿಸಲ್ಪಟ್ಟು ಶಾಸಕರಾಗಿ ಪ್ರಮಾಣ ವಚನ ಸ್ವೀಕರಿಸಿದರು."
            ),
            source = BilingualText(
                "The Indian Express / BJP Official Website",
                "ದಿ ಇಂಡಿಯನ್ ಎಕ್ಸ್‌ಪ್ರೆಸ್ / ಬಿಜೆಪಿ ಅಧಿಕೃತ ವೆಬ್‌ಸೈಟ್"
            )
        )
    )

    val news = listOf(
        NewsItem(
            id = "news-2026-oath",
            date = BilingualText("May 6, 2026", "ಮೇ 6, 2026"),
            headline = BilingualText(
                "D. N. Jeevaraj Takes Oath as Sringeri MLA at Vidhana Soudha",
                "ವಿಧಾನಸೌಧದಲ್ಲಿ ಶೃಂಗೇರಿ ಶಾಸಕರಾಗಿ ಡಿ. ಎನ್. ಜೀವರಾಜ್ ಪ್ರಮಾಣ ವಚನ"
            ),
            summary = BilingualText(
                "Karnataka Legislative Assembly Speaker U. T. Khader administered the oath of office to D. N. Jeevaraj in Bengaluru. He took the oath in the name of Sharadamba, the presiding deity of Sringeri.",
                "ಬೆಂಗಳೂರಿನ ವಿಧಾನಸೌಧದಲ್ಲಿ ವಿಧಾನಸಭಾಧ್ಯಕ್ಷ ಯು. ಟಿ. ಖಾದರ್ ಅವರು ಡಿ. ಎನ್. ಜೀವರಾಜ್ ಅವರಿಗೆ ಪ್ರಮಾಣ ವಚನ ಬೋಧಿಸಿದರು. ಅವರು ಶೃಂಗೇರಿ ಶಾರದಾಂಬೆಯ ಹೆಸರಿನಲ್ಲಿ ಪ್ರಮಾಣ ವಚನ ಸ್ವೀಕರಿಸಿದರು."
            ),
            source = BilingualText("The Hindu / The News Minute", "ದಿ ಹಿಂದೂ / ದಿ ನ್ಯೂಸ್ ಮಿನಿಟ್")
        ),
        NewsItem(
            id = "news-2026-recount",
            date = BilingualText("May 2, 2026", "ಮೇ 2, 2026"),
            headline = BilingualText(
                "Declared Winner in Sringeri Following Postal Ballot Recount",
                "ಅಂಚೆ ಮತಗಳ ಮರು ಎಣಿಕೆಯಲ್ಲಿ ಶೃಂಗೇರಿಯಲ್ಲಿ ವಿಜೇತರಾಗಿ ಘೋಷಣೆ"
            ),
            summary = BilingualText(
                "Following the Karnataka High Court-ordered re-verification and recount of postal ballots from the 2023 Assembly election, D. N. Jeevaraj was declared the winner by 52 votes.",
                "2023ರ ವಿಧಾನಸಭಾ ಚುನಾವಣೆಯ ಅಂಚೆ ಮತಗಳ ಮರು ಎಣಿಕೆಯ ನಂತರ ಡಿ. ಎನ್. ಜೀವರಾಜ್ ಅವರನ್ನು 52 ಮತಗಳ ಅಂತರದಿಂದ ವಿಜೇತರೆಂದು ಘೋಷಿಸಲಾಯಿತು."
            ),
            source = BilingualText("The Indian Express", "ದಿ ಇಂಡಿಯನ್ ಎಕ್ಸ್‌ಪ್ರೆಸ್")
        ),
        NewsItem(
            id = "news-2026-hc",
            date = BilingualText("2026", "2026"),
            headline = BilingualText(
                "Karnataka High Court Quashes Related FIR Against D. N. Jeevaraj",
                "ಡಿ. ಎನ್. ಜೀವರಾಜ್ ವಿರುದ್ಧದ ಎಫ್‌ಐಆರ್ ರದ್ದುಗೊಳಿಸಿದ ಹೈಕೋರ್ಟ್"
            ),
            summary = BilingualText(
                "The Karnataka High Court quashed a related tampering FIR registered against D. N. Jeevaraj, as reported by The Indian Express.",
                "ಡಿ. ಎನ್. ಜೀವರಾಜ್ ವಿರುದ್ಧ ದಾಖಲಾಗಿದ್ದ ಸಂಬಂಧಿತ ಎಫ್‌ಐಆರ್ ಅನ್ನು ಕರ್ನಾಟಕ ಹೈಕೋರ್ಟ್ ರದ್ದುಗೊಳಿಸಿದೆ ಎಂದು ದಿ ಇಂಡಿಯನ್ ಎಕ್ಸ್‌ಪ್ರೆಸ್ ವರದಿ ಮಾಡಿದೆ."
            ),
            source = BilingualText("The Indian Express", "ದಿ ಇಂಡಿಯನ್ ಎಕ್ಸ್‌ಪ್ರೆಸ್")
        ),
        NewsItem(
            id = "news-2021-cm-sec",
            date = BilingualText("2021–2023", "2021–2023"),
            headline = BilingualText(
                "Served as Political Secretary to the Chief Minister of Karnataka",
                "ಕರ್ನಾಟಕ ಮುಖ್ಯಮಂತ್ರಿಗಳ ರಾಜಕೀಯ ಕಾರ್ಯದರ್ಶಿಯಾಗಿ ಸೇವೆ"
            ),
            summary = BilingualText(
                "Appointed to coordinate state-level political and administrative matters under Chief Ministers B. S. Yediyurappa and Basavaraj Bommai.",
                "ಮುಖ್ಯಮಂತ್ರಿಗಳಾದ ಬಿ. ಎಸ್. ಯಡಿಯೂರಪ್ಪ ಮತ್ತು ಬಸವರಾಜ ಬೊಮ್ಮಾಯಿ ಅವರ ಅವಧಿಯಲ್ಲಿ ರಾಜ್ಯ ಮಟ್ಟದ ಆಡಳಿತ ಮತ್ತು ರಾಜಕೀಯ ಸಮನ್ವಯ ಕಾರ್ಯ ನಿರ್ವಹಿಸಿದರು."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        ),
        NewsItem(
            id = "news-2012-minister",
            date = BilingualText("July 2012", "ಜುಲೈ 2012"),
            headline = BilingualText(
                "Inducted as Cabinet Minister for Food, Civil Supplies & Consumer Affairs",
                "ಆಹಾರ, ನಾಗರಿಕ ಸರಬರಾಜು ಸಚಿವರಾಗಿ ಸಂಪುಟ ಸೇರ್ಪಡೆ"
            ),
            summary = BilingualText(
                "Served in Chief Minister Jagadish Shettar's cabinet overseeing statewide public distribution and consumer affairs until May 2013.",
                "ಜುಲೈ 2012ರಿಂದ ಮೇ 2013ರವರೆಗೆ ಮುಖ್ಯಮಂತ್ರಿ ಜಗದೀಶ್ ಶೆಟ್ಟರ್ ಅವರ ಸಂಪುಟದಲ್ಲಿ ಆಹಾರ ಮತ್ತು ನಾಗರಿಕ ಸರಬರಾಜು ಸಚಿವರಾಗಿ ಸೇವೆ ಸಲ್ಲಿಸಿದರು."
            ),
            source = BilingualText("Wikipedia", "ವಿಕಿಪೀಡಿಯಾ")
        )
    )
}
