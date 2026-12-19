package com.sringeri.dnjeevaraj

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.IconButton
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sringeri.dnjeevaraj.data.AppData
import com.sringeri.dnjeevaraj.data.AppLanguage
import com.sringeri.dnjeevaraj.data.DevelopmentItem
import com.sringeri.dnjeevaraj.data.NewsItem
import com.sringeri.dnjeevaraj.data.RemoteSync
import com.sringeri.dnjeevaraj.data.SocialLinks
import com.sringeri.dnjeevaraj.data.TimelineMilestone
import com.sringeri.dnjeevaraj.ui.theme.BjpGreen
import com.sringeri.dnjeevaraj.ui.theme.BjpGreenContainer
import com.sringeri.dnjeevaraj.ui.theme.DNJeevarajTheme
import com.sringeri.dnjeevaraj.ui.theme.DarkScreenBgBrush
import com.sringeri.dnjeevaraj.ui.theme.OnBjpGreenContainer
import com.sringeri.dnjeevaraj.ui.theme.OrangeHeaderBrush
import com.sringeri.dnjeevaraj.ui.theme.OrangeScreenBgBrush
import com.sringeri.dnjeevaraj.ui.theme.SaffronContainer
import com.sringeri.dnjeevaraj.ui.theme.SaffronDark
import com.sringeri.dnjeevaraj.ui.theme.SaffronPrimary
import com.sringeri.dnjeevaraj.ui.theme.TextSecondary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var isDarkMode by remember { mutableStateOf(false) }
            DNJeevarajTheme(darkTheme = isDarkMode) {
                MainApp(
                    isDarkMode = isDarkMode,
                    onToggleDarkMode = { isDarkMode = !isDarkMode }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainApp(isDarkMode: Boolean, onToggleDarkMode: () -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var language by remember { mutableStateOf(AppLanguage.EN) }
    var selectedDevelopment by remember { mutableStateOf<DevelopmentItem?>(null) }
    var developments by remember { mutableStateOf(AppData.developments) }
    var socialLinks by remember { mutableStateOf(SocialLinks()) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(Unit) {
        val remote = withContext(Dispatchers.IO) { RemoteSync.fetch() }
        if (remote != null) {
            developments = remote.developments
            socialLinks = remote.socialLinks
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.jeevaraj_photo),
                            contentDescription = "D. N. Jeevaraj Photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            Text(
                                text = AppData.profile.name.get(language),
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp,
                                lineHeight = 19.sp
                            )
                            Text(
                                text = if (language == AppLanguage.EN) {
                                    "Sringeri Constituency • BJP"
                                } else {
                                    "ಶೃಂಗೇರಿ ಕ್ಷೇತ್ರ • ಬಿಜೆಪಿ"
                                },
                                fontSize = 11.sp,
                                lineHeight = 13.sp,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = onToggleDarkMode) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                            contentDescription = "Toggle Dark Mode",
                            tint = Color.White
                        )
                    }
                    LanguageToggle(
                        selected = language,
                        onToggle = {
                            language = if (language == AppLanguage.EN) AppLanguage.KN else AppLanguage.EN
                        }
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SaffronPrimary,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(32.dp),
                    shadowElevation = 14.dp,
                    border = androidx.compose.foundation.BorderStroke(
                        width = 1.dp,
                        color = if (isDarkMode) Color.White.copy(alpha = 0.16f) else Color.White.copy(alpha = 0.85f)
                    ),
                    color = if (isDarkMode) Color(0xFF1C1C1E).copy(alpha = 0.84f) else Color.White.copy(alpha = 0.82f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    NavigationBar(
                        containerColor = Color.Transparent,
                        tonalElevation = 0.dp
                    ) {
                        val navColors = androidx.compose.material3.NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = if (isDarkMode) Color(0xFFFFB370) else SaffronDark,
                            indicatorColor = SaffronPrimary,
                            unselectedIconColor = if (isDarkMode) Color(0xFFD1D5DB) else Color(0xFF6B7280),
                            unselectedTextColor = if (isDarkMode) Color(0xFFD1D5DB) else Color(0xFF6B7280)
                        )
                        NavigationBarItem(
                            selected = selectedTab == 0,
                            onClick = { selectedTab = 0 },
                            icon = { Icon(Icons.Filled.AccountCircle, contentDescription = "Profile") },
                            label = { Text(if (language == AppLanguage.EN) "Profile" else "ಪ್ರೊಫೈಲ್") },
                            colors = navColors
                        )
                        NavigationBarItem(
                            selected = selectedTab == 1,
                            onClick = { selectedTab = 1 },
                            icon = { Icon(Icons.Filled.ListAlt, contentDescription = "Developments") },
                            label = { Text(if (language == AppLanguage.EN) "Works" else "ಕಾಮಗಾರಿಗಳು") },
                            colors = navColors
                        )
                        NavigationBarItem(
                            selected = selectedTab == 2,
                            onClick = { selectedTab = 2 },
                            icon = { Icon(Icons.Filled.Newspaper, contentDescription = "News") },
                            label = { Text(if (language == AppLanguage.EN) "News" else "ಸುದ್ದಿ") },
                            colors = navColors
                        )
                        NavigationBarItem(
                            selected = selectedTab == 3,
                            onClick = { selectedTab = 3 },
                            icon = { Icon(Icons.Filled.History, contentDescription = "Timeline") },
                            label = { Text(if (language == AppLanguage.EN) "Timeline" else "ಕಾಲಾನುಕ್ರಮ") },
                            colors = navColors
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(if (isDarkMode) DarkScreenBgBrush else OrangeScreenBgBrush)
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                0 -> ProfileScreen(
                    language = language,
                    socialLinks = socialLinks,
                    onViewWorks = { selectedTab = 1 }
                )
                1 -> DevelopmentsScreen(
                    language = language,
                    items = developments,
                    onItemClick = { selectedDevelopment = it }
                )
                2 -> NewsScreen(language = language)
                3 -> TimelineScreen(language = language)
            }
        }
    }

    if (selectedDevelopment != null) {
        ModalBottomSheet(
            onDismissRequest = { selectedDevelopment = null },
            sheetState = sheetState
        ) {
            DevelopmentDetailSheet(item = selectedDevelopment!!, language = language)
        }
    }
}

@Composable
fun LanguageToggle(selected: AppLanguage, onToggle: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = Color.White.copy(alpha = 0.2f),
        modifier = Modifier
            .padding(end = 10.dp)
            .clickable { onToggle() }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LanguagePill(text = "EN", active = selected == AppLanguage.EN)
            Spacer(modifier = Modifier.width(2.dp))
            LanguagePill(text = "ಕನ್ನಡ", active = selected == AppLanguage.KN)
        }
    }
}

@Composable
fun LanguagePill(text: String, active: Boolean) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = if (active) Color.White else Color.Transparent
    ) {
        Text(
            text = text,
            color = if (active) SaffronDark else Color.White,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun ProfileScreen(
    language: AppLanguage,
    socialLinks: SocialLinks,
    onViewWorks: () -> Unit
) {
    val profile = AppData.profile
    val context = LocalContext.current

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(26.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(340.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.jeevaraj_photo),
                            contentDescription = "D. N. Jeevaraj Photo",
                            contentScale = ContentScale.Crop,
                            alignment = Alignment.TopCenter,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(90.dp)
                                .align(Alignment.BottomCenter)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.55f))
                                    )
                                )
                        )
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color.White.copy(alpha = 0.24f),
                            border = androidx.compose.foundation.BorderStroke(
                                width = 1.dp,
                                color = Color.White.copy(alpha = 0.65f)
                            ),
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 14.dp)
                        ) {
                            Text(
                                text = profile.party.get(language),
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = profile.name.get(language),
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 24.sp
                        )
                        Text(
                            text = profile.title.get(language),
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 16.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = "${profile.constituency.get(language)} • ${profile.districtState.get(language)}",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                InfoPillCard(
                    label = if (language == AppLanguage.EN) "Born" else "ಜನನ",
                    value = profile.dateOfBirth.get(language),
                    modifier = Modifier.weight(1f)
                )
                InfoPillCard(
                    label = if (language == AppLanguage.EN) "Birthplace" else "ಜನ್ಮಸ್ಥಳ",
                    value = profile.placeOfBirth.get(language),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFDC2626))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color(0xFFFEE2E2)
                    ) {
                        Text(
                            text = if (language == AppLanguage.EN) "IMPORTANT • CURRENT STATUS" else "ಪ್ರಮುಖ • ಪ್ರಸ್ತುತ ಸ್ಥಿತಿ",
                            color = Color(0xFF991B1B),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (language == AppLanguage.EN) {
                            "D. N. Jeevaraj is not the current sitting MLA. The matter regarding the Sringeri Assembly election is currently before the Supreme Court."
                        } else {
                            "ಡಿ. ಎನ್. ಜೀವರಾಜ್ ಅವರು ಪ್ರಸ್ತುತ ಹಾಲಿ ಶಾಸಕರಲ್ಲ. ಶೃಂಗೇರಿ ವಿಧಾನಸಭಾ ಚುನಾವಣೆಗೆ ಸಂಬಂಧಿಸಿದ ಪ್ರಕರಣವು ಪ್ರಸ್ತುತ ಸುಪ್ರೀಂ ಕೋರ್ಟ್‌ನಲ್ಲಿದೆ."
                        },
                        fontSize = 14.sp,
                        lineHeight = 21.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (language == AppLanguage.EN) "Biography" else "ಜೀವನ ಚರಿತ್ರೆ",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = profile.biography.get(language),
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (language == AppLanguage.EN) {
                            "Key Public Roles & Milestones"
                        } else {
                            "ಪ್ರಮುಖ ಹುದ್ದೆಗಳು ಮತ್ತು ಮೈಲಿಗಲ್ಲುಗಳು"
                        },
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    profile.highlights.forEach { item ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = BjpGreen,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = item.get(language),
                                fontSize = 14.sp,
                                lineHeight = 20.sp
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SaffronContainer,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onViewWorks() }
                    ) {
                        Text(
                            text = if (language == AppLanguage.EN) {
                                "Explore Year-wise Development Works →"
                            } else {
                                "ವರ್ಷವಾರು ಅಭಿವೃದ್ಧಿ ಕಾಮಗಾರಿಗಳನ್ನು ನೋಡಿ →"
                            },
                            color = SaffronDark,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                        )
                    }
                }
            }
        }

        item {
            SocialLinksCard(
                language = language,
                socialLinks = socialLinks,
                onOpenUrl = { url ->
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }
            )
        }

        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (language == AppLanguage.EN) {
                                "Sources & Attribution"
                            } else {
                                "ಮೂಲಗಳು ಮತ್ತು ಮಾಹಿತಿ ಆಧಾರ"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    profile.sources.forEach { src ->
                        Text(
                            text = "• ${src.get(language)}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InfoPillCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = value, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun SocialLinksCard(
    language: AppLanguage,
    socialLinks: SocialLinks,
    onOpenUrl: (String) -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Public,
                    contentDescription = null,
                    tint = SaffronPrimary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (language == AppLanguage.EN) {
                        "Connect on Social Media"
                    } else {
                        "ಸಾಮಾಜಿಕ ಜಾಲತಾಣಗಳಲ್ಲಿ ಸಂಪರ್ಕಿಸಿ"
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SocialButton("Facebook", Color(0xFF1877F2), Modifier.weight(1f)) {
                    onOpenUrl(socialLinks.facebook)
                }
                SocialButton("Instagram", Color(0xFFE1306C), Modifier.weight(1f)) {
                    onOpenUrl(socialLinks.instagram)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SocialButton("X (Twitter)", Color(0xFF111827), Modifier.weight(1f)) {
                    onOpenUrl(socialLinks.x)
                }
                SocialButton("YouTube", Color(0xFFFF0000), Modifier.weight(1f)) {
                    onOpenUrl(socialLinks.youtube)
                }
            }
        }
    }
}

@Composable
fun SocialButton(
    label: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = color,
        modifier = modifier.clickable { onClick() }
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp)
        ) {
            Text(
                text = label,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun DevelopmentsScreen(
    language: AppLanguage,
    items: List<DevelopmentItem>,
    onItemClick: (DevelopmentItem) -> Unit
) {
    var selectedPeriod by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }

    val filtered = remember(selectedPeriod, searchQuery, language, items) {
        items.filter { item ->
            val matchesPeriod = selectedPeriod == "All" || item.periodLabel == selectedPeriod
            val query = searchQuery.trim()
            val matchesQuery = query.isEmpty() ||
                item.title.en.contains(query, ignoreCase = true) ||
                item.title.kn.contains(query, ignoreCase = true) ||
                item.category.en.contains(query, ignoreCase = true) ||
                item.category.kn.contains(query, ignoreCase = true) ||
                item.description.en.contains(query, ignoreCase = true) ||
                item.description.kn.contains(query, ignoreCase = true) ||
                item.year.toString().contains(query)
            matchesPeriod && matchesQuery
        }.sortedByDescending { it.year }
    }

    val groupedByYear = remember(filtered) {
        filtered.groupBy { it.year }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (language == AppLanguage.EN) {
                        "Search year, road, water, governance..."
                    } else {
                        "ವರ್ಷ, ರಸ್ತೆ, ನೀರು, ಆಡಳಿತ ಹುಡುಕಿ..."
                    }
                )
            },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(AppData.periodFilters) { period ->
                FilterChip(
                    selected = selectedPeriod == period,
                    onClick = { selectedPeriod = period },
                    label = {
                        Text(
                            if (period == "All" && language == AppLanguage.KN) "ಎಲ್ಲಾ" else period
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SaffronPrimary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            groupedByYear.forEach { (year, itemsForYear) ->
                item(key = "header-$year") {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 6.dp, bottom = 2.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = SaffronPrimary
                        ) {
                            Text(
                                text = year.toString(),
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        HorizontalDivider(modifier = Modifier.weight(1f))
                    }
                }

                items(itemsForYear, key = { it.id }) { dev ->
                    DevelopmentCard(item = dev, language = language, onClick = { onItemClick(dev) })
                }
            }

            if (filtered.isEmpty()) {
                item {
                    Text(
                        text = if (language == AppLanguage.EN) {
                            "No entries match your filter."
                        } else {
                            "ಯಾವುದೇ ಮಾಹಿತಿ ಲಭ್ಯವಿಲ್ಲ."
                        },
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun DevelopmentCard(item: DevelopmentItem, language: AppLanguage, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = SaffronContainer
                ) {
                    Text(
                        text = item.category.get(language),
                        color = SaffronDark,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (item.isVerifiedPublicRecord) BjpGreenContainer else Color(0xFFEEEEEE)
                ) {
                    Text(
                        text = when {
                            item.isVerifiedPublicRecord && language == AppLanguage.EN -> "Public Record"
                            item.isVerifiedPublicRecord -> "ಸಾರ್ವಜನಿಕ ದಾಖಲೆ"
                            language == AppLanguage.EN -> "Focus Area"
                            else -> "ಆದ್ಯತಾ ವಲಯ"
                        },
                        color = if (item.isVerifiedPublicRecord) OnBjpGreenContainer else TextSecondary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.title.get(language),
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.description.get(language),
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (language == AppLanguage.EN) {
                    "Source: ${item.source.en}"
                } else {
                    "ಮೂಲ: ${item.source.kn}"
                },
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun DevelopmentDetailSheet(item: DevelopmentItem, language: AppLanguage) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = SaffronPrimary
            ) {
                Text(
                    text = "${item.year}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = item.category.get(language),
                color = SaffronDark,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = item.title.get(language),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = item.description.get(language),
            fontSize = 14.sp,
            lineHeight = 22.sp
        )
        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = if (language == AppLanguage.EN) {
                "Source: ${item.source.en}"
            } else {
                "ಮೂಲ: ${item.source.kn}"
            },
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun NewsScreen(language: AppLanguage) {
    var selectedNews by remember { mutableStateOf<NewsItem?>(null) }

    if (selectedNews != null) {
        val item = selectedNews!!
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.clickable { selectedNews = null }
            ) {
                Text(
                    text = if (language == AppLanguage.EN) "← Back to News" else "← ಸುದ್ದಿಗಳಿಗೆ ಹಿಂತಿರುಗಿ",
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = SaffronContainer
                    ) {
                        Text(
                            text = item.date.get(language),
                            color = SaffronDark,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }
                item {
                    Text(
                        text = item.headline.get(language),
                        fontSize = 24.sp,
                        lineHeight = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                item {
                    Text(
                        text = if (language == AppLanguage.EN) "Source: ${item.source.en}" else "ಮೂಲ: ${item.source.kn}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    HorizontalDivider()
                }
                item {
                    Text(
                        text = item.summary.get(language),
                        fontSize = 17.sp,
                        lineHeight = 28.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedNews = null }
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(vertical = 12.dp)
                        ) {
                            Text(
                                text = if (language == AppLanguage.EN) "Back to News List" else "ಸುದ್ದಿ ಪಟ್ಟಿಗೆ ಹಿಂತಿರುಗಿ",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(90.dp))
                }
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = if (language == AppLanguage.EN) "Latest News & Highlights" else "ಇತ್ತೀಚಿನ ಸುದ್ದಿಗಳು",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 2.dp)
                )
            }
            items(AppData.news, key = { it.id }) { item ->
                NewsCard(
                    item = item,
                    language = language,
                    onClick = { selectedNews = item }
                )
            }
        }
    }
}

@Composable
fun NewsCard(item: NewsItem, language: AppLanguage, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = SaffronContainer
            ) {
                Text(
                    text = item.date.get(language),
                    color = SaffronDark,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.headline.get(language),
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 21.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = item.summary.get(language),
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 19.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (language == AppLanguage.EN) "Source: ${item.source.en}" else "ಮೂಲ: ${item.source.kn}",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun TimelineScreen(language: AppLanguage) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                text = if (language == AppLanguage.EN) {
                    "Electoral & Administrative Timeline"
                } else {
                    "ಚುನಾವಣಾ ಮತ್ತು ಆಡಳಿತ ಕಾಲಾನುಕ್ರಮ"
                },
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }
        items(AppData.timeline) { milestone ->
            TimelineCard(milestone = milestone, language = language)
        }
        item {
            Text(
                text = "App Developed by D18 Media / Acharya Prajeeth",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 20.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun TimelineCard(milestone: TimelineMilestone, language: AppLanguage) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = SaffronContainer,
                modifier = Modifier.width(78.dp)
            ) {
                Text(
                    text = milestone.year,
                    color = SaffronDark,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = milestone.heading.get(language),
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = milestone.detail.get(language),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 19.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (language == AppLanguage.EN) {
                        "Source: ${milestone.source.en}"
                    } else {
                        "ಮೂಲ: ${milestone.source.kn}"
                    },
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
