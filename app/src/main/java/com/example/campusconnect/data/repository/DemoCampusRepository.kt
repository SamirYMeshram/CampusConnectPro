package com.example.campusconnect.data.repository

import com.example.campusconnect.domain.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

class DemoCampusRepository : CampusRepository {
    private val currentUser = CampusUser(
        uid = "u1",
        name = "Aarav Sharma",
        email = "aarav@campus.edu",
        phone = "+91 98765 43210",
        department = "Computer Science",
        semester = 6,
        rollNumber = "CSE-23-084",
        role = UserRole.Student,
        bio = "Android developer, hackathon builder, notes contributor and campus volunteer.",
        skills = listOf("Kotlin", "Firebase", "Compose", "UI/UX", "DSA"),
        interests = listOf("AI", "Robotics", "Startups", "Basketball"),
        verified = true,
        blocked = false,
        reputationPoints = 3420,
        badges = listOf("Notes Expert", "Campus Helper", "Event Star"),
        online = true
    )

    private val state = MutableStateFlow(seed())
    override val snapshot: Flow<CampusSnapshot> = state

    override suspend fun createPost(content: String, category: String, anonymous: Boolean) {
        delay(250)
        val post = Post(
            postId = "p${Random.nextInt(1000, 9999)}",
            authorId = currentUser.uid,
            authorName = if (anonymous) "Anonymous Student" else currentUser.name,
            authorRole = currentUser.role,
            content = content.ifBlank { "Shared a new campus update from Campus Connect Pro." },
            category = category,
            visibility = "Campus",
            department = currentUser.department,
            semester = currentUser.semester,
            hashtags = content.split(" ").filter { it.startsWith("#") }.ifEmpty { listOf("#CampusConnect") },
            likeCount = 0,
            commentCount = 0,
            shareCount = 0,
            pinned = false,
            anonymous = anonymous,
            minutesAgo = 0
        )
        state.update { it.copy(posts = listOf(post) + it.posts) }
    }

    override suspend fun createComplaint(title: String, category: String, priority: String, anonymous: Boolean) {
        delay(250)
        val complaint = Complaint(
            complaintId = "c${Random.nextInt(1000, 9999)}",
            userId = currentUser.uid,
            userName = if (anonymous) "Anonymous" else currentUser.name,
            title = title.ifBlank { "New campus complaint" },
            description = "Submitted from the mobile app with location/evidence support ready for Firebase Storage.",
            category = category,
            anonymous = anonymous,
            visibility = "Private",
            priority = priority,
            status = ComplaintStatus.Submitted,
            assignedTo = "Admin Desk",
            ticketNumber = "CC-${Random.nextInt(10000, 99999)}",
            upvoteCount = 0,
            timeline = listOf(
                ComplaintTimelineItem("Submitted", "Ticket created and routed to admin queue", "Now", true),
                ComplaintTimelineItem("Review", "Assigned officer will verify evidence", "Pending", false),
                ComplaintTimelineItem("Resolve", "Resolution and feedback request", "Pending", false)
            )
        )
        state.update { it.copy(complaints = listOf(complaint) + it.complaints) }
    }

    override suspend fun createListing(title: String, price: Int, category: String) {
        delay(250)
        val listing = MarketplaceListing(
            listingId = "m${Random.nextInt(1000, 9999)}",
            title = title.ifBlank { "Campus item" },
            description = "Clean listing created with safe in-campus meetup recommendations.",
            category = category,
            price = price.coerceAtLeast(0),
            negotiable = true,
            condition = "Good",
            department = currentUser.department,
            semester = currentUser.semester,
            sellerName = currentUser.name,
            sellerRating = 4.8,
            trustedSeller = true,
            status = ListingStatus.Available,
            viewCount = 0
        )
        state.update { it.copy(marketplace = listOf(listing) + it.marketplace) }
    }

    override suspend fun createLostFound(title: String, type: String, location: String) {
        delay(250)
        val item = LostFoundItem(
            itemId = "lf${Random.nextInt(1000, 9999)}",
            type = if (type.equals("Found", ignoreCase = true)) LostFoundType.Found else LostFoundType.Lost,
            title = title.ifBlank { "Campus item" },
            description = "Image upload, map picker and secret claim question are Firebase-ready.",
            category = "Other",
            locationName = location.ifBlank { "Main Block" },
            posterName = currentUser.name,
            status = "Active",
            reward = "Optional",
            minutesAgo = 1
        )
        state.update { it.copy(lostFoundItems = listOf(item) + it.lostFoundItems) }
    }

    override suspend fun uploadNote(title: String, subject: String) {
        delay(250)
        val note = Note(
            noteId = "n${Random.nextInt(1000, 9999)}",
            title = title.ifBlank { "New study notes" },
            subject = subject.ifBlank { "Computer Science" },
            department = currentUser.department,
            semester = currentUser.semester,
            unit = "Unit 1",
            description = "PDF upload flow with metadata validation and faculty approval status.",
            tags = listOf("PDF", "Exam", "Verified Soon"),
            uploaderName = currentUser.name,
            verifiedByFaculty = false,
            approvalStatus = ApprovalStatus.Pending,
            rating = 0.0,
            downloadCount = 0,
            viewCount = 0
        )
        state.update { it.copy(notes = listOf(note) + it.notes) }
    }

    override suspend fun registerEvent(eventId: String) {
        delay(200)
        state.update { snapshot ->
            snapshot.copy(events = snapshot.events.map {
                if (it.eventId == eventId && it.registrationCount < it.capacity) {
                    it.copy(registrationCount = it.registrationCount + 1, saved = true)
                } else it
            })
        }
    }

    override suspend fun toggleClubJoin(clubId: String) {
        delay(150)
        state.update { snapshot ->
            snapshot.copy(clubs = snapshot.clubs.map {
                if (it.clubId == clubId) it.copy(joined = !it.joined, memberCount = it.memberCount + if (it.joined) -1 else 1) else it
            })
        }
    }

    override suspend fun sendMessage(chatId: String, text: String) {
        if (text.isBlank()) return
        delay(100)
        val message = ChatMessage("msg${Random.nextInt()}", currentUser.name, text, "Now", true, false)
        state.update { snapshot ->
            val updatedMessages = snapshot.messages.toMutableMap()
            updatedMessages[chatId] = (updatedMessages[chatId] ?: emptyList()) + message
            snapshot.copy(
                messages = updatedMessages,
                chats = snapshot.chats.map { if (it.chatId == chatId) it.copy(lastMessage = text, unreadCount = 0) else it }
            )
        }
    }

    override suspend fun askAssistant(question: String): String {
        delay(450)
        val clean = question.ifBlank { "What can Campus Connect do?" }
        return """Here is a smart campus answer for: $clean

• I checked events, notes, complaints and marketplace demo data.
• Recommended action: open Explore, filter your department, then save the useful item.
• In Firebase mode, this can be connected to a secure backend/AI function instead of storing keys in the app.""".trimIndent()
    }

    override suspend fun markNotificationRead(id: String) {
        state.update { snapshot ->
            snapshot.copy(notifications = snapshot.notifications.map { if (it.notificationId == id) it.copy(read = true) else it })
        }
    }

    private fun seed(): CampusSnapshot {
        val users = listOf(
            currentUser,
            currentUser.copy(uid = "u2", name = "Dr. Meera Iyer", role = UserRole.Faculty, verified = true, department = "Computer Science", reputationPoints = 5200, online = false),
            currentUser.copy(uid = "u3", name = "Kabir Khan", role = UserRole.ClubAdmin, department = "Electronics", reputationPoints = 4100),
            currentUser.copy(uid = "u4", name = "Nisha Verma", role = UserRole.Moderator, department = "IT", reputationPoints = 6200),
            currentUser.copy(uid = "u5", name = "Campus Admin", role = UserRole.MainAdmin, department = "Administration", reputationPoints = 9000)
        )
        val posts = listOf(
            Post("p1", "u5", "Campus Admin", UserRole.MainAdmin, "Placement orientation moved to Seminar Hall A. Carry ID cards. #Placement #Notice", "Announcement", "Campus", "All", null, listOf("#Placement", "#Notice"), 184, 42, 18, true, false, 8),
            Post("p2", "u2", "Dr. Meera Iyer", UserRole.Faculty, "Uploaded verified DBMS Unit 4 notes with previous year questions and a quick revision map.", "Academic", "Department", "Computer Science", 6, listOf("#DBMS", "#Exam"), 93, 21, 7, false, false, 27),
            Post("p3", "u3", "Coding Club", UserRole.ClubAdmin, "48-hour campus hackathon registrations are live. Teams of 2-4, QR check-in, certificates and sponsor prizes.", "Club", "Campus", "All", null, listOf("#Hackathon"), 231, 65, 36, false, false, 55),
            Post("p4", "u1", "Anonymous Student", UserRole.Student, "Lost my scientific calculator near Library second floor. Please DM if found.", "Lost & Found", "Campus", "Computer Science", 6, listOf("#Lost"), 18, 5, 2, false, true, 68)
        )
        val events = listOf(
            Event("e1", "Campus AI HackFest", "Build AI tools for attendance, notes, placement and safety. Includes mentor hours, QR attendance and certificates.", "Hackathon", "24 May, 9:00 AM", "25 May, 6:00 PM", "Innovation Lab", "Coding Club", UserRole.ClubAdmin, 160, 126, ApprovalStatus.Approved, speakerDetails = "Mentors from alumni network"),
            Event("e2", "DBMS Exam Booster", "Faculty-led revision, ER diagrams, normalization drills and expected question patterns.", "Workshop", "27 May, 2:00 PM", "27 May, 4:00 PM", "Seminar Hall A", "Dr. Meera Iyer", UserRole.Faculty, 120, 86, ApprovalStatus.Approved),
            Event("e3", "Startup Pitch Night", "Pitch campus startup ideas, get feedback and join the entrepreneurship cell leaderboard.", "Competition", "31 May, 5:30 PM", "31 May, 8:00 PM", "Auditorium", "E-Cell", UserRole.ClubAdmin, 240, 140, ApprovalStatus.Approved)
        )
        val notes = listOf(
            Note("n1", "DBMS Unit 4 Complete Notes", "Database Management Systems", "Computer Science", 6, "Transactions", "ACID, schedules, serializability and recovery with diagrams.", listOf("Verified", "PYQ", "Exam"), "Dr. Meera Iyer", true, ApprovalStatus.Approved, 4.9, 824, 1902, true),
            Note("n2", "Android Compose Cheat Sheet", "Mobile App Development", "Computer Science", 6, "Jetpack Compose", "State, navigation, Material 3 and Firebase integration patterns.", listOf("Kotlin", "Compose"), "Aarav Sharma", false, ApprovalStatus.Approved, 4.7, 512, 1240),
            Note("n3", "Operating Systems Crash Revision", "Operating Systems", "IT", 5, "Scheduling", "Algorithms, memory management, deadlocks and viva questions.", listOf("Revision", "Important"), "Nisha Verma", true, ApprovalStatus.Approved, 4.8, 679, 1530)
        )
        val lostFound = listOf(
            LostFoundItem("lf1", LostFoundType.Lost, "Black Wallet", "Contains ID card and library card.", "Wallet", "Library second floor", "Aarav Sharma", "Active", "₹200", 16),
            LostFoundItem("lf2", LostFoundType.Found, "Samsung Earbuds", "Found near canteen payment counter.", "Earphones", "Main Canteen", "Nisha Verma", "Claim verification", "No reward", 42),
            LostFoundItem("lf3", LostFoundType.Lost, "Lab Record File", "EDC lab record with blue cover.", "Documents", "Electronics Lab", "Kabir Khan", "Active", "Coffee treat", 75)
        )
        val marketplace = listOf(
            MarketplaceListing("m1", "Engineering Mathematics Book Set", "Clean books for Sem 3/4 with solved examples.", "Books", 650, true, "Like New", "Computer Science", 4, "Riya Patel", 4.8, true, ListingStatus.Available, 204),
            MarketplaceListing("m2", "Arduino Starter Kit", "Uno, breadboard, sensors, jumper wires and project notes.", "Project Components", 1200, true, "Good", "Electronics", null, "Kabir Khan", 4.9, true, ListingStatus.Reserved, 311),
            MarketplaceListing("m3", "Scientific Calculator FX-991ES", "Original calculator, working perfectly.", "Stationery", 500, false, "Good", "Mechanical", null, "Aman Gupta", 4.4, false, ListingStatus.Available, 178)
        )
        val timeline = listOf(
            ComplaintTimelineItem("Submitted", "Ticket generated and evidence attached", "20 May", true),
            ComplaintTimelineItem("Under Review", "Routed to Infrastructure department", "21 May", true),
            ComplaintTimelineItem("In Progress", "Maintenance team assigned", "22 May", true),
            ComplaintTimelineItem("Resolved", "Final verification pending", "Pending", false)
        )
        val complaints = listOf(
            Complaint("c1", "u1", "Aarav Sharma", "Wi-Fi dead zone in Block C", "Speed drops below 1 Mbps near room C-204.", "Wi-Fi", false, "Public", "High", ComplaintStatus.InProgress, "IT Support", "CC-48291", 48, timeline),
            Complaint("c2", "u2", "Anonymous", "Canteen hygiene issue", "Food counter cleanliness issue reported with image proof.", "Canteen", true, "Private", "Medium", ComplaintStatus.UnderReview, "Canteen Manager", "CC-48113", 12, timeline.take(2)),
            Complaint("c3", "u3", "Kabir Khan", "Projector not working", "Seminar Hall B projector flickers during presentations.", "Classroom", false, "Private", "Low", ComplaintStatus.Resolved, "AV Desk", "CC-47991", 8, timeline.map { it.copy(completed = true) })
        )
        val chats = listOf(
            ChatPreview("chat1", "Coding Club Core", "Club group", "Hackathon mentors confirmed", 4, true, "Club"),
            ChatPreview("chat2", "Marketplace: Arduino Kit", "Kabir Khan", "Can you meet near Innovation Lab?", 1, true, "Marketplace"),
            ChatPreview("chat3", "Admin Support", "Complaint desk", "Your ticket CC-48291 is being reviewed", 0, false, "Complaint")
        )
        val messages = mapOf(
            "chat1" to listOf(
                ChatMessage("cm1", "Kabir", "Team registration is open until tonight.", "10:20", false, true),
                ChatMessage("cm2", "Aarav", "Can we add QR attendance for mentors too?", "10:24", true, true),
                ChatMessage("cm3", "Nisha", "Yes, admin scanner screen is ready.", "10:25", false, true)
            ),
            "chat2" to listOf(
                ChatMessage("cm4", "Kabir", "Kit includes sensors and jumper wires.", "09:10", false, true),
                ChatMessage("cm5", "Aarav", "Can you meet near Innovation Lab?", "09:12", true, false)
            ),
            "chat3" to listOf(
                ChatMessage("cm6", "Admin Support", "Your ticket CC-48291 is being reviewed.", "Yesterday", false, true)
            )
        )
        val announcements = listOf(
            Announcement("a1", "Tomorrow classes start at 10:00 AM", "Faculty development session in the morning. Labs continue as scheduled.", "Urgent", "All", null, "Academic Office", true, false, 6),
            Announcement("a2", "Library extended hours", "Library open until 11 PM during exam week with extra seating.", "Important", "All", null, "Library Admin", false, false, 55),
            Announcement("a3", "CSE mini project review", "Batch CSE-6 review slots are live. Bring GitHub repo and APK.", "Department", "Computer Science", 6, "Dr. Meera Iyer", false, true, 144)
        )
        val clubs = listOf(
            Club("club1", "Coding Club", "Hackathons, coding sprints, open-source nights and project mentorship.", "Technical", "Kabir Khan", 824, 23, 96, true),
            Club("club2", "Robotics Club", "Arduino, drones, sensors, automation and inter-college competitions.", "Technical", "Riya Patel", 412, 18, 89, false),
            Club("club3", "Photography Club", "Campus stories, event coverage, reels and photo walks.", "Creative", "Nisha Verma", 290, 9, 82, false)
        )
        val badges = listOf(
            Badge("b1", "Notes Expert", "Uploaded high-rated academic material", "📚", 1000, true),
            Badge("b2", "Campus Helper", "Resolved lost/found and support requests", "🤝", 1500, true),
            Badge("b3", "Event Star", "Joined and volunteered in events", "🎟️", 2000, true),
            Badge("b4", "Trusted Seller", "Safe marketplace deals", "🛡️", 2500, false),
            Badge("b5", "AI Power User", "Used assistant to improve productivity", "✨", 3000, false)
        )
        val notifications = listOf(
            NotificationItem("not1", "Event reminder", "Campus AI HackFest starts tomorrow at Innovation Lab", "Event", false, 9),
            NotificationItem("not2", "Complaint update", "CC-48291 moved to In Progress", "Complaint", false, 38),
            NotificationItem("not3", "New note approved", "Android Compose Cheat Sheet is now visible", "Notes", true, 110),
            NotificationItem("not4", "Marketplace inquiry", "Someone asked about your calculator", "Marketplace", false, 148),
            NotificationItem("not5", "Badge unlocked", "You unlocked Campus Helper", "Gamification", true, 260)
        )
        val adminStats = listOf(
            AdminStat("Active users", "8.4K", "last 30 days", "+14%"),
            AdminStat("Open complaints", "42", "needs action", "-8%"),
            AdminStat("Pending reports", "17", "moderation queue", "+3"),
            AdminStat("Event check-ins", "1.2K", "this month", "+31%"),
            AdminStat("Notes downloads", "24K", "semester", "+22%"),
            AdminStat("Marketplace value", "₹3.8L", "safe deals", "+19%")
        )
        val tasks = listOf(
            StudyTask("s1", "Normalize DBMS practice set", "DBMS", 0.72f, "Tonight"),
            StudyTask("s2", "Compose Navigation revision", "MAD", 0.48f, "Tomorrow"),
            StudyTask("s3", "OS scheduling numericals", "Operating Systems", 0.35f, "26 May")
        )
        val drives = listOf(
            PlacementDrive("pd1", "Infosys", "Specialist Programmer", "CGPA 7.0+, no active backlog", "29 May", 412),
            PlacementDrive("pd2", "TCS Digital", "Software Engineer", "CGPA 6.5+, coding test", "03 Jun", 588),
            PlacementDrive("pd3", "Zoho", "Product Developer", "Open for CSE/IT/ECE", "08 Jun", 246)
        )
        return CampusSnapshot(currentUser, posts, events, notes, lostFound, marketplace, complaints, chats, messages, announcements, clubs, badges, notifications, adminStats, tasks, drives)
    }
}
