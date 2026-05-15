package com.example.raitha_varta.ui.expert

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.raitha_varta.R
import com.example.raitha_varta.utils.stringResourceLocalized

/** Simulated Kannada AI response — hardcoded, no network needed. */
private val SIMULATED_EXPERT_RESPONSE_KN = """
ನಿಮ್ಮ ಎಲೆಯ ಫೋಟೋ ವಿಶ್ಲೇಷಿಸಿದಾಗ ಇದು ಮೈಟ್ (ಜೇಡರ ಹುಳ) ದಾಳಿಯ ಲಕ್ಷಣ ಕಾಣುತ್ತದೆ.

🌿 ಶಿಫಾರಸು:
• ಅಬಾಮೆಕ್ಟಿನ್ ೧.೮% ೧ ಮಿ.ಲೀ/ಲೀ. ನೀರಿಗೆ ಬೆರೆಸಿ ಸಿಂಪಡಿಸಿ.
• ೧೦ ದಿನ ಬಿಟ್ಟು ಮತ್ತೊಮ್ಮೆ ಸಿಂಪರಣೆ ಮಾಡಿ.
• ಸಿಂಪರಣೆ ಬೆಳಿಗ್ಗೆ ಅಥವಾ ಸಂಜೆ ಮಾಡಿ — ಬಿಸಿಲಿನ ವೇಳೆ ಬೇಡ.
• ರೋಗ ಹೆಚ್ಚಾದರೆ ಹತ್ತಿರದ ಕೃಷಿ ಅಧಿಕಾರಿಯನ್ನು ಸಂಪರ್ಕಿಸಿ.

— ಕೆ.ವಿ.ಕೆ ತಜ್ಞ ತಂಡ, ಶಿವಮೊಗ್ಗ
""".trimIndent()

/** Simulated English AI response. */
private val SIMULATED_EXPERT_RESPONSE_EN = """
Based on the analysis of your leaf photo, this looks like symptoms of a Mite (Spider Mite) attack.

🌿 Recommendation:
• Spray Abamectin 1.8% mixed with 1ml/L of water.
• Repeat the spray after 10 days.
• Spray in the morning or evening — avoid hot sunny hours.
• If the infection increases, contact your local agricultural officer.

— KVK Expert Team, Shivamogga
""".trimIndent()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpertBottomSheet(
    photoUri: Uri?,
    isEnglish: Boolean = false,
    onDismiss: () -> Unit,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
) {
    val responseText = if (isEnglish) SIMULATED_EXPERT_RESPONSE_EN else SIMULATED_EXPERT_RESPONSE_KN

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(top = 12.dp)
                    .width(40.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(MaterialTheme.colorScheme.outline)
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 40.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )

                    Text(
                        text = stringResourceLocalized(R.string.expert_response_title, isEnglish),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResourceLocalized(R.string.close, isEnglish),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Uploaded photo preview
            photoUri?.let { uri ->

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(16.dp))
                ) {

                    AsyncImage(
                        model = uri,
                        contentDescription = stringResourceLocalized(R.string.content_desc_tip_image, isEnglish),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )

                    // Gradient overlay
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.surface.copy(alpha = 0f),
                                        MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)
                                    )
                                )
                            )
                    )
                }
            }

            // Response card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                tonalElevation = 0.dp,
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    // Accent strip
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.dp)
                            .clip(RoundedCornerShape(1.5.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.primary,
                                        MaterialTheme.colorScheme.secondary
                                    )
                                )
                            )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = responseText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Start
                    )
                }
            }

            // Close button
            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {

                Text(
                    text = stringResourceLocalized(R.string.close, isEnglish),
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}