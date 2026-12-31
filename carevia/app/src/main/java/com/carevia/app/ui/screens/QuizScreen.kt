package com.carevia.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carevia.app.data.model.QuizQuestion
import com.carevia.app.ui.components.CareviaCard
import com.carevia.app.ui.components.PrimaryActionButton
import com.carevia.app.ui.theme.CareviaPrimary
import com.carevia.app.ui.theme.CareviaPrimaryContainer
import com.carevia.app.ui.theme.CareviaSecondary
import com.carevia.app.ui.theme.CareviaSecondaryContainer
import com.carevia.app.ui.theme.CareviaTheme
import com.carevia.app.ui.theme.StatusCancelledBg
import com.carevia.app.ui.theme.StatusCancelledText
import com.carevia.app.ui.theme.StatusCompletedBg
import com.carevia.app.ui.theme.StatusCompletedText

@Composable
fun QuizScreen(
    questions: List<QuizQuestion>,
    onBack: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var selectedOption by rememberSaveable { mutableStateOf<Int?>(null) }
    var score by rememberSaveable { mutableIntStateOf(0) }
    var quizCompleted by rememberSaveable { mutableStateOf(false) }

    fun restartQuiz() {
        currentIndex = 0
        selectedOption = null
        score = 0
        quizCompleted = false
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
                text = "Senior Rights Quiz",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f),
            )
            if (!quizCompleted && questions.isNotEmpty()) {
                Surface(
                    color = CareviaPrimaryContainer,
                    shape = RoundedCornerShape(50),
                ) {
                    Text(
                        text = "Score: $score",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = CareviaPrimary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }
            }
        }

        if (questions.isEmpty()) {
            CareviaCard {
                Text(
                    text = "No quiz questions available yet.",
                    style = MaterialTheme.typography.titleMedium,
                )
            }
        } else if (quizCompleted) {
            val total = questions.size
            val percent = ((score.toFloat() / total.toFloat()) * 100).toInt()
            val (headline, encouragement) = when {
                percent >= 80 -> "Excellent Awareness!" to "You have a strong understanding of senior citizen rights and key safeguards."
                percent >= 50 -> "Great Job!" to "You know many important rights. Review the guides anytime to boost your confidence."
                else -> "Good Start!" to "Every question helps build awareness. Try again after exploring the Senior Rights guides."
            }

            CareviaCard {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(CareviaPrimaryContainer),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.EmojiEvents,
                            contentDescription = null,
                            tint = CareviaPrimary,
                            modifier = Modifier.size(40.dp),
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = headline,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = encouragement,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 6.dp),
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Surface(
                        color = StatusCompletedBg,
                        shape = MaterialTheme.shapes.large,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = "$score / $total",
                                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                                color = StatusCompletedText,
                            )
                            Text(
                                text = "$percent% Correct",
                                style = MaterialTheme.typography.titleMedium,
                                color = StatusCompletedText,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    PrimaryActionButton(
                        text = "Retake Quiz",
                        onClick = ::restartQuiz,
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedButton(
                        onClick = onBack,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Back to Home",
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }
        } else {
            val question = questions[currentIndex]
            val progress = (currentIndex + 1).toFloat() / questions.size.toFloat()
            val hasAnswered = selectedOption != null

            // Progress Bar
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Question ${currentIndex + 1} of ${questions.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50)),
                    color = CareviaPrimary,
                    trackColor = CareviaPrimaryContainer,
                )
            }

            // Question Card
            CareviaCard {
                Surface(
                    color = CareviaSecondaryContainer,
                    shape = RoundedCornerShape(50),
                ) {
                    Text(
                        text = question.topicTag,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                        color = CareviaSecondary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }

            // Options
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                question.options.forEachIndexed { index, optionText ->
                    val isSelected = selectedOption == index
                    val isCorrect = index == question.correctOptionIndex

                    val containerColor = when {
                        !hasAnswered -> MaterialTheme.colorScheme.surface
                        isCorrect -> StatusCompletedBg
                        isSelected && !isCorrect -> StatusCancelledBg
                        else -> MaterialTheme.colorScheme.surface
                    }
                    val contentColor = when {
                        !hasAnswered -> MaterialTheme.colorScheme.onSurface
                        isCorrect -> StatusCompletedText
                        isSelected && !isCorrect -> StatusCancelledText
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    val borderColor = when {
                        !hasAnswered -> MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                        isCorrect -> StatusCompletedText
                        isSelected && !isCorrect -> StatusCancelledText
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !hasAnswered) {
                                selectedOption = index
                                if (index == question.correctOptionIndex) {
                                    score += 1
                                }
                            },
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = containerColor),
                        border = BorderStroke(if (isSelected || (hasAnswered && isCorrect)) 2.dp else 1.dp, borderColor),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = optionText,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontWeight = if (hasAnswered && (isCorrect || isSelected)) {
                                        FontWeight.SemiBold
                                    } else {
                                        FontWeight.Normal
                                    },
                                ),
                                color = contentColor,
                                modifier = Modifier.weight(1f),
                            )
                            if (hasAnswered && isCorrect) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Outlined.CheckCircle,
                                    contentDescription = "Correct answer",
                                    tint = StatusCompletedText,
                                )
                            } else if (hasAnswered && isSelected && !isCorrect) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Outlined.Cancel,
                                    contentDescription = "Incorrect answer",
                                    tint = StatusCancelledText,
                                )
                            }
                        }
                    }
                }
            }

            // Explanation Card
            AnimatedVisibility(visible = hasAnswered) {
                Surface(
                    color = CareviaPrimaryContainer.copy(alpha = 0.7f),
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = null,
                            tint = CareviaPrimary,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = if (selectedOption == question.correctOptionIndex) {
                                    "Correct!"
                                } else {
                                    "Good to know"
                                },
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                            Text(
                                text = question.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                    }
                }
            }

            if (hasAnswered) {
                PrimaryActionButton(
                    text = if (currentIndex == questions.lastIndex) "See Results" else "Next Question",
                    onClick = {
                        if (currentIndex == questions.lastIndex) {
                            quizCompleted = true
                        } else {
                            currentIndex += 1
                            selectedOption = null
                        }
                    },
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun QuizScreenPreview() {
    CareviaTheme {
        QuizScreen(
            questions = listOf(
                QuizQuestion(
                    id = "q-1",
                    topicTag = "Helplines",
                    question = "What is the National Helpline number for Senior Citizens in India?",
                    options = listOf("1098", "14567", "100", "1075"),
                    correctOptionIndex = 1,
                    explanation = "Elder Line (14567) is India's national helpline for senior citizens.",
                ),
            ),
        )
    }
}
