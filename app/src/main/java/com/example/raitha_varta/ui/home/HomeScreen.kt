package com.example.raitha_varta.ui.home

import android.Manifest
import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.SwipeLeft
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.raitha_varta.R
import com.example.raitha_varta.domain.model.DailyTip
import com.example.raitha_varta.ui.expert.ExpertBottomSheet
import com.example.raitha_varta.ui.filter.CropFilterChips
import com.example.raitha_varta.ui.theme.*
import com.example.raitha_varta.utils.stringResourceLocalized
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val tips by viewModel.tips.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Camera/gallery launchers
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { viewModel.onPhotoSelected(it) }
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) pendingCameraUri?.let { viewModel.onPhotoSelected(it) }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val uri = createCameraUri(context)
            if (uri != null) {
                pendingCameraUri = uri
                cameraLauncher.launch(uri)
            }
        }
    }

    // Swipe hint animation
    val infiniteTransition = rememberInfiniteTransition(label = "swipe_hint")
    val hintOffsetX by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -12f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "hint_x"
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            // ── Premium Gradient Top Bar ──────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(TopBarGradientStart, TopBarGradientEnd)
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // App Title with Icon
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Small leaf icon for branding
                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.15f),
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Eco,
                                    contentDescription = null,
                                    tint = SplashAccent,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        Column {
                            Text(
                                text = stringResourceLocalized(R.string.app_name, uiState.isInEnglish),
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                ),
                                color = Color.White
                            )
                            Text(
                                text = if (uiState.isInEnglish) "Flash-Card Advisor" else "ಫ್ಲ್ಯಾಶ್-ಕಾರ್ಡ್ ಸಲಹೆಗಾರ",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        }
                    }

                    // Language Toggle Button
                    Surface(
                        onClick = { viewModel.onLanguageToggle(!uiState.isInEnglish) },
                        shape = RoundedCornerShape(20.dp),
                        color = if (uiState.isInEnglish)
                            Color.White.copy(alpha = 0.25f)
                        else
                            Color.White.copy(alpha = 0.12f),
                        border = BorderStroke(
                            1.dp,
                            Color.White.copy(alpha = 0.3f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Translate,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (uiState.isInEnglish)
                                    stringResourceLocalized(R.string.translate_toggle_en, uiState.isInEnglish)
                                else
                                    stringResourceLocalized(R.string.translate_toggle_kn, uiState.isInEnglish),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Color.White
                            )
                        }
                    }
                }
            }
        },
        floatingActionButton = {
            // ── Enhanced FAB with shadow ──────────────────────────────────────
            ExtendedFloatingActionButton(
                onClick = { viewModel.onExpertFabClicked() },
                icon = {
                    Icon(
                        imageVector = Icons.Filled.CameraAlt,
                        contentDescription = stringResourceLocalized(R.string.fab_ask_expert, uiState.isInEnglish)
                    )
                },
                text = {
                    Text(
                        text = stringResourceLocalized(R.string.fab_ask_expert, uiState.isInEnglish),
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                    )
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.shadow(
                    elevation = 12.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                    spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                )
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {

                // Filter chips
                CropFilterChips(
                    selectedCategory = uiState.selectedCategory,
                    onCategorySelected = viewModel::onCategorySelected,
                    isEnglish = uiState.isInEnglish
                )

                if (tips.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(
                                color = MaterialTheme.colorScheme.primary,
                                strokeWidth = 3.dp
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = if (uiState.isInEnglish) "Loading tips..." else "ಸಲಹೆಗಳನ್ನು ಲೋಡ್ ಮಾಡಲಾಗುತ್ತಿದೆ...",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                            )
                        }
                    }
                } else {
                    // ── Swipe Hint Row (above cards, never covered by FAB) ───
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 2.dp, bottom = 4.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.SwipeLeft,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                            modifier = Modifier
                                .size(16.dp)
                                .graphicsLayer { translationX = hintOffsetX }
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (uiState.isInEnglish) "Swipe to see next tip" else "ಮುಂದಿನ ಸಲಹೆಗೆ ಸ್ವೈಪ್ ಮಾಡಿ",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                        )
                    }

                    // Tinder-style Card Stack
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        // Only show top 2 cards for performance and stack look
                        val visibleTips = tips.take(2).reversed()
                        visibleTips.forEachIndexed { index, tip ->
                            val isTopCard = index == visibleTips.size - 1

                            SwipeableCard(
                                key = tip.id,
                                isEnabled = isTopCard,
                                onSwiped = { viewModel.moveTipToBack() }
                            ) {
                                if (tip.isSuccessStory) {
                                    SuccessStoryCard(
                                        tip = tip,
                                        isEnglish = uiState.isInEnglish,
                                        modifier = Modifier.fillMaxHeight(0.92f)
                                    )
                                } else {
                                    TipCard(
                                        tip = tip,
                                        isEnglish = uiState.isInEnglish,
                                        modifier = Modifier.fillMaxHeight(0.92f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Expert Ask bottom sheet
            if (uiState.showExpertSheet) {
                ExpertPhotoPickerSheet(
                    photoUri = uiState.selectedPhotoUri,
                    isEnglish = uiState.isInEnglish,
                    onDismiss = viewModel::onExpertSheetDismissed,
                    onCameraClick = {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    },
                    onGalleryClick = {
                        galleryLauncher.launch("image/*")
                    }
                )
            }
        }
    }
}

/**
 * Custom swipeable card that handles Tinder-like gestures.
 */
@Composable
fun SwipeableCard(
    key: Any,
    isEnabled: Boolean,
    onSwiped: () -> Unit,
    content: @Composable () -> Unit
) {
    val offsetX = remember { Animatable(0f) }
    val rotation = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                translationX = offsetX.value
                rotationZ = rotation.value
                val scale = if (isEnabled) 1f else 0.95f
                scaleX = scale
                scaleY = scale
                alpha = if (isEnabled) 1f else 0.7f
            }
            .then(
                if (isEnabled) {
                    Modifier.pointerInput(key) {
                        detectDragGestures(
                            onDrag = { change, dragAmount ->
                                change.consume()
                                scope.launch {
                                    offsetX.snapTo(offsetX.value + dragAmount.x)
                                    rotation.snapTo(offsetX.value / 10f)
                                }
                            },
                            onDragEnd = {
                                if (offsetX.value.absoluteValue > 300f) {
                                    // Swipe away
                                    scope.launch {
                                        val targetX = if (offsetX.value > 0) 1000f else -1000f
                                        offsetX.animateTo(targetX, tween(300))
                                        onSwiped()
                                        // Reset for reuse (since the list rotates)
                                        offsetX.snapTo(0f)
                                        rotation.snapTo(0f)
                                    }
                                } else {
                                    // Snap back
                                    scope.launch {
                                        launch { offsetX.animateTo(0f, spring()) }
                                        launch { rotation.animateTo(0f, spring()) }
                                    }
                                }
                            }
                        )
                    }
                } else Modifier
            )
    ) {
        content()
    }
}


private fun createCameraUri(context: Context): Uri? {
    return try {
        val contentValues = ContentValues().apply {
            put(
                MediaStore.Images.Media.DISPLAY_NAME,
                "expert_photo_${System.currentTimeMillis()}.jpg"
            )
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
        }
        context.contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            contentValues
        )
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

/**
 * Intermediary sheet to let user choose Camera or Gallery before showing the expert response.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ExpertPhotoPickerSheet(
    photoUri: Uri?,
    isEnglish: Boolean,
    onDismiss: () -> Unit,
    onCameraClick: () -> Unit,
    onGalleryClick: () -> Unit
) {
    if (photoUri != null) {
        ExpertBottomSheet(
            photoUri = photoUri,
            isEnglish = isEnglish,
            onDismiss = onDismiss
        )
    } else {
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 24.dp)
                    .navigationBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResourceLocalized(R.string.expert_photo_prompt, isEnglish),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = {
                            onDismiss()
                            onCameraClick()
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                    ) {
                        Text(
                            text = stringResourceLocalized(R.string.camera, isEnglish),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Button(
                        onClick = {
                            onDismiss()
                            onGalleryClick()
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text(
                            text = stringResourceLocalized(R.string.gallery, isEnglish),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }
    }
}
