package com.example.campusconnect.presentation.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.Report
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.campusconnect.core.navigation.Routes
import com.example.campusconnect.core.ui.components.*
import com.example.campusconnect.domain.model.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onDone: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(1100)
        onDone()
    }
    val scale by animateFloatAsState(targetValue = 1f, animationSpec = tween(900, easing = FastOutSlowInEasing), label = "logo")
    Box(
        Modifier.fillMaxSize().background(Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.secondary))),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size((92 * scale).dp).clip(RoundedCornerShape(30.dp)).background(Color.White.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.School, contentDescription = null, modifier = Modifier.size(54.dp), tint = Color.White)
            }
            Spacer(Modifier.height(18.dp))
            Text("Campus Connect Pro", color = Color.White, style = MaterialTheme.typography.headlineMedium)
            Text("One campus. Every feature.", color = Color.White.copy(alpha = 0.82f), style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun OnboardingScreen(onDone: () -> Unit) {
    val pages = listOf(
        Triple("Connect", "Social feed, chat, clubs and official announcements in one polished native app.", "💬"),
        Triple("Study", "Upload notes, preview PDFs, plan exams and discover verified resources.", "📚"),
        Triple("Campus Life", "Events, marketplace, lost & found, complaints, safety SOS and gamification.", "🚀")
    )
    var page by rememberSaveable { mutableStateOf(0) }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.SpaceBetween) {
        Spacer(Modifier.height(12.dp))
        ElevatedCard(shape = RoundedCornerShape(36.dp), modifier = Modifier.fillMaxWidth().weight(1f)) {
            Column(Modifier.fillMaxSize().padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Text(pages[page].third, style = MaterialTheme.typography.displaySmall)
                Spacer(Modifier.height(22.dp))
                Text(pages[page].first, style = MaterialTheme.typography.headlineMedium)
                Text(pages[page].second, textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(24.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    pages.indices.forEach { index ->
                        Box(Modifier.size(width = if (index == page) 28.dp else 8.dp, height = 8.dp).clip(CircleShape).background(if (index == page) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant))
                    }
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        PremiumButton(text = if (page == pages.lastIndex) "Start Campus Connect" else "Continue", onClick = {
            if (page == pages.lastIndex) onDone() else page++
        })
        TextButton(onClick = onDone, modifier = Modifier.fillMaxWidth()) { Text("Skip onboarding") }
    }
}

@Composable
fun LoginScreen(user: CampusUser, onLogin: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("Welcome back", style = MaterialTheme.typography.displaySmall)
        Text("Demo login is enabled so the project runs before Firebase setup.", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(24.dp))
        ElevatedCard(shape = RoundedCornerShape(32.dp)) {
            Column(Modifier.padding(22.dp)) {
                ProfileAvatar(user.name, online = true, modifier = Modifier.size(64.dp))
                Spacer(Modifier.height(16.dp))
                Text(user.name, style = MaterialTheme.typography.headlineMedium)
                Text("${user.department} • Semester ${user.semester}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(12.dp))
                VerifiedBadge(user.role, user.verified)
                Spacer(Modifier.height(22.dp))
                OutlinedTextField(value = user.email, onValueChange = {}, readOnly = true, modifier = Modifier.fillMaxWidth(), label = { Text("Email") })
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(value = "campus-demo", onValueChange = {}, readOnly = true, modifier = Modifier.fillMaxWidth(), label = { Text("Password") }, visualTransformation = PasswordVisualTransformation())
                Spacer(Modifier.height(18.dp))
                PremiumButton(text = "Open Super App", icon = Icons.Rounded.Lock, onClick = onLogin)
            }
        }
    }
}

@Composable
fun ErrorScreen(message: String) {
    EmptyState("Something failed", message, "⚠️")
}

@Composable
fun HomeScreen(snapshot: CampusSnapshot, onRoute: (String) -> Unit) {
    val quickActions = listOf(
        QuickAction("Feed", "Campus pulse", Routes.Feed, "🔥"),
        QuickAction("Events", "QR passes", Routes.Events, "🎟️"),
        QuickAction("Notes", "Verified PDFs", Routes.Notes, "📚"),
        QuickAction("Lost & Found", "Map-ready", Routes.LostFound, "🔎"),
        QuickAction("Marketplace", "Safe deals", Routes.Marketplace, "🛒"),
        QuickAction("Complaints", "Track ticket", Routes.Complaints, "🧾"),
        QuickAction("AI Assistant", "Study helper", Routes.Ai, "✨"),
        QuickAction("Safety", "SOS tools", Routes.Safety, "🚨")
    )
    LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            CampusGradientHeader(
                title = "Hi, ${snapshot.currentUser.name.split(' ').first()}",
                subtitle = "${snapshot.currentUser.department} • Sem ${snapshot.currentUser.semester} • ${snapshot.currentUser.reputationPoints} reputation points",
                trailing = { ProfileAvatar(snapshot.currentUser.name, true) },
                content = { SearchField(value = "", onValueChange = {}, hint = "Search notes, events, people, marketplace") }
            )
        }
        item {
            Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricPill(snapshot.posts.size.toString(), "Posts", Modifier.weight(1f))
                MetricPill(snapshot.events.sumOf { it.registrationCount }.toString(), "Registrations", Modifier.weight(1f))
                MetricPill(snapshot.complaints.count { it.status != ComplaintStatus.Resolved }.toString(), "Open tickets", Modifier.weight(1f))
            }
        }
        item { SectionHeader("Quick actions", "Everything important in one tap") }
        item {
            LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.height(50.dp).padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp), userScrollEnabled = false) {
                items(quickActions.size) { index -> QuickActionCard(quickActions[index]) { onRoute(quickActions[index].route) } }
            }
        }
        item { SectionHeader("Important announcement", action = "All", onAction = { onRoute(Routes.Announcements) }) }
        item { snapshot.announcements.firstOrNull()?.let { AnnouncementCard(it) } }
        item { SectionHeader("Trending campus posts", action = "Open feed", onAction = { onRoute(Routes.Feed) }) }
        items(snapshot.posts.take(2), key = { it.postId }) { PostCard(it) { onRoute(Routes.postDetail(it.postId)) } }
        item { SectionHeader("Upcoming events", action = "Events", onAction = { onRoute(Routes.Events) }) }
        items(snapshot.events.take(2), key = { it.eventId }) { event -> EventCard(event, onRegister = { onRoute(Routes.qrPass(event.eventId)) }, onClick = { onRoute(Routes.eventDetail(event.eventId)) }) }
        item { Spacer(Modifier.height(90.dp)) }
    }
}

@Composable
fun ExploreScreen(snapshot: CampusSnapshot, onRoute: (String) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    val categories = listOf(
        QuickAction("Announcements", "Official notices", Routes.Announcements, "📢"),
        QuickAction("Clubs", "Communities", Routes.Clubs, "👥"),
        QuickAction("Leaderboard", "Gamification", Routes.Gamification, "🏆"),
        QuickAction("Admin", "Dashboard", Routes.Admin, "🛡️"),
        QuickAction("Faculty", "Academic tools", Routes.Faculty, "👩‍🏫"),
        QuickAction("Placement", "Career", Routes.Placement, "💼"),
        QuickAction("Study Planner", "Productivity", Routes.Study, "⏱️"),
        QuickAction("Notifications", "Deep links", Routes.Notifications, "🔔")
    )
    LazyColumn(Modifier.fillMaxSize()) {
        item { CampusGradientHeader("Explore", "Search every campus module", content = { SearchField(query, { query = it }, "Search students, notes, books, events") }) }
        item { SectionHeader("Feature universe", "Modules included in this project") }
        item {
            LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.height(50.dp).padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp), userScrollEnabled = false) {
                items(categories.size) { index -> QuickActionCard(categories[index]) { onRoute(categories[index].route) } }
            }
        }
        item { SectionHeader("Recommended for you") }
        items(snapshot.notes.take(2), key = { it.noteId }) { NoteCard(it) }
        items(snapshot.marketplace.take(1), key = { it.listingId }) { MarketplaceCard(it) }
        item { Spacer(Modifier.height(90.dp)) }
    }
}

@Composable
fun ProfileScreen(snapshot: CampusSnapshot, onRoute: (String) -> Unit) {
    val user = snapshot.currentUser
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            CampusGradientHeader(user.name, user.bio, trailing = { ProfileAvatar(user.name, true, Modifier.size(72.dp)) }) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MetricPill(user.reputationPoints.toString(), "Points", Modifier.weight(1f))
                    MetricPill(user.badges.size.toString(), "Badges", Modifier.weight(1f))
                    MetricPill(snapshot.clubs.count { it.joined }.toString(), "Clubs", Modifier.weight(1f))
                }
            }
        }
        item { SectionHeader("Identity") }
        item {
            ElevatedCard(Modifier.fillMaxWidth().padding(horizontal = 18.dp), shape = RoundedCornerShape(28.dp)) {
                Column(Modifier.padding(18.dp)) {
                    VerifiedBadge(user.role, user.verified)
                    Spacer(Modifier.height(12.dp))
                    Text("Roll No: ${user.rollNumber}")
                    Text("Email: ${user.email}")
                    Text("Phone: ${user.phone}")
                    Spacer(Modifier.height(12.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) { items(user.skills) { StatusChip(it, highlighted = true) } }
                }
            }
        }
        item { SectionHeader("My activity") }
        item {
            val actions = listOf(
                QuickAction("Saved Notes", "Offline-ready", Routes.Notes, "📚"),
                QuickAction("My Listings", "Marketplace", Routes.Marketplace, "🛒"),
                QuickAction("Complaints", "Tracking", Routes.Complaints, "🧾"),
                QuickAction("Settings", "Privacy", Routes.Settings, "⚙️")
            )
            LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.height(246.dp).padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp), userScrollEnabled = false) {
                items(actions.size) { index -> QuickActionCard(actions[index]) { onRoute(actions[index].route) } }
            }
        }
        item { SectionHeader("Achievements") }
        item { LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp), contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 18.dp)) { items(snapshot.badges) { Box(Modifier.width(190.dp)) { BadgeCard(it) } } } }
        item { Spacer(Modifier.height(90.dp)) }
    }
}

@Composable
fun FeedScreen(posts: List<Post>, onBack: (() -> Unit)? = null, onPost: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Campus Feed", "Social posts, academic updates and moderated campus pulse", Icons.Rounded.LocalFireDepartment, onBack) }
        item { FilterRow(listOf("General", "Academic", "Placement", "Events", "Lost & Found", "Marketplace")) }
        items(posts, key = { it.postId }) { PostCard(it) { onPost(it.postId) } }
    }
}

@Composable
fun EventListScreen(events: List<Event>, onBack: (() -> Unit)? = null, onEvent: (String) -> Unit, onRegister: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Events", "Workshops, hackathons, QR check-in and certificates", Icons.Rounded.Event, onBack) }
        item { FilterRow(listOf("Featured", "Technical", "Workshop", "Cultural", "Placement")) }
        items(events, key = { it.eventId }) { EventCard(it, onRegister = { onRegister(it.eventId) }, onClick = { onEvent(it.eventId) }) }
    }
}

@Composable
fun NotesListScreen(notes: List<Note>, onBack: (() -> Unit)? = null) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Notes Library", "Verified PDFs, ratings, downloads and offline folders", Icons.Rounded.Book, onBack) }
        item { FilterRow(listOf("Popular", "Verified", "CSE", "Sem 6", "Saved", "Recent")) }
        items(notes, key = { it.noteId }) { NoteCard(it) }
    }
}

@Composable
fun LostFoundListScreen(itemsList: List<LostFoundItem>, onBack: (() -> Unit)? = null) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Lost & Found", "Claim verification, safety tips and map-ready item tracking", Icons.Rounded.LocationOn, onBack) }
        item { FilterRow(listOf("Lost", "Found", "Nearby", "ID Card", "Wallet", "Documents")) }
        items(itemsList, key = { it.itemId }) { LostFoundCard(it) }
    }
}

@Composable
fun MarketplaceScreen(listings: List<MarketplaceListing>, onBack: (() -> Unit)? = null) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Marketplace", "Buy, sell, exchange and giveaway safely inside campus", Icons.Rounded.Storefront, onBack) }
        item { FilterRow(listOf("Books", "Electronics", "Project Kits", "Lowest Price", "Trusted Sellers")) }
        items(listings, key = { it.listingId }) { MarketplaceCard(it) }
    }
}

@Composable
fun ComplaintListScreen(complaints: List<Complaint>, onBack: (() -> Unit)? = null, onComplaint: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Complaint Box", "Private tickets, anonymous reports and delivery-style tracking", Icons.Rounded.Report, onBack) }
        item { FilterRow(listOf("All", "Open", "High", "Anonymous", "Resolved")) }
        items(complaints, key = { it.complaintId }) { ComplaintCard(it) { onComplaint(it.complaintId) } }
    }
}

@Composable
fun ChatListScreen(chats: List<ChatPreview>, onBack: (() -> Unit)? = null, onChat: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Real-Time Chat", "Participants-only conversations with marketplace and complaint threads", Icons.Rounded.Chat, onBack) }
        items(chats, key = { it.chatId }) { ChatRow(it) { onChat(it.chatId) } }
    }
}

@Composable
fun AnnouncementsScreen(itemsList: List<Announcement>, onBack: (() -> Unit)? = null) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Announcements", "Official notice board with priority and acknowledgement support", Icons.Rounded.Campaign, onBack) }
        items(itemsList, key = { it.announcementId }) { AnnouncementCard(it) }
    }
}

@Composable
fun ClubsScreen(clubs: List<Club>, onBack: (() -> Unit)? = null, onJoin: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Clubs", "Communities, memberships, events and club admin tools", Icons.Rounded.Groups, onBack) }
        items(clubs, key = { it.clubId }) { ClubCard(it, onJoin = { onJoin(it.clubId) }) }
    }
}

@Composable
fun AiAssistantScreen(onBack: () -> Unit, ask: (String, (String) -> Unit) -> Unit) {
    var question by rememberSaveable { mutableStateOf("") }
    val messages = remember { mutableStateListOf("AI: Ask about notes, events, placement, complaints or app features.") }
    Column(Modifier.fillMaxSize()) {
        ScreenHeader("AI Campus Assistant", "Secure backend-ready assistant. Do not put API keys in the Android app.", Icons.Rounded.AutoAwesome, onBack)
        LazyColumn(Modifier.weight(1f).padding(vertical = 8.dp)) {
            items(messages) { msg ->
                val mine = msg.startsWith("You:")
                MessageBubble(ChatMessage(msg.hashCode().toString(), if (mine) "You" else "AI", msg.removePrefix("You: ").removePrefix("AI: "), "Now", mine, true))
            }
        }
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(question, { question = it }, modifier = Modifier.weight(1f), placeholder = { Text("Ask campus AI...") }, shape = RoundedCornerShape(22.dp))
            Spacer(Modifier.width(8.dp))
            IconButton(onClick = {
                val q = question
                if (q.isNotBlank()) {
                    messages.add("You: $q")
                    question = ""
                    ask(q) { answer -> messages.add("AI: $answer") }
                }
            }) { Icon(Icons.Rounded.Send, contentDescription = "Send") }
        }
    }
}

@Composable
fun SafetyScreen(onBack: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Safety SOS", "Emergency tools with confirmation, trusted contacts and live-location structure", Icons.Rounded.Shield, onBack) }
        item {
            ElevatedCard(Modifier.fillMaxWidth().padding(18.dp), shape = RoundedCornerShape(34.dp), colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("SOS", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.onErrorContainer)
                    Text("Hold to alert campus security and trusted contacts", color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.8f), textAlign = TextAlign.Center)
                    Spacer(Modifier.height(18.dp))
                    Button(onClick = {}, shape = CircleShape, modifier = Modifier.size(148.dp)) { Text("SEND\nSOS", textAlign = TextAlign.Center) }
                }
            }
        }
        item { SectionHeader("Quick safety actions") }
        items(listOf("Call Campus Security", "Share Live Location", "Fake Call", "Siren Alarm", "Report Ragging", "Report Harassment")) { action ->
            ActionRow(action, "Ready for runtime permission and contact integration", Icons.Rounded.Shield)
        }
    }
}

@Composable
fun GamificationScreen(snapshot: CampusSnapshot, onBack: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Gamification", "Reputation, levels, badges and leaderboards", Icons.Rounded.LocalFireDepartment, onBack) }
        item {
            ElevatedCard(Modifier.fillMaxWidth().padding(18.dp), shape = RoundedCornerShape(30.dp)) {
                Column(Modifier.padding(20.dp)) {
                    Text("Level 18 • Campus Builder", style = MaterialTheme.typography.headlineMedium)
                    Text("${snapshot.currentUser.reputationPoints} / 4000 XP", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(12.dp))
                    LinearProgressIndicator(progress = { snapshot.currentUser.reputationPoints / 4000f }, modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(8.dp)))
                }
            }
        }
        item { SectionHeader("Badges") }
        item {
            LazyVerticalGrid(GridCells.Fixed(2), modifier = Modifier.height(560.dp).padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp), userScrollEnabled = false) {
                items(snapshot.badges.size) { index -> BadgeCard(snapshot.badges[index]) }
            }
        }
    }
}

@Composable
fun AdminDashboardScreen(snapshot: CampusSnapshot, onBack: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Admin Dashboard", "Users, moderation, complaints, analytics and remote-config controls", Icons.Rounded.AdminPanelSettings, onBack) }
        item {
            LazyVerticalGrid(GridCells.Fixed(2), modifier = Modifier.height(510.dp).padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp), userScrollEnabled = false) {
                items(snapshot.adminStats.size) { index -> AdminStatCard(snapshot.adminStats[index]) }
            }
        }
        item { SectionHeader("Moderation queue") }
        items(snapshot.complaints.take(2)) { ComplaintCard(it) }
        item { SectionHeader("Role controls") }
        items(listOf("Verify students", "Block/unblock users", "Approve events", "Approve notes", "Send push notification", "Export complaint report")) { ActionRow(it, "Admin-only secure operation placeholder", Icons.Rounded.Check) }
    }
}

@Composable
fun FacultyDashboardScreen(snapshot: CampusSnapshot, onBack: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Faculty Dashboard", "Academic announcements, verified notes and assigned complaints", Icons.Rounded.School, onBack) }
        item { SectionHeader("Review queue") }
        items(snapshot.notes.filter { !it.verifiedByFaculty }.ifEmpty { snapshot.notes.take(1) }) { NoteCard(it) }
        item { SectionHeader("Academic actions") }
        items(listOf("Post exam notice", "Upload verified notes", "Create workshop", "Reply to assigned complaint", "View event attendance", "Student query inbox")) { ActionRow(it, "Faculty role action with Firestore rules support", Icons.Rounded.Assignment) }
    }
}

@Composable
fun PlacementScreen(drives: List<PlacementDrive>, onBack: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Placement & Career", "Drives, eligibility, prep resources and AI resume tips", Icons.Rounded.Work, onBack) }
        items(drives, key = { it.id }) { drive ->
            ElevatedCard(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(26.dp)) {
                Column(Modifier.padding(18.dp)) {
                    Text(drive.company, style = MaterialTheme.typography.headlineMedium)
                    Text(drive.role, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Text(drive.eligibility, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(10.dp))
                    Text("Drive date: ${drive.date} • ${drive.registered} registered")
                    Spacer(Modifier.height(12.dp))
                    FilledTonalButton(onClick = {}) { Text("Register / Save") }
                }
            }
        }
    }
}

@Composable
fun StudyPlannerScreen(tasks: List<StudyTask>, onBack: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Study Planner", "Exam countdown, Pomodoro, progress and AI-generated plan", Icons.Rounded.School, onBack) }
        items(tasks, key = { it.id }) { task ->
            ElevatedCard(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(26.dp)) {
                Column(Modifier.padding(18.dp)) {
                    Text(task.title, style = MaterialTheme.typography.titleLarge)
                    Text("${task.subject} • Due ${task.due}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(12.dp))
                    LinearProgressIndicator(progress = { task.progress }, modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(8.dp)))
                }
            }
        }
    }
}

@Composable
fun NotificationsScreen(itemsList: List<NotificationItem>, onBack: () -> Unit, onRead: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Notifications", "FCM history, deep links and read/unread state", Icons.Rounded.Notifications, onBack) }
        items(itemsList, key = { it.notificationId }) { item ->
            ElevatedCard(onClick = { onRead(item.notificationId) }, modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp).alpha(if (item.read) 0.72f else 1f), shape = RoundedCornerShape(24.dp)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Notifications, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(item.title, style = MaterialTheme.typography.titleMedium)
                        Text(item.body, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    StatusChip(item.type, highlighted = !item.read)
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(user: CampusUser, onBack: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Settings & Privacy", "Theme, notifications, privacy, help and account controls", Icons.Rounded.Settings, onBack) }
        items(listOf("Dynamic color", "Dark mode follows system", "Mute marketplace notifications", "Hide last seen", "Require profile verification", "Haptic feedback")) { setting ->
            var checked by rememberSaveable { mutableStateOf(true) }
            Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(setting, style = MaterialTheme.typography.titleMedium)
                    Text("Preference saved with DataStore in production mode", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = checked, onCheckedChange = { checked = it })
            }
            HorizontalDivider(Modifier.padding(horizontal = 18.dp), DividerDefaults.Thickness, DividerDefaults.color)
        }
        item { ActionRow("Logout ${user.name}", "Firebase Auth sign-out hook ready", Icons.Rounded.Person) }
    }
}

@Composable
fun CreatePostScreen(onBack: () -> Unit, onCreate: (String, String, Boolean) -> Unit) {
    var content by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("General") }
    var anonymous by rememberSaveable { mutableStateOf(false) }
    FormShell("Create Post", "Public, department, semester and club visibility are repository-ready", Icons.Rounded.EditNote, onBack) {
        OutlinedTextField(content, { content = it }, modifier = Modifier.fillMaxWidth().height(140.dp), label = { Text("What is happening on campus?") })
        OutlinedTextField(category, { category = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Category") })
        ToggleRow("Anonymous post", anonymous) { anonymous = it }
        PremiumButton("Publish Post", Icons.Rounded.Send, { onCreate(content, category, anonymous); onBack() })
    }
}

@Composable
fun UploadNotesScreen(onBack: () -> Unit, onUpload: (String, String) -> Unit) {
    var title by rememberSaveable { mutableStateOf("") }
    var subject by rememberSaveable { mutableStateOf("") }
    FormShell("Upload Notes", "PDF picker/storage upload can be connected after Firebase setup", Icons.Rounded.Book, onBack) {
        OutlinedTextField(title, { title = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Note title") })
        OutlinedTextField(subject, { subject = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Subject") })
        FilterRow(listOf("PDF", "Unit", "Semester", "Faculty approval", "Thumbnail"))
        PremiumButton("Upload Metadata", Icons.Rounded.Check, { onUpload(title, subject); onBack() })
    }
}

@Composable
fun AddLostFoundScreen(onBack: () -> Unit, onCreate: (String, String, String) -> Unit) {
    var title by rememberSaveable { mutableStateOf("") }
    var type by rememberSaveable { mutableStateOf("Lost") }
    var location by rememberSaveable { mutableStateOf("") }
    FormShell("Add Lost / Found", "Map picker, image proof and claim-question structure included", Icons.Rounded.LocationOn, onBack) {
        OutlinedTextField(title, { title = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Item title") })
        OutlinedTextField(type, { type = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Lost or Found") })
        OutlinedTextField(location, { location = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Location") })
        PremiumButton("Publish Item", Icons.Rounded.Check, { onCreate(title, type, location); onBack() })
    }
}

@Composable
fun AddListingScreen(onBack: () -> Unit, onCreate: (String, Int, String) -> Unit) {
    var title by rememberSaveable { mutableStateOf("") }
    var price by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("Books") }
    FormShell("Sell Campus Item", "Safe student marketplace with chat and trusted seller flow", Icons.Rounded.Storefront, onBack) {
        OutlinedTextField(title, { title = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Listing title") })
        OutlinedTextField(price, { price = it.filter(Char::isDigit) }, modifier = Modifier.fillMaxWidth(), label = { Text("Price") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
        OutlinedTextField(category, { category = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Category") })
        PremiumButton("Add Listing", Icons.Rounded.Check, { onCreate(title, price.toIntOrNull() ?: 0, category); onBack() })
    }
}

@Composable
fun CreateComplaintScreen(onBack: () -> Unit, onCreate: (String, String, String, Boolean) -> Unit) {
    var title by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("Wi-Fi") }
    var priority by rememberSaveable { mutableStateOf("Medium") }
    var anonymous by rememberSaveable { mutableStateOf(false) }
    FormShell("Create Complaint", "Ticket number, privacy and timeline are generated instantly", Icons.Rounded.Report, onBack) {
        OutlinedTextField(title, { title = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Complaint title") })
        OutlinedTextField(category, { category = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Category") })
        OutlinedTextField(priority, { priority = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Priority") })
        ToggleRow("Submit anonymously", anonymous) { anonymous = it }
        PremiumButton("Submit Ticket", Icons.Rounded.Check, { onCreate(title, category, priority, anonymous); onBack() })
    }
}

@Composable
fun EventDetailScreen(event: Event?, onBack: () -> Unit, onRegister: (String) -> Unit) {
    if (event == null) { EmptyState("Event missing", "This event was not found", "🎟️"); return }
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader(event.title, event.description, Icons.Rounded.Event, onBack) }
        item { EventCard(event, onRegister = { onRegister(event.eventId) }) }
        item { SectionHeader("Event details") }
        items(listOf("Venue: ${event.venue}", "Time: ${event.startLabel} - ${event.endLabel}", "Organizer: ${event.organizerName}", "Capacity: ${event.capacity}", "Speaker: ${event.speakerDetails.ifBlank { "To be announced" }}")) {
            ActionRow(it, "", Icons.Rounded.Check)
        }
    }
}

@Composable
fun PostDetailScreen(post: Post?, onBack: () -> Unit) {
    if (post == null) { EmptyState("Post missing", "This post was not found", "📝"); return }
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader("Post Detail", "Comments, replies, reporting and moderation hooks", Icons.Rounded.Favorite, onBack) }
        item { PostCard(post) }
        item { SectionHeader("Comments") }
        items(listOf("This is helpful for exam prep.", "Pinned this in our group.", "Can faculty verify this update?")) { comment ->
            ActionRow(comment, "Student comment • just now", Icons.Rounded.Chat)
        }
    }
}

@Composable
fun ChatDetailScreen(chat: ChatPreview?, messages: List<ChatMessage>, onBack: () -> Unit, onSend: (String) -> Unit) {
    var text by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize()) {
        ScreenHeader(chat?.title ?: "Chat", chat?.subtitle ?: "Participants only", Icons.Rounded.Chat, onBack)
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) { items(messages, key = { it.messageId }) { MessageBubble(it) } }
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(text, { text = it }, modifier = Modifier.weight(1f), placeholder = { Text("Message") }, shape = RoundedCornerShape(22.dp))
            Spacer(Modifier.width(8.dp))
            IconButton(onClick = { onSend(text); text = "" }) { Icon(Icons.Rounded.Send, contentDescription = "Send") }
        }
    }
}

@Composable
fun ComplaintDetailScreen(complaint: Complaint?, onBack: () -> Unit) {
    if (complaint == null) { EmptyState("Complaint missing", "This ticket was not found", "🧾"); return }
    LazyColumn(Modifier.fillMaxSize()) {
        item { ScreenHeader(complaint.ticketNumber, complaint.title, Icons.Rounded.Report, onBack) }
        item { ComplaintCard(complaint) }
        item { SectionHeader("Tracking timeline") }
        item { Timeline(complaint.timeline) }
    }
}

@Composable
fun QrPassScreen(event: Event?, userName: String, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        ScreenHeader("Event QR Pass", event?.title ?: "Campus event", Icons.Rounded.QrCode2, onBack)
        QrCodeCard(seed = "${event?.eventId}-$userName", label = userName)
        Text("Event: ${event?.title ?: "Unknown"}", modifier = Modifier.padding(horizontal = 24.dp), style = MaterialTheme.typography.titleMedium)
        Text("Venue: ${event?.venue ?: "Campus"}", modifier = Modifier.padding(horizontal = 24.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun ScreenHeader(title: String, subtitle: String, icon: ImageVector, onBack: (() -> Unit)? = null) {
    CampusGradientHeader(
        title = title,
        subtitle = subtitle,
        trailing = {
            if (onBack != null) IconButton(onClick = onBack) { Icon(Icons.Rounded.ArrowBack, contentDescription = "Back", tint = Color.White) }
            else Box(Modifier.size(48.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) { Icon(icon, contentDescription = null, tint = Color.White) }
        }
    )
}

@Composable
private fun FilterRow(labels: List<String>) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 10.dp)) {
        items(labels) { StatusChip(it, highlighted = it == labels.first()) }
    }
}

@Composable
private fun ActionRow(title: String, subtitle: String, icon: ImageVector) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(46.dp).clip(RoundedCornerShape(16.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (subtitle.isNotBlank()) Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ToggleRow(text: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(text, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun FormShell(title: String, subtitle: String, icon: ImageVector, onBack: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize()) {
        ScreenHeader(title, subtitle, icon, onBack)
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            content()
        }
    }
}
