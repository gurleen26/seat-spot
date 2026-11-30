
package com.example.seatspot.ui.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ResourcesNavy = Color(0xFF1B2A6B)
private val ResourcesBlue = Color(0xFF2447A8)
private val ResourcesBackground = Color(0xFFF3F6FC)
private val ResourcesText = Color(0xFF172554)
private val ResourcesMuted = Color(0xFF64748B)
private val ResourcesSoftBlue = Color(0xFFE8EEFF)

private data class LearningResource(
    val name: String,
    val description: String,
    val website: String,
    val symbol: String
)

@Composable
fun StudyResourcesScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    val learningResources = listOf(
        LearningResource(
            name = "NPTEL",
            description = "Engineering courses and video lectures",
            website = "https://nptel.ac.in/",
            symbol = "N"
        ),
        LearningResource(
            name = "SWAYAM",
            description = "Online courses from Indian institutions",
            website = "https://swayam.gov.in/",
            symbol = "S"
        ),
        LearningResource(
            name = "National Digital Library",
            description = "Books and academic learning materials",
            website = "https://ndl.iitkgp.ac.in/",
            symbol = "ND"
        ),
        LearningResource(
            name = "MIT OpenCourseWare",
            description = "University course materials",
            website = "https://ocw.mit.edu/",
            symbol = "M"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ResourcesBackground)
    ) {

        // HEADER
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(
                    RoundedCornerShape(
                        bottomStart = 28.dp,
                        bottomEnd = 28.dp
                    )
                )
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            ResourcesNavy,
                            ResourcesBlue
                        )
                    )
                )
                .padding(
                    horizontal = 20.dp,
                    vertical = 18.dp
                )
        ) {

            TextButton(
                onClick = onBackClick,
                contentPadding = PaddingValues(
                    horizontal = 0.dp,
                    vertical = 4.dp
                )
            ) {
                Text(
                    text = "← Back",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Study Resources",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Explore learning materials and academic resources",
                fontSize = 13.sp,
                color = Color.White.copy(alpha = 0.85f)
            )
        }

        // SCREEN CONTENT
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // ACADEMIC SYLLABUS
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Academic Syllabus",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = ResourcesText
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No syllabus added yet",
                            fontSize = 13.sp,
                            color = ResourcesMuted
                        )
                    }
                }
            }

            // LEARNING PLATFORMS
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Learning Platforms",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = ResourcesText
                )

                Text(
                    text = "Discover online courses and useful study materials.",
                    fontSize = 13.sp,
                    color = ResourcesMuted
                )

                learningResources.forEach { resource ->

                    LearningResourceCard(
                        resource = resource,
                        onClick = {
                            try {
                                val intent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse(resource.website)
                                )

                                context.startActivity(intent)

                            } catch (_: ActivityNotFoundException) {
                                Toast.makeText(
                                    context,
                                    "No browser found on this device",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun LearningResourceCard(
    resource: LearningResource,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // RESOURCE ICON
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(ResourcesSoftBlue),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = resource.symbol,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = ResourcesBlue
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // RESOURCE DETAILS
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = resource.name,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = ResourcesText
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = resource.description,
                    fontSize = 12.sp,
                    color = ResourcesMuted,
                    lineHeight = 17.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Explore website  ↗",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = ResourcesBlue
                )
            }
        }
    }
}
