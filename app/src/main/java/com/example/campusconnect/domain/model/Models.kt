package com.example.campusconnect.domain.model

enum class UserRole { Student, Faculty, ClubAdmin, Moderator, MainAdmin }
enum class ApprovalStatus { Draft, Pending, Approved, Rejected }
enum class ComplaintStatus { Submitted, UnderReview, InProgress, Resolved, Reopened, Rejected }
enum class ListingStatus { Available, Reserved, Sold }
enum class LostFoundType { Lost, Found }

data class CampusUser(
    val uid: String,
    val name: String,
    val email: String,
    val phone: String,
    val department: String,
    val semester: Int,
    val rollNumber: String,
    val role: UserRole,
    val profileImageUrl: String = "",
    val coverImageUrl: String = "",
    val bio: String,
    val skills: List<String>,
    val interests: List<String>,
    val verified: Boolean,
    val blocked: Boolean,
    val reputationPoints: Int,
    val badges: List<String>,
    val online: Boolean
)

data class Post(
    val postId: String,
    val authorId: String,
    val authorName: String,
    val authorRole: UserRole,
    val content: String,
    val category: String,
    val visibility: String,
    val department: String,
    val semester: Int?,
    val hashtags: List<String>,
    val likeCount: Int,
    val commentCount: Int,
    val shareCount: Int,
    val pinned: Boolean,
    val anonymous: Boolean,
    val minutesAgo: Int
)

data class Event(
    val eventId: String,
    val title: String,
    val description: String,
    val category: String,
    val startLabel: String,
    val endLabel: String,
    val venue: String,
    val organizerName: String,
    val organizerRole: UserRole,
    val capacity: Int,
    val registrationCount: Int,
    val approvalStatus: ApprovalStatus,
    val onlineLink: String = "",
    val speakerDetails: String = "",
    val saved: Boolean = false
)

data class Note(
    val noteId: String,
    val title: String,
    val subject: String,
    val department: String,
    val semester: Int,
    val unit: String,
    val description: String,
    val tags: List<String>,
    val uploaderName: String,
    val verifiedByFaculty: Boolean,
    val approvalStatus: ApprovalStatus,
    val rating: Double,
    val downloadCount: Int,
    val viewCount: Int,
    val saved: Boolean = false
)

data class LostFoundItem(
    val itemId: String,
    val type: LostFoundType,
    val title: String,
    val description: String,
    val category: String,
    val locationName: String,
    val posterName: String,
    val status: String,
    val reward: String,
    val minutesAgo: Int,
    val resolved: Boolean = false
)

data class MarketplaceListing(
    val listingId: String,
    val title: String,
    val description: String,
    val category: String,
    val price: Int,
    val negotiable: Boolean,
    val condition: String,
    val department: String,
    val semester: Int?,
    val sellerName: String,
    val sellerRating: Double,
    val trustedSeller: Boolean,
    val status: ListingStatus,
    val viewCount: Int
)

data class ComplaintTimelineItem(
    val title: String,
    val description: String,
    val time: String,
    val completed: Boolean
)

data class Complaint(
    val complaintId: String,
    val userId: String,
    val userName: String,
    val title: String,
    val description: String,
    val category: String,
    val anonymous: Boolean,
    val visibility: String,
    val priority: String,
    val status: ComplaintStatus,
    val assignedTo: String,
    val ticketNumber: String,
    val upvoteCount: Int,
    val timeline: List<ComplaintTimelineItem>
)

data class ChatPreview(
    val chatId: String,
    val title: String,
    val subtitle: String,
    val lastMessage: String,
    val unreadCount: Int,
    val online: Boolean,
    val relatedType: String
)

data class ChatMessage(
    val messageId: String,
    val senderName: String,
    val text: String,
    val time: String,
    val mine: Boolean,
    val seen: Boolean
)

data class Announcement(
    val announcementId: String,
    val title: String,
    val description: String,
    val priority: String,
    val targetDepartment: String,
    val targetSemester: Int?,
    val creatorName: String,
    val pinned: Boolean,
    val read: Boolean,
    val minutesAgo: Int
)

data class Club(
    val clubId: String,
    val name: String,
    val description: String,
    val category: String,
    val adminName: String,
    val memberCount: Int,
    val pendingRequests: Int,
    val activityScore: Int,
    val joined: Boolean
)

data class Badge(
    val badgeId: String,
    val name: String,
    val description: String,
    val icon: String,
    val pointsRequired: Int,
    val unlocked: Boolean
)

data class NotificationItem(
    val notificationId: String,
    val title: String,
    val body: String,
    val type: String,
    val read: Boolean,
    val minutesAgo: Int
)

data class AdminStat(
    val title: String,
    val value: String,
    val subtitle: String,
    val trend: String
)

data class QuickAction(
    val title: String,
    val subtitle: String,
    val route: String,
    val emoji: String
)

data class StudyTask(
    val id: String,
    val title: String,
    val subject: String,
    val progress: Float,
    val due: String
)

data class PlacementDrive(
    val id: String,
    val company: String,
    val role: String,
    val eligibility: String,
    val date: String,
    val registered: Int
)

data class CampusSnapshot(
    val currentUser: CampusUser,
    val posts: List<Post>,
    val events: List<Event>,
    val notes: List<Note>,
    val lostFoundItems: List<LostFoundItem>,
    val marketplace: List<MarketplaceListing>,
    val complaints: List<Complaint>,
    val chats: List<ChatPreview>,
    val messages: Map<String, List<ChatMessage>>,
    val announcements: List<Announcement>,
    val clubs: List<Club>,
    val badges: List<Badge>,
    val notifications: List<NotificationItem>,
    val adminStats: List<AdminStat>,
    val studyTasks: List<StudyTask>,
    val placementDrives: List<PlacementDrive>
)
