package com.jetbrains.kmpapp.screens.map

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jetbrains.kmpapp.data.HazardObject
import com.jetbrains.kmpapp.data.HazardRepository
import com.jetbrains.kmpapp.data.KitObject
import com.jetbrains.kmpapp.data.KitRepository
import com.jetbrains.kmpapp.data.VictimObject
import com.jetbrains.kmpapp.data.VictimRepository
import kmp_app_template.composeapp.generated.resources.Res
import kmp_app_template.composeapp.generated.resources.map_image
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject

@Composable
fun MapScreen(
    victimRepository: VictimRepository = koinInject(),
    hazardRepository: HazardRepository = koinInject(),
    kitRepository: KitRepository = koinInject()
) {
    // 1. Collect data from both repositories
    val victims by victimRepository.getObjects().collectAsStateWithLifecycle(emptyList())
    val hazards by hazardRepository.getObjects().collectAsStateWithLifecycle(emptyList())
    val kits by kitRepository.getObjects().collectAsStateWithLifecycle(emptyList())

    var selectedVictim by remember { mutableStateOf<VictimObject?>(null) }
    var selectedHazard by remember { mutableStateOf<HazardObject?>(null) }
    var selectedKit by remember { mutableStateOf<KitObject?>(null) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val screenWidth = maxWidth
        val screenHeight = maxHeight
        val iconSize = 32.dp

        // 2. The Map Image
        Image(
            painter = painterResource(Res.drawable.map_image),
            contentDescription = "Map",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        // 3. Show debug message if no data
        if (victims.isEmpty() && hazards.isEmpty() && kits.isEmpty()) {
            Text(
                "No data found. Check your JSON files in composeResources/files/",
                modifier = Modifier.align(Alignment.Center),
                color = Color.Black
            )
        }

        // 4. Place Victim Markers
        victims.forEach { victim ->
            IconButton(
                onClick = { selectedVictim = victim },
                modifier = Modifier.offset(
                    x = (screenWidth * victim.xLoc) - (iconSize / 2),
                    y = (screenHeight * victim.yLoc) - (iconSize / 2)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Victim ${victim.victimID}",
                    tint = getMarkerColor(victim.color),
                    modifier = Modifier.size(iconSize)
                )
            }
        }

        // 5. Place Hazard Markers
        hazards.forEach { hazard ->
            IconButton(
                onClick = { selectedHazard = hazard },
                modifier = Modifier.offset(
                    x = (screenWidth * hazard.xLoc) - (iconSize / 2),
                    y = (screenHeight * hazard.yLoc) - (iconSize / 2)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Hazard ${hazard.hazardID}",
                    tint = getMarkerColor(hazard.color),
                    modifier = Modifier.size(iconSize)
                )
            }
        }

        // 6. Place Kit Markers
        kits.forEach { kit ->
            IconButton(
                onClick = { selectedKit = kit },
                modifier = Modifier.offset(
                    x = (screenWidth * kit.xLoc) - (iconSize / 2),
                    y = (screenHeight * kit.yLoc) - (iconSize / 2)
                )
            ) {
                val icon = if (kit.type == "AED") Icons.Default.FlashOn else Icons.Default.MedicalServices
                Icon(
                    imageVector = icon,
                    contentDescription = "${kit.type} ${kit.kitID}",
                    tint = getMarkerColor(kit.color),
                    modifier = Modifier.size(iconSize)
                )
            }
        }

        // 7. Information Dialogs
        selectedVictim?.let { victim ->
            AlertDialog(
                onDismissRequest = { selectedVictim = null },
                title = { Text("Victim ID: ${victim.victimID}") },
                text = {
                    Column {
                        Text("Status: ${victim.status}")
                        Text("Age: ${victim.ageDemographic}")
                        Text("Last Tagged: ${victim.timesinceTagging} mins ago")
                        Text("Members on Site: ${victim.membersonSite}")
                    }
                },
                confirmButton = {
                    TextButton(onClick = { selectedVictim = null }) {
                        Text("Close")
                    }
                }
            )
        }

        selectedHazard?.let { hazard ->
            AlertDialog(
                onDismissRequest = { selectedHazard = null },
                title = { Text("Hazard ID: ${hazard.hazardID}") },
                text = {
                    Column {
                        Text("Hazard Type: ${hazard.hazardType}")
                    }
                },
                confirmButton = {
                    TextButton(onClick = { selectedHazard = null }) {
                        Text("Close")
                    }
                }
            )
        }

        selectedKit?.let { kit ->
            AlertDialog(
                onDismissRequest = { selectedKit = null },
                title = { Text("${kit.type} ID: ${kit.kitID}") },
                text = {
                    Column {
                        Text("Type: ${kit.type}")
                    }
                },
                confirmButton = {
                    TextButton(onClick = { selectedKit = null }) {
                        Text("Close")
                    }
                }
            )
        }
    }
}

/**
 * Helper to map color strings from JSON to Compose Color objects
 */
private fun getMarkerColor(colorString: String): Color {
    return when (colorString.lowercase()) {
        "red" -> Color.Red
        "green" -> Color.Green
        "yellow" -> Color.Yellow
        "black" -> Color.Black
        "white" -> Color.White
        "grey", "gray" -> Color.Gray
        "brown" -> Color(0xFF8B4513) // Brown color
        else -> Color.Red // Default
    }
}
