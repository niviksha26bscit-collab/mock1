package com.carevia.app.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Elderly
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carevia.app.data.bookmarks.BookmarkManager
import com.carevia.app.data.model.CareSummary
import com.carevia.app.data.model.FeaturedRight
import com.carevia.app.data.model.LegalCategory
import com.carevia.app.ui.components.CareviaCard
import com.carevia.app.ui.theme.CareviaPrimary
import com.carevia.app.ui.theme.CareviaPrimaryContainer
import com.carevia.app.ui.theme.CareviaSecondary
import com.carevia.app.ui.theme.CareviaSecondaryContainer
import com.carevia.app.ui.theme.CareviaTheme

@Composable
fun HomeScreen(
    summary: CareSummary,
    legalCategories: List<LegalCategory> = emptyList(),
    featuredRights: List<FeaturedRight> = emptyList(),
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    onViewAppointments: () -> Unit,
    onViewReminders: () -> Unit = {},
    onViewProfile: () -> Unit = {},
    onViewSeniorRights: () -> Unit = {},
    onViewLegalCategories: () -> Unit = {},
    onViewIndianLaws: () -> Unit = {},
    onOpenLegalDetail: (String) -> Unit = {},
    onViewBookmarks: () -> Unit = {},
    onViewQuiz: () -> Unit = {},
    onViewGovernmentSchemes: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedCategoryId by rememberSaveable { mutableStateOf<String?>(null) }
    var activeRight by remember { mutableStateOf<FeaturedRight?>(null) }

    val normalizedQuery = searchQuery.trim().lowercase()

    val filteredCategories = legalCategories.filter { category ->
        normalizedQuery.isEmpty() ||
            category.title.lowercase().contains(normalizedQuery) ||
            category.subtitle.lowercase().contains(normalizedQuery)
    }

    val filteredRights = featuredRights.filter { right ->
        val matchesCategory = selectedCategoryId == null || right.categoryId == selectedCategoryId
        val matchesQuery = normalizedQuery.isEmpty() ||
            right.title.lowercase().contains(normalizedQuery) ||
            right.summary.lowercase().contains(normalizedQuery) ||
            right.categoryTitle.lowercase().contains(normalizedQuery)
        matchesCategory && matchesQuery
    }

    val selectedCategoryTitle = legalCategories.firstOrNull { it.id == selectedCategoryId }?.title

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        // Welcome Message
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = "Welcome back,",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = summary.patientName.ifBlank { "Friend" },
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = "Explore your care overview, legal categories, and featured rights.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Surface(
                color = CareviaPrimaryContainer,
                shape = CircleShape,
                modifier = Modifier
                    .padding(top = 4.dp)
                    .clickable(onClick = onViewBookmarks),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = if (bookmarkedIds.isNotEmpty()) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Open saved bookmarks",
                        tint = CareviaPrimary,
                        modifier = Modifier.size(18.dp),
                    )
                    if (bookmarkedIds.isNotEmpty()) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = bookmarkedIds.size.toString(),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = CareviaPrimary,
                        )
                    }
                }
            }
        }

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search legal categories or rights...") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(
                            imageVector = Icons.Outlined.Close,
                            contentDescription = "Clear search",
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
        )

        // Quick Access Cards
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SectionHeader(title = "Quick Access")

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                QuickAccessCard(
                    title = "Visits",
                    subtitle = "${summary.upcomingCount} upcoming",
                    icon = Icons.Outlined.CalendarMonth,
                    containerColor = CareviaPrimaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    onClick = onViewAppointments,
                    modifier = Modifier.weight(1f),
                )
                QuickAccessCard(
                    title = "Reminders",
                    subtitle = "${summary.activeReminders} active",
                    icon = Icons.Outlined.Notifications,
                    containerColor = CareviaSecondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    onClick = onViewReminders,
                    modifier = Modifier.weight(1f),
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                QuickAccessCard(
                    title = "My Profile",
                    subtitle = "Settings & account",
                    icon = Icons.Outlined.Person,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    hasBorder = true,
                    onClick = onViewProfile,
                    modifier = Modifier.weight(1f),
                )
                QuickAccessCard(
                    title = "Senior Rights",
                    subtitle = "Plain-language guide",
                    icon = Icons.Outlined.Elderly,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    hasBorder = true,
                    onClick = onViewSeniorRights,
                    modifier = Modifier.weight(1f),
                )
            }
        }

        // Legal Categories
        if (legalCategories.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    SectionHeader(title = "Legal Categories")
                    if (selectedCategoryId != null) {
                        TextButton(onClick = { selectedCategoryId = null }) {
                            Text("Show All")
                        }
                    } else {
                        TextButton(onClick = onViewLegalCategories) {
                            Text("See All")
                        }
                    }
                }

                if (filteredCategories.isEmpty()) {
                    Text(
                        text = "No categories match \"$searchQuery\".",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 20.dp),
                    )
                } else {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(filteredCategories, key = { it.id }) { category ->
                            val categoryKey = BookmarkManager.keyForCategory(category.id)
                            LegalCategoryCard(
                                category = category,
                                isSelected = category.id == selectedCategoryId,
                                isBookmarked = categoryKey in bookmarkedIds,
                                onToggleBookmark = { onToggleBookmark(categoryKey) },
                                onClick = {
                                    selectedCategoryId = if (selectedCategoryId == category.id) {
                                        null
                                    } else {
                                        category.id
                                    }
                                },
                            )
                        }
                    }
                }
            }
        }

        // Featured Rights
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                SectionHeader(
                    title = if (selectedCategoryTitle != null) {
                        "Featured Rights · $selectedCategoryTitle"
                    } else {
                        "Featured Rights"
                    },
                )
            }

            if (filteredRights.isEmpty()) {
                CareviaCard {
                    Text(
                        text = "No matching rights found",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "Try a different keyword or clear the selected category filter.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                    if (selectedCategoryId != null || searchQuery.isNotEmpty()) {
                        TextButton(
                            onClick = {
                                selectedCategoryId = null
                                searchQuery = ""
                            },
                            modifier = Modifier.padding(top = 4.dp),
                        ) {
                            Text("Reset Filters")
                        }
                    }
                }
            } else {
                filteredRights.forEach { right ->
                    val rightKey = BookmarkManager.keyForFeaturedRight(right.id)
                    FeaturedRightCard(
                        right = right,
                        isBookmarked = rightKey in bookmarkedIds,
                        onToggleBookmark = { onToggleBookmark(rightKey) },
                        onClick = { activeRight = right },
                    )
                }
            }
        }

        // Indian Legal Awareness Banner Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clickable(onClick = onViewIndianLaws),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = CareviaPrimaryContainer),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Gavel,
                        contentDescription = null,
                        tint = CareviaPrimary,
                        modifier = Modifier.size(22.dp),
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Indian Legal Awareness",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                    Text(
                        text = "MWPSC Act, 2007 & official govt. references",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
                    )
                }
                Icon(
                    imageVector = Icons.Outlined.ChevronRight,
                    contentDescription = "Open Indian Legal Awareness",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
        }

        // Government Welfare Schemes Banner Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clickable(onClick = onViewGovernmentSchemes),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(CareviaPrimaryContainer),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AccountBalance,
                        contentDescription = null,
                        tint = CareviaPrimary,
                        modifier = Modifier.size(22.dp),
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Government Schemes",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "IGNOAPS, AB-PMJAY, SCSS, RVY & official links",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Icon(
                    imageVector = Icons.Outlined.ChevronRight,
                    contentDescription = "Open Government Schemes",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // Senior Rights Quiz Banner Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clickable(onClick = onViewQuiz),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = CareviaSecondaryContainer),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Quiz,
                        contentDescription = null,
                        tint = CareviaSecondary,
                        modifier = Modifier.size(22.dp),
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Senior Rights Quiz",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                    )
                    Text(
                        text = "Test your knowledge with interactive questions",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f),
                    )
                }
                Icon(
                    imageVector = Icons.Outlined.ChevronRight,
                    contentDescription = "Open Senior Rights Quiz",
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                )
            }
        }

        // Daily Care Tip
        CareviaCard(modifier = Modifier.padding(horizontal = 20.dp)) {
            Text(
                text = "Daily Care Tip",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = "Keep a glass of water nearby and take your morning medications at the same time each day.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(top = 6.dp),
            )
        }
    }

    activeRight?.let { right ->
        AlertDialog(
            onDismissRequest = { activeRight = null },
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Gavel,
                    contentDescription = null,
                    tint = CareviaPrimary,
                )
            },
            title = { Text(right.title) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(
                        color = CareviaPrimaryContainer,
                        shape = RoundedCornerShape(50),
                    ) {
                        Text(
                            text = right.categoryTitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    }
                    Text(
                        text = right.summary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "Key Takeaways",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.primary,
                    )
                    right.keyTakeaways.forEach { takeaway ->
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                tint = CareviaPrimary,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = takeaway,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val targetCategory = right.categoryId
                        activeRight = null
                        onOpenLegalDetail(targetCategory)
                    },
                ) {
                    Text("Read Full Page")
                }
            },
            dismissButton = {
                TextButton(onClick = { activeRight = null }) {
                    Text("Close")
                }
            },
        )
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onBackground,
    )
}

@Composable
private fun QuickAccessCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: androidx.compose.ui.graphics.Color,
    contentColor: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit,
    hasBorder: Boolean = false,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = if (hasBorder) BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)) else null,
        elevation = CardDefaults.cardElevation(defaultElevation = if (hasBorder) 1.dp else 0.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(24.dp),
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = contentColor,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = contentColor.copy(alpha = 0.8f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun LegalCategoryCard(
    category: LegalCategory,
    isSelected: Boolean,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit,
) {
    val icon = when (category.id) {
        "cat-maintenance" -> Icons.Outlined.VolunteerActivism
        "cat-property" -> Icons.Outlined.Home
        "cat-healthcare" -> Icons.Outlined.LocalHospital
        "cat-pensions" -> Icons.Outlined.AccountBalanceWallet
        "cat-protection" -> Icons.Outlined.Security
        "cat-welfare" -> Icons.Outlined.AccountBalance
        else -> Icons.Outlined.Balance
    }

    Card(
        modifier = Modifier
            .width(156.dp)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) CareviaPrimary else MaterialTheme.colorScheme.surface,
        ),
        border = BorderStroke(
            width = if (isSelected) 0.dp else 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f),
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 2.dp else 1.dp),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(
                            if (isSelected) {
                                MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)
                            } else {
                                CareviaPrimaryContainer
                            },
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else CareviaPrimary,
                        modifier = Modifier.size(20.dp),
                    )
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.size(32.dp),
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark category",
                        tint = if (isSelected) {
                            MaterialTheme.colorScheme.onPrimary
                        } else if (isBookmarked) {
                            CareviaPrimary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = category.title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = "${category.articleCount} guides",
                style = MaterialTheme.typography.bodySmall,
                color = if (isSelected) {
                    MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
private fun FeaturedRightCard(
    right: FeaturedRight,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    color = CareviaSecondaryContainer,
                    shape = RoundedCornerShape(50),
                ) {
                    Text(
                        text = right.categoryTitle,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                        color = CareviaSecondary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = right.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = right.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            IconButton(onClick = onToggleBookmark) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                    contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark right",
                    tint = if (isBookmarked) CareviaPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = "View details",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    CareviaTheme {
        HomeScreen(
            summary = CareSummary(patientName = "Alex", upcomingCount = 2, activeReminders = 3),
            legalCategories = listOf(
                LegalCategory("cat-patient", "Patient Rights", "Access & fair care", 8),
                LegalCategory("cat-privacy", "Privacy & Data", "Records & confidentiality", 6),
            ),
            featuredRights = listOf(
                FeaturedRight(
                    id = "right-1",
                    categoryId = "cat-privacy",
                    categoryTitle = "Privacy & Data",
                    title = "Right to Access Your Medical Records",
                    summary = "Request digital or paper copies of your diagnoses, lab results, and visit notes.",
                    keyTakeaways = listOf("Clinics must respond within statutory timelines."),
                ),
            ),
            onViewAppointments = {},
        )
    }
}
