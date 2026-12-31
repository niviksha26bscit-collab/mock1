package com.carevia.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Elderly
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import com.carevia.app.data.model.FeaturedRight
import com.carevia.app.data.model.GovernmentScheme
import com.carevia.app.data.model.IndianLawGuide
import com.carevia.app.data.model.LegalCategory
import com.carevia.app.data.model.SeniorCitizenRight
import com.carevia.app.ui.components.CareviaCard
import com.carevia.app.ui.theme.CareviaPrimary
import com.carevia.app.ui.theme.CareviaPrimaryContainer
import com.carevia.app.ui.theme.CareviaSecondary
import com.carevia.app.ui.theme.CareviaSecondaryContainer
import com.carevia.app.ui.theme.CareviaTheme

private enum class BookmarkFilter(val label: String) {
    ALL("All"),
    RIGHTS("Rights"),
    LAWS("Laws & Schemes"),
    CATEGORIES("Categories"),
}

private data class SavedBookmarkItem(
    val key: String,
    val type: BookmarkFilter,
    val badge: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onOpen: () -> Unit,
)

@Composable
fun BookmarksScreen(
    bookmarkedIds: Set<String>,
    featuredRights: List<FeaturedRight>,
    seniorCitizenRights: List<SeniorCitizenRight>,
    indianLawGuides: List<IndianLawGuide>,
    governmentSchemes: List<GovernmentScheme> = emptyList(),
    legalCategories: List<LegalCategory>,
    onToggleBookmark: (String) -> Unit,
    onOpenSeniorRights: () -> Unit,
    onOpenIndianLaws: () -> Unit,
    onOpenSchemes: () -> Unit = {},
    onOpenLegalDetail: (String) -> Unit,
    onBack: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    var selectedFilter by rememberSaveable { mutableStateOf(BookmarkFilter.ALL) }

    val savedItems = buildList {
        seniorCitizenRights.forEach { right ->
            val key = BookmarkManager.keyForSeniorRight(right.id)
            if (key in bookmarkedIds) {
                add(
                    SavedBookmarkItem(
                        key = key,
                        type = BookmarkFilter.RIGHTS,
                        badge = "Senior Citizen Right",
                        title = right.title,
                        subtitle = right.shortSummary,
                        icon = Icons.Outlined.Elderly,
                        onOpen = onOpenSeniorRights,
                    ),
                )
            }
        }
        featuredRights.forEach { right ->
            val key = BookmarkManager.keyForFeaturedRight(right.id)
            if (key in bookmarkedIds) {
                add(
                    SavedBookmarkItem(
                        key = key,
                        type = BookmarkFilter.RIGHTS,
                        badge = right.categoryTitle,
                        title = right.title,
                        subtitle = right.summary,
                        icon = Icons.Outlined.Balance,
                        onOpen = { onOpenLegalDetail(right.categoryId) },
                    ),
                )
            }
        }
        indianLawGuides.forEach { law ->
            val key = BookmarkManager.keyForIndianLaw(law.id)
            if (key in bookmarkedIds) {
                add(
                    SavedBookmarkItem(
                        key = key,
                        type = BookmarkFilter.LAWS,
                        badge = law.categoryTag,
                        title = law.officialName,
                        subtitle = law.summary,
                        icon = Icons.Outlined.Gavel,
                        onOpen = onOpenIndianLaws,
                    ),
                )
            }
        }
        governmentSchemes.forEach { scheme ->
            val key = BookmarkManager.keyForScheme(scheme.id)
            if (key in bookmarkedIds) {
                add(
                    SavedBookmarkItem(
                        key = key,
                        type = BookmarkFilter.LAWS,
                        badge = "${scheme.shortCode} · Scheme",
                        title = scheme.title,
                        subtitle = scheme.summary,
                        icon = Icons.Outlined.AccountBalance,
                        onOpen = onOpenSchemes,
                    ),
                )
            }
        }
        legalCategories.forEach { category ->
            val key = BookmarkManager.keyForCategory(category.id)
            if (key in bookmarkedIds) {
                add(
                    SavedBookmarkItem(
                        key = key,
                        type = BookmarkFilter.CATEGORIES,
                        badge = "Legal Category",
                        title = category.title,
                        subtitle = category.subtitle,
                        icon = Icons.Outlined.Balance,
                        onOpen = { onOpenLegalDetail(category.id) },
                    ),
                )
            }
        }
    }

    val visibleItems = savedItems.filter {
        selectedFilter == BookmarkFilter.ALL || it.type == selectedFilter
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Go back",
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Saved Bookmarks",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f),
            )
            Surface(
                color = CareviaPrimaryContainer,
                shape = RoundedCornerShape(50),
            ) {
                Text(
                    text = "${savedItems.size} saved",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = CareviaPrimary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }
        }

        // Filter Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(BookmarkFilter.entries) { filter ->
                FilterChip(
                    selected = selectedFilter == filter,
                    onClick = { selectedFilter = filter },
                    label = { Text(filter.label) },
                )
            }
        }

        if (visibleItems.isEmpty()) {
            CareviaCard {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(CareviaPrimaryContainer),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.BookmarkBorder,
                            contentDescription = null,
                            tint = CareviaPrimary,
                            modifier = Modifier.size(28.dp),
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = if (savedItems.isEmpty()) "No saved bookmarks yet" else "No saved items in this filter",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "Tap the bookmark icon on any right, government scheme, Indian law, or legal category card to save it for quick reading later.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 6.dp),
                    )
                }
            }
        } else {
            visibleItems.forEach { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = item.onOpen),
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
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(CareviaPrimaryContainer),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = null,
                                tint = CareviaPrimary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                color = CareviaSecondaryContainer,
                                shape = RoundedCornerShape(50),
                            ) {
                                Text(
                                    text = item.badge,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                                    color = CareviaSecondary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = item.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 2.dp),
                            )
                        }
                        IconButton(onClick = { onToggleBookmark(item.key) }) {
                            Icon(
                                imageVector = Icons.Filled.Bookmark,
                                contentDescription = "Remove bookmark",
                                tint = CareviaPrimary,
                            )
                        }
                        Icon(
                            imageVector = Icons.Outlined.ChevronRight,
                            contentDescription = "Open item",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun BookmarksScreenPreview() {
    CareviaTheme {
        BookmarksScreen(
            bookmarkedIds = emptySet(),
            featuredRights = emptyList(),
            seniorCitizenRights = emptyList(),
            indianLawGuides = emptyList(),
            legalCategories = emptyList(),
            onToggleBookmark = {},
            onOpenSeniorRights = {},
            onOpenIndianLaws = {},
            onOpenLegalDetail = {},
        )
    }
}
