
package com.example.seatspot.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.seatspot.data.model.Library
import com.example.seatspot.data.repository.FirestoreRepository
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext

// -----------------------------------------------------
// COLORS
// -----------------------------------------------------

private val LibraryNavy = Color(0xFF1B2A6B)
private val LibraryBlue = Color(0xFF2447A8)
private val LibraryTeal = Color(0xFF1FB5A8)
private val LibraryBackground = Color(0xFFF3F6FC)
private val LibraryText = Color(0xFF172554)
private val LibraryMuted = Color(0xFF64748B)
private val LibrarySoftBlue = Color(0xFFE8EEFF)
private val LibrarySoftTeal = Color(0xFFDDF7F2)

// -----------------------------------------------------
// FACILITY ICON TYPES
// -----------------------------------------------------

private enum class FacilityIcon {
    BOOKS, COMPUTER, GROUP, CHAIR
}

// -----------------------------------------------------
// LIBRARY OVERVIEW SCREEN
// -----------------------------------------------------

@Composable
fun LibraryOverviewScreen(
    onBackClick: () -> Unit,
    onExploreSeatsClick: () -> Unit,
    onDiscussionRoomsClick: () -> Unit,
    onStudyResourcesClick: () -> Unit
) {

    var library by remember { mutableStateOf<Library?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showStudyResources by remember {
        mutableStateOf(false)
    }

    val context = LocalContext.current

    val repository = remember { FirestoreRepository() }

    DisposableEffect(Unit) {

        val listener = repository.observeLibrary { result ->

            result.onSuccess {
                library = it
                errorMessage = null
                isLoading = false
            }

            result.onFailure {
                errorMessage = it.localizedMessage
                    ?: "Unable to load library information."

                isLoading = false
            }
        }

        onDispose {
            listener.remove()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LibraryBackground)
    ) {

        // -------------------------------------------------
        // HEADER
        // -------------------------------------------------

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(
                    RoundedCornerShape(
                        bottomStart = 30.dp,
                        bottomEnd = 30.dp
                    )
                )
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            LibraryNavy,
                            LibraryBlue
                        )
                    )
                )
                .padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 18.dp,
                    bottom = 28.dp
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
                text = "Library Overview",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Your study space at a glance",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.82f)
            )
        }

        // -------------------------------------------------
        // MAIN SCROLLABLE CONTENT
        // -------------------------------------------------

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(
                    horizontal = 20.dp,
                    vertical = 20.dp
                ),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {

            // -------------------------------------------------
            // LIBRARY SUMMARY
            // -------------------------------------------------

            when {

                isLoading -> {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(170.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        CircularProgressIndicator(
                            color = LibraryBlue
                        )
                    }
                }

                errorMessage != null -> {

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {

                            Text(
                                text = "Unable to load library information",
                                color = LibraryText,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = errorMessage!!,
                                color = LibraryMuted,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                library != null -> {

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(
                                elevation = 5.dp,
                                shape = RoundedCornerShape(24.dp),
                                ambientColor = LibraryNavy.copy(alpha = 0.12f),
                                spotColor = LibraryNavy.copy(alpha = 0.12f)
                            ),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {

                            Text(
                                text = "CENTRAL LIBRARY",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = LibraryTeal,
                                letterSpacing = 1.2.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Your space to focus and grow.",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = LibraryText
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                FacilityIconBox(
                                    icon = FacilityIcon.BOOKS,
                                    background = LibrarySoftBlue,
                                    tint = LibraryBlue
                                )

                                Spacer(modifier = Modifier.width(16.dp))

                                Column {

                                    Text(
                                        text = "${library!!.totalResources}",
                                        fontSize = 32.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = LibraryBlue
                                    )

                                    Text(
                                        text = "Total study resources",
                                        fontSize = 13.sp,
                                        color = LibraryMuted
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // -------------------------------------------------
            // LIBRARY FACILITIES
            // -------------------------------------------------

            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                Text(
                    text = "Library Facilities",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = LibraryText
                )

                // FIRST ROW

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {



                    FacilityCard(
                        icon = FacilityIcon.BOOKS,
                        title = "Study Resources",
                        description = "Books and learning materials",
                        modifier = Modifier.weight(1f),
                        background = LibrarySoftBlue,
                        tint = LibraryBlue,
                        onClick = onStudyResourcesClick
                    )



                    FacilityCard(
                        icon = FacilityIcon.COMPUTER,
                        title = "Computer Lab",
                        description = "Computer workstations",
                        modifier = Modifier.weight(1f),
                        background = LibrarySoftTeal,
                        tint = LibraryTeal,
                        onClick = onExploreSeatsClick
                    )
                }

                // SECOND ROW

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    FacilityCard(
                        icon = FacilityIcon.GROUP,
                        title = "Discussion Rooms",
                        description = "Collaborative study spaces",
                        modifier = Modifier.weight(1f),
                        background = LibrarySoftTeal,
                        tint = LibraryTeal,
                        onClick = onDiscussionRoomsClick
                    )

                    FacilityCard(
                        icon = FacilityIcon.CHAIR,
                        title = "Study Seating",
                        description = "Individual study areas",
                        modifier = Modifier.weight(1f),
                        background = LibrarySoftBlue,
                        tint = LibraryBlue,
                        onClick = onExploreSeatsClick
                    )
                }
            }

            // -------------------------------------------------
            // EXPLORE SEATS CARD
            // -------------------------------------------------

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(24.dp)
                    ),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Find your study spot",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = LibraryText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Check available seats and reserve a comfortable place for your next study session.",
                        fontSize = 13.sp,
                        color = LibraryMuted,
                        lineHeight = 19.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onExploreSeatsClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(15.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LibraryBlue
                        )
                    ) {

                        Text(
                            text = "Explore Seats  →",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            // -------------------------------------------------
            // DISCUSSION ROOM SHORTCUT
            // -------------------------------------------------

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onDiscussionRoomsClick()
                    },
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = LibrarySoftTeal
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 2.dp
                )
            ) {

                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    FacilityIconBox(
                        icon = FacilityIcon.GROUP,
                        background = Color.White.copy(alpha = 0.75f),
                        tint = LibraryTeal
                    )

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Need a group study space?",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = LibraryText
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Explore discussion rooms",
                            fontSize = 12.sp,
                            color = LibraryMuted
                        )
                    }

                    Text(
                        text = "→",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = LibraryTeal
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))


            if (showStudyResources) {

                val resources = listOf(
                    Triple(
                        "NPTEL",
                        "Engineering courses and video lectures",
                        "https://nptel.ac.in/"
                    ),
                    Triple(
                        "SWAYAM",
                        "Free online courses from Indian institutions",
                        "https://swayam.gov.in/"
                    ),
                    Triple(
                        "National Digital Library",
                        "Explore books and academic learning materials",
                        "https://ndl.iitkgp.ac.in/"
                    ),
                    Triple(
                        "MIT OpenCourseWare",
                        "University course materials across subjects",
                        "https://ocw.mit.edu/"
                    ),
                    Triple(
                        "Android Developers",
                        "Learn Kotlin and Jetpack Compose",
                        "https://developer.android.com/"
                    )
                )

                AlertDialog(
                    onDismissRequest = {
                        showStudyResources = false
                    },
                    containerColor = Color.White,
                    shape = RoundedCornerShape(24.dp),

                    title = {
                        Text(
                            text = "Study Resources",
                            fontWeight = FontWeight.Bold,
                            color = LibraryText
                        )
                    },

                    text = {
                        Column(
                            modifier = Modifier
                                .heightIn(max = 380.dp)
                                .verticalScroll(rememberScrollState())
                        ) {

                            Text(
                                text = "Explore useful learning platforms and academic resources.",
                                fontSize = 13.sp,
                                color = LibraryMuted
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            resources.forEach { resource ->

                                TextButton(
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = {

                                        try {
                                            val intent = Intent(
                                                Intent.ACTION_VIEW,
                                                Uri.parse(resource.third)
                                            )

                                            context.startActivity(intent)

                                        } catch (e: ActivityNotFoundException) {

                                            Toast.makeText(
                                                context,
                                                "No browser found",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                                ) {

                                    Column(
                                        modifier = Modifier.fillMaxWidth()
                                    ) {

                                        Text(
                                            text = resource.first,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = LibraryBlue
                                        )

                                        Spacer(
                                            modifier = Modifier.height(3.dp)
                                        )

                                        Text(
                                            text = resource.second,
                                            fontSize = 12.sp,
                                            color = LibraryMuted
                                        )
                                    }
                                }
                            }
                        }
                    },

                    confirmButton = {
                        TextButton(
                            onClick = {
                                showStudyResources = false
                            }
                        ) {
                            Text(
                                text = "Close",
                                color = LibraryBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                )
            }

        }
    }
}

// -----------------------------------------------------
// FACILITY CARD
// -----------------------------------------------------

@Composable
private fun FacilityCard(
    icon: FacilityIcon,
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    background: Color,
    tint: Color,
    onClick: (() -> Unit)? = null
) {

    Card(
        modifier = modifier
            .height(180.dp)
            .then(
                if (onClick != null) {
                    Modifier.clickable {
                        onClick()
                    }
                } else {
                    Modifier
                }
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.Center
        ) {

            FacilityIconBox(
                icon = icon,
                background = background,
                tint = tint
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = LibraryText
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = description,
                fontSize = 11.sp,
                color = LibraryMuted,
                lineHeight = 15.sp
            )

            if (onClick != null) {

                Spacer(modifier = Modifier.height(9.dp))

                Text(
                    text = "Explore →",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = tint
                )
            }
        }
    }
}

// -----------------------------------------------------
// ICON CONTAINER
// -----------------------------------------------------

@Composable
private fun FacilityIconBox(
    icon: FacilityIcon,
    background: Color,
    tint: Color
) {

    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(background),
        contentAlignment = Alignment.Center
    ) {

        FacilityVectorIcon(
            icon = icon,
            tint = tint,
            modifier = Modifier.size(27.dp)
        )
    }
}

// -----------------------------------------------------
// CUSTOM VECTOR ICONS
// -----------------------------------------------------

@Composable
private fun FacilityVectorIcon(
    icon: FacilityIcon,
    tint: Color,
    modifier: Modifier = Modifier
) {

    Canvas(modifier = modifier) {

        val w = size.width
        val h = size.height

        val stroke = Stroke(
            width = w * 0.075f,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )

        when (icon) {

            // BOOKS ICON

            FacilityIcon.BOOKS -> {

                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.12f, h * 0.15f),
                    size = Size(w * 0.70f, h * 0.23f),
                    cornerRadius = CornerRadius(w * 0.06f)
                )

                drawRoundRect(
                    color = tint.copy(alpha = 0.75f),
                    topLeft = Offset(w * 0.18f, h * 0.42f),
                    size = Size(w * 0.70f, h * 0.23f),
                    cornerRadius = CornerRadius(w * 0.06f)
                )

                drawRoundRect(
                    color = tint.copy(alpha = 0.55f),
                    topLeft = Offset(w * 0.10f, h * 0.69f),
                    size = Size(w * 0.70f, h * 0.20f),
                    cornerRadius = CornerRadius(w * 0.06f)
                )

                drawLine(
                    Color.White,
                    Offset(w * 0.25f, h * 0.15f),
                    Offset(w * 0.25f, h * 0.38f),
                    stroke.width * 0.7f
                )
            }

            // COMPUTER ICON

            FacilityIcon.COMPUTER -> {

                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.10f, h * 0.12f),
                    size = Size(w * 0.80f, h * 0.55f),
                    cornerRadius = CornerRadius(w * 0.07f),
                    style = stroke
                )

                drawLine(
                    tint,
                    Offset(w * 0.50f, h * 0.68f),
                    Offset(w * 0.50f, h * 0.85f),
                    stroke.width
                )

                drawLine(
                    tint,
                    Offset(w * 0.28f, h * 0.88f),
                    Offset(w * 0.72f, h * 0.88f),
                    stroke.width
                )
            }

            // GROUP ICON

            FacilityIcon.GROUP -> {

                drawCircle(
                    tint,
                    radius = w * 0.13f,
                    center = Offset(w * 0.50f, h * 0.25f)
                )

                drawCircle(
                    tint,
                    radius = w * 0.105f,
                    center = Offset(w * 0.20f, h * 0.38f)
                )

                drawCircle(
                    tint,
                    radius = w * 0.105f,
                    center = Offset(w * 0.80f, h * 0.38f)
                )

                drawArc(
                    color = tint,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(w * 0.25f, h * 0.43f),
                    size = Size(w * 0.50f, h * 0.48f),
                    style = stroke
                )

                drawArc(
                    color = tint,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(w * 0.01f, h * 0.57f),
                    size = Size(w * 0.34f, h * 0.34f),
                    style = stroke
                )

                drawArc(
                    color = tint,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(w * 0.65f, h * 0.57f),
                    size = Size(w * 0.34f, h * 0.34f),
                    style = stroke
                )
            }

            // CHAIR ICON

            FacilityIcon.CHAIR -> {

                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.27f, h * 0.12f),
                    size = Size(w * 0.48f, h * 0.40f),
                    cornerRadius = CornerRadius(w * 0.07f),
                    style = stroke
                )

                drawLine(
                    tint,
                    Offset(w * 0.20f, h * 0.58f),
                    Offset(w * 0.80f, h * 0.58f),
                    stroke.width
                )

                drawLine(
                    tint,
                    Offset(w * 0.27f, h * 0.58f),
                    Offset(w * 0.27f, h * 0.90f),
                    stroke.width
                )

                drawLine(
                    tint,
                    Offset(w * 0.73f, h * 0.58f),
                    Offset(w * 0.73f, h * 0.90f),
                    stroke.width
                )
            }
        }
    }
}
