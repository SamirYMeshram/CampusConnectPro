package com.example.campusconnect.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.AddCircle
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.campusconnect.core.navigation.Routes
import com.example.campusconnect.core.ui.components.CreateActionBottomSheet
import com.example.campusconnect.di.AppContainer
import com.example.campusconnect.presentation.screens.*
import com.example.campusconnect.presentation.viewmodel.CampusScreenState
import com.example.campusconnect.presentation.viewmodel.CampusViewModel
import com.example.campusconnect.presentation.viewmodel.CampusViewModelFactory

@Composable
fun CampusConnectRoot() {
    val navController = rememberNavController()
    val viewModel: CampusViewModel = viewModel(factory = CampusViewModelFactory(AppContainer.repository))
    val state by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.events.collect { snackbarHostState.showSnackbar(it) }
    }

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (val uiState = state) {
                CampusScreenState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                is CampusScreenState.Error -> ErrorScreen(uiState.message)
                is CampusScreenState.Ready -> {
                    val snapshot = uiState.snapshot
                    NavHost(navController = navController, startDestination = Routes.Splash) {
                        composable(Routes.Splash) { SplashScreen { navController.navigateAndClear(Routes.Onboarding) } }
                        composable(Routes.Onboarding) { OnboardingScreen(onDone = { navController.navigateAndClear(Routes.Login) }) }
                        composable(Routes.Login) { LoginScreen(snapshot.currentUser, onLogin = { navController.navigateAndClear(Routes.Main) }) }
                        composable(Routes.Main) { MainShell(navController, viewModel, snapshot) }
                        composable(Routes.Feed) { FeedScreen(snapshot.posts, onBack = { navController.popBackStack() }, onPost = { navController.navigate(Routes.postDetail(it)) }) }
                        composable(Routes.Events) { EventListScreen(snapshot.events, onBack = { navController.popBackStack() }, onEvent = { navController.navigate(Routes.eventDetail(it)) }, onRegister = viewModel::registerEvent) }
                        composable(Routes.Notes) { NotesListScreen(snapshot.notes, onBack = { navController.popBackStack() }) }
                        composable(Routes.LostFound) { LostFoundListScreen(snapshot.lostFoundItems, onBack = { navController.popBackStack() }) }
                        composable(Routes.Marketplace) { MarketplaceScreen(snapshot.marketplace, onBack = { navController.popBackStack() }) }
                        composable(Routes.Complaints) { ComplaintListScreen(snapshot.complaints, onBack = { navController.popBackStack() }, onComplaint = { navController.navigate(Routes.complaintDetail(it)) }) }
                        composable(Routes.Chats) { ChatListScreen(snapshot.chats, onBack = { navController.popBackStack() }, onChat = { navController.navigate(Routes.chatDetail(it)) }) }
                        composable(Routes.Announcements) { AnnouncementsScreen(snapshot.announcements, onBack = { navController.popBackStack() }) }
                        composable(Routes.Clubs) { ClubsScreen(snapshot.clubs, onBack = { navController.popBackStack() }, onJoin = viewModel::toggleClubJoin) }
                        composable(Routes.Ai) { AiAssistantScreen(onBack = { navController.popBackStack() }, ask = viewModel::askAssistant) }
                        composable(Routes.Safety) { SafetyScreen(onBack = { navController.popBackStack() }) }
                        composable(Routes.Gamification) { GamificationScreen(snapshot, onBack = { navController.popBackStack() }) }
                        composable(Routes.Admin) { AdminDashboardScreen(snapshot, onBack = { navController.popBackStack() }) }
                        composable(Routes.Faculty) { FacultyDashboardScreen(snapshot, onBack = { navController.popBackStack() }) }
                        composable(Routes.Placement) { PlacementScreen(snapshot.placementDrives, onBack = { navController.popBackStack() }) }
                        composable(Routes.Study) { StudyPlannerScreen(snapshot.studyTasks, onBack = { navController.popBackStack() }) }
                        composable(Routes.Notifications) { NotificationsScreen(snapshot.notifications, onBack = { navController.popBackStack() }, onRead = viewModel::markNotificationRead) }
                        composable(Routes.Settings) { SettingsScreen(snapshot.currentUser, onBack = { navController.popBackStack() }) }
                        composable(Routes.CreatePost) { CreatePostScreen(onBack = { navController.popBackStack() }, onCreate = viewModel::createPost) }
                        composable(Routes.UploadNotes) { UploadNotesScreen(onBack = { navController.popBackStack() }, onUpload = viewModel::uploadNote) }
                        composable(Routes.AddLostFound) { AddLostFoundScreen(onBack = { navController.popBackStack() }, onCreate = viewModel::createLostFound) }
                        composable(Routes.AddListing) { AddListingScreen(onBack = { navController.popBackStack() }, onCreate = viewModel::createListing) }
                        composable(Routes.CreateComplaint) { CreateComplaintScreen(onBack = { navController.popBackStack() }, onCreate = viewModel::createComplaint) }
                        composable(Routes.EventDetail, arguments = listOf(navArgument("eventId") { type = NavType.StringType })) { entry ->
                            val event = snapshot.events.firstOrNull { it.eventId == entry.arguments?.getString("eventId") }
                            EventDetailScreen(event, onBack = { navController.popBackStack() }, onRegister = { id -> viewModel.registerEvent(id); navController.navigate(Routes.qrPass(id)) })
                        }
                        composable(Routes.PostDetail, arguments = listOf(navArgument("postId") { type = NavType.StringType })) { entry ->
                            val post = snapshot.posts.firstOrNull { it.postId == entry.arguments?.getString("postId") }
                            PostDetailScreen(post, onBack = { navController.popBackStack() })
                        }
                        composable(Routes.ChatDetail, arguments = listOf(navArgument("chatId") { type = NavType.StringType })) { entry ->
                            val chatId = entry.arguments?.getString("chatId") ?: ""
                            ChatDetailScreen(chat = snapshot.chats.firstOrNull { it.chatId == chatId }, messages = snapshot.messages[chatId].orEmpty(), onBack = { navController.popBackStack() }, onSend = { viewModel.sendMessage(chatId, it) })
                        }
                        composable(Routes.ComplaintDetail, arguments = listOf(navArgument("complaintId") { type = NavType.StringType })) { entry ->
                            val complaint = snapshot.complaints.firstOrNull { it.complaintId == entry.arguments?.getString("complaintId") }
                            ComplaintDetailScreen(complaint, onBack = { navController.popBackStack() })
                        }
                        composable(Routes.QrPass, arguments = listOf(navArgument("eventId") { type = NavType.StringType })) { entry ->
                            val event = snapshot.events.firstOrNull { it.eventId == entry.arguments?.getString("eventId") }
                            QrPassScreen(event, snapshot.currentUser.name, onBack = { navController.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MainShell(navController: NavHostController, viewModel: CampusViewModel, snapshot: com.example.campusconnect.domain.model.CampusSnapshot) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var showCreate by remember { mutableStateOf(false) }
    val labels = listOf("Home", "Explore", "Create", "Chat", "Profile")
    val icons = listOf(Icons.Rounded.Home, Icons.Rounded.Explore, Icons.Rounded.AddCircle, Icons.Rounded.Chat, Icons.Rounded.Person)

    Scaffold(
        bottomBar = {
            NavigationBar {
                labels.forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { if (index == 2) showCreate = true else selectedTab = index },
                        icon = { Icon(icons[index], contentDescription = label) },
                        label = { Text(label) }
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showCreate = true }, containerColor = MaterialTheme.colorScheme.primary) {
                Icon(Icons.Rounded.AddCircle, contentDescription = "Create", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (selectedTab) {
                0 -> HomeScreen(snapshot, onRoute = { navController.navigate(it) })
                1 -> ExploreScreen(snapshot, onRoute = { navController.navigate(it) })
                3 -> ChatListScreen(snapshot.chats, onChat = { navController.navigate(Routes.chatDetail(it)) })
                4 -> ProfileScreen(snapshot, onRoute = { navController.navigate(it) })
            }
        }
    }
    if (showCreate) {
        CreateActionBottomSheet(onDismiss = { showCreate = false }, onRoute = { navController.navigate(it) })
    }
}

private fun NavHostController.navigateAndClear(route: String) {
    navigate(route) {
        popUpTo(graph.startDestinationId) { inclusive = true }
        launchSingleTop = true
    }
}
