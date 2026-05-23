package com.example.campusconnect.core.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.Report
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.campusconnect.domain.model.*

@Composable
fun CampusGradientHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    trailing: @Composable (() -> Unit)? = null,
    content: @Composable (() -> Unit)? = null
) {
    val gradient = Brush.linearGradient(
        listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.secondary,
            MaterialTheme.colorScheme.tertiary
        )
    )
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(bottomStart = 36.dp, bottomEnd = 36.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp)
    ) {
        Box(
            modifier = Modifier
                .background(gradient)
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 22.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(title, style = MaterialTheme.typography.headlineMedium, color = Color.White)
                        Spacer(Modifier.height(6.dp))
                        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.88f))
                    }
                    trailing?.invoke()
                }
                if (content != null) {
                    Spacer(Modifier.height(18.dp))
                    content()
                }
            }
        }
    }
}

@Composable
fun SearchField(value: String, onValueChange: (String) -> Unit, hint: String = "Search campus") {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
        placeholder = { Text(hint) },
        singleLine = true,
        shape = RoundedCornerShape(22.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun SectionHeader(title: String, subtitle: String? = null, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            if (subtitle != null) Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (action != null) TextButton(onClick = { onAction?.invoke() }) { Text(action) }
    }
}

@Composable
fun ProfileAvatar(name: String, online: Boolean = false, modifier: Modifier = Modifier) {
    Box(modifier = modifier.size(48.dp)) {
        Box(
            modifier = Modifier.fillMaxSize().clip(CircleShape).background(
                Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.secondary))
            ),
            contentAlignment = Alignment.Center
        ) {
            Text(name.initials(), color = Color.White, fontWeight = FontWeight.Bold)
        }
        if (online) {
            Box(
                modifier = Modifier.align(Alignment.BottomEnd).size(13.dp).clip(CircleShape)
                    .background(Color(0xFF1BC47D)).border(2.dp, MaterialTheme.colorScheme.surface, CircleShape)
            )
        }
    }
}

@Composable
fun VerifiedBadge(role: UserRole, verified: Boolean = true) {
    val label = when (role) {
        UserRole.Student -> "Student"
        UserRole.Faculty -> "Faculty"
        UserRole.ClubAdmin -> "Club Admin"
        UserRole.Moderator -> "Moderator"
        UserRole.MainAdmin -> "Main Admin"
    }
    AssistChip(
        onClick = {},
        label = { Text(label) },
        leadingIcon = {
            if (verified) Icon(Icons.Rounded.Verified, contentDescription = null, modifier = Modifier.size(16.dp))
        },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            labelColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    )
}

@Composable
fun StatusChip(text: String, modifier: Modifier = Modifier, highlighted: Boolean = false) {
    val background = if (highlighted) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant
    val foreground = if (highlighted) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
    Box(
        modifier = modifier.clip(RoundedCornerShape(50)).background(background).padding(horizontal = 10.dp, vertical = 6.dp)
    ) { Text(text, style = MaterialTheme.typography.labelMedium, color = foreground) }
}

@Composable
fun QuickActionCard(action: QuickAction, onClick: () -> Unit) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(118.dp),
        shape = RoundedCornerShape(26.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
    ) {
        Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(action.emoji, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.width(10.dp))
                Icon(Icons.Rounded.ArrowForward, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
            Column {
                Text(action.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(action.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
fun MetricPill(value: String, label: String, modifier: Modifier = Modifier) {
    ElevatedCard(modifier = modifier, shape = RoundedCornerShape(22.dp)) {
        Column(Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun PostCard(post: Post, onClick: () -> Unit = {}) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp),
        shape = RoundedCornerShape(28.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                ProfileAvatar(post.authorName, modifier = Modifier.size(42.dp))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(post.authorName, style = MaterialTheme.typography.titleMedium)
                        if (post.pinned) {
                            Spacer(Modifier.width(6.dp)); StatusChip("Pinned", highlighted = true)
                        }
                    }
                    Text("${post.department} • ${post.minutesAgo}m ago", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                StatusChip(post.category)
            }
            Spacer(Modifier.height(14.dp))
            Text(post.content, style = MaterialTheme.typography.bodyLarge)
            if (post.hashtags.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(post.hashtags) { StatusChip(it, highlighted = true) }
                }
            }
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp), verticalAlignment = Alignment.CenterVertically) {
                IconText(Icons.Rounded.Favorite, post.likeCount.toString())
                IconText(Icons.Rounded.Chat, post.commentCount.toString())
                IconText(Icons.Rounded.Send, post.shareCount.toString())
                Spacer(Modifier.weight(1f))
                Icon(Icons.Rounded.Bookmark, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
fun EventCard(event: Event, onRegister: () -> Unit, onClick: () -> Unit = {}) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column {
            Box(
                Modifier.fillMaxWidth().height(108.dp).background(
                    Brush.linearGradient(listOf(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.secondaryContainer))
                ).padding(18.dp)
            ) {
                Column(Modifier.align(Alignment.CenterStart)) {
                    StatusChip(event.category, highlighted = true)
                    Spacer(Modifier.height(10.dp))
                    Text(event.title, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
                Icon(Icons.Rounded.Event, contentDescription = null, modifier = Modifier.align(Alignment.CenterEnd).size(46.dp), tint = MaterialTheme.colorScheme.primary)
            }
            Column(Modifier.padding(18.dp)) {
                Text(event.description, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(10.dp))
                IconText(Icons.Rounded.LocationOn, event.venue)
                Spacer(Modifier.height(8.dp))
                Text("${event.startLabel} • ${event.registrationCount}/${event.capacity} registered", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(12.dp))
                LinearProgressIndicator(progress = { event.registrationCount.toFloat() / event.capacity.toFloat() }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(8.dp)))
                Spacer(Modifier.height(14.dp))
                Button(onClick = onRegister, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp)) {
                    Icon(Icons.Rounded.QrCode2, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(if (event.saved) "QR Pass Ready" else "Register & Generate QR")
                }
            }
        }
    }
}

@Composable
fun NoteCard(note: Note, onClick: () -> Unit = {}) {
    ElevatedCard(onClick = onClick, modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(26.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(58.dp).clip(RoundedCornerShape(18.dp)).background(MaterialTheme.colorScheme.errorContainer), contentAlignment = Alignment.Center) {
                Text("PDF", fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onErrorContainer)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(note.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    if (note.verifiedByFaculty) { Spacer(Modifier.width(6.dp)); Icon(Icons.Rounded.Verified, contentDescription = null, modifier = Modifier.size(17.dp), tint = MaterialTheme.colorScheme.primary) }
                }
                Text("${note.subject} • Sem ${note.semester}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("★ ${note.rating} • ${note.downloadCount} downloads • ${note.viewCount} views", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            IconButton(onClick = {}) { Icon(Icons.Rounded.Bookmark, contentDescription = null) }
        }
    }
}

@Composable
fun MarketplaceCard(listing: MarketplaceListing, onClick: () -> Unit = {}) {
    ElevatedCard(onClick = onClick, modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(26.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(72.dp).clip(RoundedCornerShape(22.dp)).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Storefront, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text("₹${listing.price}", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                Text(listing.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("${listing.condition} • ${listing.category} • ${listing.viewCount} views", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(listing.sellerName, style = MaterialTheme.typography.bodySmall)
                    if (listing.trustedSeller) { Spacer(Modifier.width(4.dp)); Icon(Icons.Rounded.Shield, contentDescription = null, modifier = Modifier.size(15.dp), tint = MaterialTheme.colorScheme.primary) }
                }
            }
            StatusChip(listing.status.name, highlighted = listing.status == ListingStatus.Available)
        }
    }
}

@Composable
fun LostFoundCard(item: LostFoundItem, onClick: () -> Unit = {}) {
    ElevatedCard(onClick = onClick, modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(26.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(60.dp).clip(RoundedCornerShape(20.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) {
                Text(if (item.type == LostFoundType.Lost) "🔎" else "📦", style = MaterialTheme.typography.headlineMedium)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(item.title, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.width(8.dp))
                    StatusChip(item.type.name, highlighted = item.type == LostFoundType.Found)
                }
                Text(item.description, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                IconText(Icons.Rounded.LocationOn, "${item.locationName} • ${item.minutesAgo}m ago")
            }
        }
    }
}

@Composable
fun ComplaintCard(complaint: Complaint, onClick: () -> Unit = {}) {
    ElevatedCard(onClick = onClick, modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(26.dp)) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Report, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(complaint.title, style = MaterialTheme.typography.titleMedium)
                    Text("${complaint.ticketNumber} • ${complaint.category}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                StatusChip(complaint.status.name, highlighted = complaint.status == ComplaintStatus.Resolved)
            }
            Spacer(Modifier.height(10.dp))
            Text(complaint.description, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(10.dp))
            Text("Assigned to ${complaint.assignedTo} • Priority ${complaint.priority}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun ChatRow(chat: ChatPreview, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 18.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        ProfileAvatar(chat.title, chat.online)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(chat.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                if (chat.unreadCount > 0) Badge { Text(chat.unreadCount.toString()) }
            }
            Text(chat.lastMessage, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
fun MessageBubble(message: ChatMessage) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (message.mine) Arrangement.End else Arrangement.Start) {
        Column(
            Modifier.padding(horizontal = 14.dp, vertical = 4.dp).clip(
                RoundedCornerShape(
                    topStart = 22.dp,
                    topEnd = 22.dp,
                    bottomStart = if (message.mine) 22.dp else 6.dp,
                    bottomEnd = if (message.mine) 6.dp else 22.dp
                )
            ).background(if (message.mine) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 14.dp, vertical = 10.dp)
                .fillMaxWidth(0.78f)
        ) {
            if (!message.mine) Text(message.senderName, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            Text(message.text, color = if (message.mine) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant)
            Text(message.time + if (message.mine && message.seen) " • seen" else "", style = MaterialTheme.typography.labelSmall, color = if (message.mine) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.72f) else MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun AnnouncementCard(item: Announcement) {
    ElevatedCard(modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(26.dp)) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BadgedBox(badge = { if (!item.read) Badge() }) { Icon(Icons.Rounded.Notifications, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                Spacer(Modifier.width(10.dp))
                Text(item.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                StatusChip(item.priority, highlighted = item.pinned)
            }
            Spacer(Modifier.height(8.dp))
            Text(item.description, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
            Text("${item.creatorName} • ${item.minutesAgo}m ago", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun ClubCard(club: Club, onJoin: () -> Unit, onClick: () -> Unit = {}) {
    ElevatedCard(onClick = onClick, modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(28.dp)) {
        Column(Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(58.dp).clip(RoundedCornerShape(20.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) {
                    Icon(Icons.Rounded.Groups, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(club.name, style = MaterialTheme.typography.titleMedium)
                    Text("${club.category} • ${club.memberCount} members • score ${club.activityScore}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                FilledTonalButton(onClick = onJoin, shape = RoundedCornerShape(16.dp)) { Text(if (club.joined) "Joined" else "Join") }
            }
            Spacer(Modifier.height(10.dp))
            Text(club.description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun BadgeCard(badge: Badge) {
    ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
        Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(badge.icon, style = MaterialTheme.typography.displaySmall)
            Spacer(Modifier.height(8.dp))
            Text(badge.name, style = MaterialTheme.typography.titleMedium)
            Text(badge.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(8.dp))
            StatusChip(if (badge.unlocked) "Unlocked" else "${badge.pointsRequired} pts", highlighted = badge.unlocked)
        }
    }
}

@Composable
fun AdminStatCard(stat: AdminStat) {
    ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text(stat.value, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
            Text(stat.title, style = MaterialTheme.typography.titleMedium)
            Text("${stat.subtitle} • ${stat.trend}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun Timeline(items: List<ComplaintTimelineItem>) {
    Column(Modifier.padding(horizontal = 18.dp)) {
        items.forEachIndexed { index, item ->
            Row(verticalAlignment = Alignment.Top) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(if (item.completed) Icons.Rounded.CheckCircle else Icons.Rounded.Report, contentDescription = null, tint = if (item.completed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline)
                    if (index < items.lastIndex) Box(Modifier.width(2.dp).height(42.dp).background(MaterialTheme.colorScheme.outlineVariant))
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.padding(bottom = 18.dp)) {
                    Text(item.title, style = MaterialTheme.typography.titleMedium)
                    Text(item.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(item.time, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}

@Composable
fun QrCodeCard(seed: String, label: String) {
    val matrix = remember(seed) { List(15 * 15) { index -> ((index * 31 + seed.hashCode()) % 5 == 0) || index % 16 == 0 } }
    ElevatedCard(modifier = Modifier.fillMaxWidth().padding(18.dp), shape = RoundedCornerShape(30.dp)) {
        Column(Modifier.padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Rounded.QrCode2, contentDescription = null, modifier = Modifier.size(42.dp), tint = MaterialTheme.colorScheme.primary)
            Text(label, style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(16.dp))
            Canvas(modifier = Modifier.size(220.dp).clip(RoundedCornerShape(18.dp)).background(Color.White).padding(12.dp)) {
                val cell = size.width / 15f
                matrix.forEachIndexed { index, on ->
                    if (on) {
                        val x = (index % 15) * cell
                        val y = (index / 15) * cell
                        drawRect(Color.Black, topLeft = Offset(x, y), size = androidx.compose.ui.geometry.Size(cell * 0.82f, cell * 0.82f))
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("Scan at entry gate. Demo QR generated locally.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun EmptyState(title: String, body: String, emoji: String = "✨") {
    Column(Modifier.fillMaxWidth().padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(emoji, style = MaterialTheme.typography.displaySmall)
        Spacer(Modifier.height(10.dp))
        Text(title, style = MaterialTheme.typography.titleLarge)
        Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun IconText(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.width(5.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateActionBottomSheet(onDismiss: () -> Unit, onRoute: (String) -> Unit) {
    val actions = listOf(
        QuickAction("Create Post", "Share campus update", "create_post", "📝"),
        QuickAction("Upload Notes", "PDF metadata flow", "upload_notes", "📚"),
        QuickAction("Lost / Found", "Map and claim-ready", "add_lost_found", "🔎"),
        QuickAction("Sell Item", "Marketplace listing", "add_listing", "🛒"),
        QuickAction("Complaint", "Ticket timeline", "create_complaint", "🧾"),
        QuickAction("Ask AI", "Campus assistant", "ai", "✨"),
        QuickAction("Emergency", "Safety SOS", "safety", "🚨"),
        QuickAction("Admin Tools", "Role based dashboard", "admin", "🛡️")
    )
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Text("Create something useful", modifier = Modifier.padding(horizontal = 22.dp), style = MaterialTheme.typography.titleLarge)
        Text("Premium action launcher with role-aware shortcuts", modifier = Modifier.padding(horizontal = 22.dp, vertical = 4.dp), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(12.dp))
        actions.chunked(2).forEach { row ->
            Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { action ->
                    ElevatedCard(
                        onClick = { onRoute(action.route); onDismiss() },
                        modifier = Modifier.weight(1f).height(92.dp),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Column(Modifier.fillMaxSize().padding(14.dp), verticalArrangement = Arrangement.SpaceBetween) {
                            Text(action.emoji, style = MaterialTheme.typography.titleLarge)
                            Column {
                                Text(action.title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                                Text(action.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                            }
                        }
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun PremiumButton(text: String, icon: ImageVector = Icons.Rounded.ArrowForward, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(54.dp),
        shape = RoundedCornerShape(18.dp),
        contentPadding = PaddingValues(horizontal = 18.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Text(text, modifier = Modifier.weight(1f))
        Icon(icon, contentDescription = null)
    }
}

private fun String.initials(): String {
    return trim().split(" ").filter { it.isNotBlank() }.take(2).joinToString("") { it.first().uppercaseChar().toString() }.ifBlank { "CC" }
}
