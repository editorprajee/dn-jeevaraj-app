package com.sringeri.dnjeevaraj.data

data class LeaderProfile(
    val name: String,
    val title: String,
    val party: String,
    val constituency: String,
    val districtState: String,
    val dateOfBirth: String,
    val placeOfBirth: String,
    val biography: String,
    val highlights: List<String>,
    val sources: List<String>
)

data class DevelopmentItem(
    val id: String,
    val year: Int,
    val periodLabel: String,
    val title: String,
    val category: String,
    val description: String,
    val source: String,
    val isVerifiedPublicRecord: Boolean = true
)

data class TimelineMilestone(
    val year: String,
    val heading: String,
    val detail: String,
    val source: String
)

object AppData {

    val profile = LeaderProfile(
        name = "D. N. Jeevaraj",
        title = "MLA, Sringeri Constituency | Former Cabinet Minister",
        party = "Bharatiya Janata Party (BJP)",
        constituency = "Sringeri (Assembly Constituency)",
        districtState = "Chikkamagaluru District, Karnataka",
        dateOfBirth = "October 3, 1964",
        placeOfBirth = "Thirthahalli, Karnataka",
        biography = "D. N. Jeevaraj is an Indian politician affiliated with the Bharatiya Janata Party (BJP) in Karnataka. " +
            "He entered mainstream electoral politics in the 1990s from the Sringeri constituency and went on to win " +
            "three consecutive Karnataka Legislative Assembly elections (2004, 2008, and 2013). In July 2012, he was " +
            "inducted into Chief Minister Jagadish Shettar's cabinet as Minister of Food, Civil Supplies & Consumer Affairs, " +
            "serving until May 2013. He later served as Political Secretary to the Chief Minister of Karnataka under " +
            "both B. S. Yediyurappa and Basavaraj Bommai. Following the 2023 election petition and a court-directed " +
            "postal ballot recount, he was declared winner from Sringeri by 52 votes and took oath as MLA in 2026.",
        highlights = listOf(
            "Won Sringeri Assembly seat consecutively in 2004, 2008, and 2013",
            "Cabinet Minister: Food, Civil Supplies & Consumer Affairs (July 2012 – May 2013)",
            "Political Secretary to the Chief Minister of Karnataka (2021 – 2023)",
            "Declared Sringeri MLA following Karnataka High Court-directed postal ballot recount (2026)"
        ),
        sources = listOf(
            "Wikipedia — D. N. Jeevaraj biography & electoral history",
            "MyNeta — Sringeri Assembly Constituency candidate affidavit records",
            "The Indian Express — 2023 Sringeri election petition & 2026 postal ballot recount",
            "BJP Official Website — Oath of office announcement for Sringeri MLA"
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
            title = "First Legislative Term — Sringeri Representation",
            category = "Governance",
            description = "Elected MLA from Sringeri for the first time, defeating sitting Congress MLA D. B. Chandregowda by 18,221 votes. Focused on representing Malnad rural infrastructure and constituency issues in the Karnataka Legislative Assembly.",
            source = "Wikipedia / Election Records",
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2005",
            year = 2005,
            periodLabel = "2004–2007",
            title = "Rural Roads & Connectivity Focus",
            category = "Roads & Bridges",
            description = "Prioritized road maintenance and bridge connectivity across hilly Malnad stretches of Sringeri constituency. Specific project costs and village-level works can be appended from official PWD records.",
            source = "Public Constituency Focus Area",
            isVerifiedPublicRecord = false
        ),
        DevelopmentItem(
            id = "dev-2008",
            year = 2008,
            periodLabel = "2008–2011",
            title = "Second Consecutive Term as Sringeri MLA",
            category = "Governance",
            description = "Retained the Sringeri Assembly seat in the 2008 Karnataka Legislative Assembly election, continuing constituency representation during the BJP's expanded presence in Karnataka.",
            source = "Wikipedia / Election Records",
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2009",
            year = 2009,
            periodLabel = "2008–2011",
            title = "Drinking Water & Civic Facilities",
            category = "Water Supply",
            description = "Ongoing legislative focus on rural drinking water supply, local civic infrastructure, and healthcare access in Sringeri taluk and surrounding regions.",
            source = "Public Constituency Focus Area",
            isVerifiedPublicRecord = false
        ),
        DevelopmentItem(
            id = "dev-2012",
            year = 2012,
            periodLabel = "2012–2013",
            title = "Inducted as Cabinet Minister (Food & Civil Supplies)",
            category = "Food & Civil Supplies",
            description = "Appointed Minister of Food, Civil Supplies & Consumer Affairs in Chief Minister Jagadish Shettar's cabinet in July 2012, overseeing statewide public distribution and consumer affairs administration until May 2013.",
            source = "Wikipedia",
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2013",
            year = 2013,
            periodLabel = "2013–2017",
            title = "Third Consecutive Term as Sringeri MLA",
            category = "Governance",
            description = "Secured a third straight victory in the Sringeri Assembly constituency in the 2013 Karnataka Legislative Assembly elections, continuing as the constituency's elected representative through 2018.",
            source = "Wikipedia / Election Records",
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2015",
            year = 2015,
            periodLabel = "2013–2017",
            title = "Healthcare & Education Support",
            category = "Healthcare",
            description = "Continued advocacy for government hospital upgrades, rural primary health centres, and educational facilities across Sringeri, Koppa, and Narasimharajapura areas.",
            source = "Public Constituency Focus Area",
            isVerifiedPublicRecord = false
        ),
        DevelopmentItem(
            id = "dev-2021",
            year = 2021,
            periodLabel = "2018–2022",
            title = "Political Secretary to the Chief Minister",
            category = "Administration",
            description = "Served as Political Secretary to the Chief Minister of Karnataka (2021–2023) under Chief Ministers B. S. Yediyurappa and Basavaraj Bommai, coordinating administrative and political matters at the state level.",
            source = "Wikipedia",
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2023",
            year = 2023,
            periodLabel = "2023–2026",
            title = "Sringeri Election Petition & Legal Review",
            category = "Governance",
            description = "Following the May 2023 assembly election where the initial margin was 201 votes, filed an election petition in the Karnataka High Court seeking re-verification and recount of postal ballots.",
            source = "The Indian Express",
            isVerifiedPublicRecord = true
        ),
        DevelopmentItem(
            id = "dev-2026",
            year = 2026,
            periodLabel = "2023–2026",
            title = "Declared MLA After Recount & Oath of Office",
            category = "Governance",
            description = "After court-directed recounting of postal votes revealed tallies placing D. N. Jeevaraj ahead by 52 votes, he was declared winner from Sringeri and took the oath of office as MLA.",
            source = "The Indian Express / BJP Official Website",
            isVerifiedPublicRecord = true
        )
    )

    val timeline = listOf(
        TimelineMilestone(
            year = "1994",
            heading = "First Assembly Contest",
            detail = "Contested from Sringeri Assembly constituency; finished behind H. G. Govinda Gowda (Janata Dal).",
            source = "Wikipedia"
        ),
        TimelineMilestone(
            year = "1999",
            heading = "Second Assembly Contest",
            detail = "Contested from Sringeri; finished behind veteran leader D. B. Chandregowda (INC).",
            source = "Wikipedia"
        ),
        TimelineMilestone(
            year = "2004",
            heading = "First MLA Victory",
            detail = "Won Sringeri seat by defeating sitting Congress MLA D. B. Chandregowda by 18,221 votes.",
            source = "Wikipedia"
        ),
        TimelineMilestone(
            year = "2008",
            heading = "Re-elected (2nd Term)",
            detail = "Successfully retained Sringeri Assembly constituency for a second consecutive term.",
            source = "Wikipedia"
        ),
        TimelineMilestone(
            year = "2012–2013",
            heading = "Cabinet Minister",
            detail = "Served as Minister of Food, Civil Supplies & Consumer Affairs under CM Jagadish Shettar.",
            source = "Wikipedia"
        ),
        TimelineMilestone(
            year = "2013",
            heading = "Re-elected (3rd Term)",
            detail = "Won third consecutive term representing Sringeri in the Karnataka Legislative Assembly.",
            source = "Wikipedia"
        ),
        TimelineMilestone(
            year = "2018",
            heading = "Close Electoral Contest",
            detail = "Narrowly lost Sringeri to T. D. Rajegowda (INC) by 1,989 votes.",
            source = "Wikipedia"
        ),
        TimelineMilestone(
            year = "2021–2023",
            heading = "Political Secretary to CM",
            detail = "Served under Chief Ministers B. S. Yediyurappa and Basavaraj Bommai.",
            source = "Wikipedia"
        ),
        TimelineMilestone(
            year = "2023–2026",
            heading = "Recount & Return to Assembly",
            detail = "Following High Court-ordered postal ballot recount of the 2023 election, declared winner by 52 votes and took oath as Sringeri MLA.",
            source = "The Indian Express / BJP Official Website"
        )
    )
}
