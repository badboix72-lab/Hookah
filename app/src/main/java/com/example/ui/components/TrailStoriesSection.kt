package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.TrailStory
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldBorderGradient
import com.example.ui.theme.HolographicHorizontalGradient
import com.example.ui.theme.HotMagenta
import com.example.ui.theme.IridescentBorderGradient
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.MistMuted
import com.example.ui.theme.MistSecondary
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianGlass
import com.example.ui.theme.ObsidianGlassStrong
import com.example.ui.theme.PureMist

@Composable
fun TrailStoriesSection(
    stories: List<TrailStory>,
    onLeaveMarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            EditionPill(
                text = "8TH EDITION COMMUNITY WALL",
                accentColor = HotMagenta
            )
            Text(
                text = stringResource(R.string.stories_section_title),
                style = MaterialTheme.typography.displayMedium.copy(
                    brush = HolographicHorizontalGradient
                )
            )
            Text(
                text = stringResource(R.string.stories_section_subtitle),
                style = MaterialTheme.typography.bodyMedium
            )
            GlassSecondaryButton(
                text = stringResource(R.string.leave_your_mark),
                leadingIcon = Icons.Rounded.EditNote,
                onClick = onLeaveMarkClick,
                modifier = Modifier.testTag("leave_your_mark_button")
            )
        }

        // Horizontal Marquee-Style Story Cards
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            stories.forEach { story ->
                TrailStoryCard(story = story)
            }
        }
    }
}

@Composable
private fun TrailStoryCard(story: TrailStory) {
    val borderBrush = if (story.isUserCreated || story.regionTag == "IN") {
        GoldBorderGradient
    } else {
        IridescentBorderGradient
    }

    GlassCard(
        modifier = Modifier.width(276.dp),
        cornerRadius = 22.dp,
        borderBrush = borderBrush,
        backgroundColor = ObsidianGlass
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(ElectricCyan.copy(alpha = 0.18f))
                            .border(1.dp, ElectricCyan.copy(alpha = 0.5f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = story.author.take(1).uppercase(),
                            style = MaterialTheme.typography.labelLarge.copy(color = ElectricCyan)
                        )
                    }
                    Column {
                        Text(
                            text = story.author,
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = PureMist,
                                fontSize = 14.sp
                            ),
                            maxLines = 1
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = MistMuted,
                                modifier = Modifier.size(11.dp)
                            )
                            Text(
                                text = story.city,
                                style = MaterialTheme.typography.labelSmall.copy(color = MistMuted),
                                maxLines = 1
                            )
                        }
                    }
                }
                EditionPill(
                    text = if (story.isUserCreated) "NEW" else story.regionTag,
                    accentColor = if (story.isUserCreated) ElectricCyan else LuxuryGold
                )
            }

            // Star Rating Row
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                for (star in 1..5) {
                    Icon(
                        imageVector = if (star <= story.rating) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                        contentDescription = null,
                        tint = if (star <= story.rating) LuxuryGold else MistMuted,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Text(
                text = story.pairingTitle,
                style = MaterialTheme.typography.labelMedium.copy(
                    color = ElectricCyan,
                    fontWeight = FontWeight.Bold
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = "“${story.reviewText}”",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = PureMist.copy(alpha = 0.88f)
                ),
                maxLines = 4,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun LeaveYourMarkDialog(
    onDismiss: () -> Unit,
    onSubmit: (author: String, city: String, pairing: String, review: String, rating: Int) -> Unit
) {
    var author by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var pairing by remember { mutableStateOf("") }
    var review by remember { mutableStateOf("") }
    var rating by remember { mutableIntStateOf(5) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = ElectricCyan,
        unfocusedBorderColor = ObsidianBorder,
        focusedTextColor = PureMist,
        unfocusedTextColor = PureMist,
        focusedLabelColor = ElectricCyan,
        unfocusedLabelColor = MistSecondary,
        cursorColor = ElectricCyan
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = ObsidianGlassStrong,
        titleContentColor = PureMist,
        textContentColor = MistSecondary,
        shape = RoundedCornerShape(26.dp),
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "LEAVE YOUR MARK",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        brush = HolographicHorizontalGradient
                    )
                )
                Text(
                    text = "Pin your favorite flavor trail live to the community wall.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = author,
                    onValueChange = { author = it },
                    label = { Text("Your Name / Handle") },
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("story_author_input")
                )
                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it },
                    label = { Text("City or Lounge") },
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("story_city_input")
                )
                OutlinedTextField(
                    value = pairing,
                    onValueChange = { pairing = it },
                    label = { Text("Favorite Blend / Pairing") },
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("story_pairing_input")
                )
                OutlinedTextField(
                    value = review,
                    onValueChange = {
                        review = it
                        errorMsg = null
                    },
                    label = { Text("Your Story or Review") },
                    minLines = 3,
                    maxLines = 4,
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("story_review_input")
                )

                // Interactive Star Rating
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "Rating:",
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(end = 6.dp)
                    )
                    for (star in 1..5) {
                        IconButton(onClick = { rating = star }) {
                            Icon(
                                imageVector = if (star <= rating) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                                contentDescription = "Rate $star stars",
                                tint = if (star <= rating) LuxuryGold else MistMuted,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }

                if (errorMsg != null) {
                    Text(
                        text = errorMsg.orEmpty(),
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFFFF5C7A))
                    )
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = MistSecondary)
            }
        },
        confirmButton = {
            HolographicPrimaryButton(
                text = "Post Story",
                onClick = {
                    if (review.trim().length < 6) {
                        errorMsg = "Write a brief flavor note (6+ chars) to publish."
                    } else {
                        onSubmit(author, city, pairing, review, rating)
                    }
                },
                modifier = Modifier.testTag("story_submit_button")
            )
        }
    )
}
