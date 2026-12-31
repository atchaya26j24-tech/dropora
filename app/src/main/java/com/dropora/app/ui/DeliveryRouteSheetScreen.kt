package com.dropora.app.ui

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dropora.app.ui.theme.DroporaBackground
import com.dropora.app.ui.theme.DroporaBlue
import com.dropora.app.ui.theme.DroporaBlueDark
import com.dropora.app.ui.theme.DroporaBlueLight
import com.dropora.app.ui.theme.DroporaOrange
import com.dropora.app.ui.theme.DroporaOrangeDark
import com.dropora.app.ui.theme.DroporaOrangeLight
import com.dropora.app.ui.theme.DroporaWhite

private data class DeliverySheetStop(
    val id: Int,
    val recipient: String,
    val address: String,
    val coords: String,
    val items: String,
    val eta: String,
    val delivered: Boolean = false
)

@Composable
fun DeliveryRouteSheetScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val stops = remember {
        mutableStateListOf(
            DeliverySheetStop(1, "Central Relief Depot", "Hub Departure", "11.0168,76.9558", "Loading 60 relief packs", "09:00 AM", true),
            DeliverySheetStop(2, "Ward 4 Food Point", "North Street, Ward 4", "11.0285,76.9682", "30 Rice & Grain Packs", "09:25 AM", false),
            DeliverySheetStop(3, "Gandhi Nagar Shelter", "Gandhi Nagar Main Rd", "11.0092,76.9410", "20 Water Cans", "09:50 AM", false),
            DeliverySheetStop(4, "East Colony Clinic", "East Colony, Block B", "11.0221,76.9794", "10 First-Aid Kits", "10:15 AM", false)
        )
    }

    val deliveredCount = stops.count { it.delivered }
    val progress = if (stops.isEmpty()) 0f else deliveredCount.toFloat() / stops.size.toFloat()

    fun openRouteInMaps() {
        val origin = Uri.encode(stops.first().coords)
        val dest = Uri.encode(stops.last().coords)
        val waypoints = if (stops.size > 2) {
            stops.subList(1, stops.size - 1)
                .joinToString("|") { it.coords }
                .let { "&waypoints=${Uri.encode(it)}" }
        } else ""
        val url = "https://www.google.com/maps/dir/?api=1&origin=$origin&destination=$dest$waypoints&travelmode=driving"
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DroporaBackground)
            .navigationBarsPadding()
    ) {
        // Blue gradient header with live progress
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(DroporaBlueDark, DroporaBlue)
                    )
                )
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 20.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = DroporaWhite
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Delivery Route Sheet",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = DroporaWhite
                        )
                        Text(
                            text = "$deliveredCount of ${stops.size} stops completed",
                            style = MaterialTheme.typography.bodySmall,
                            color = DroporaBlueLight
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                        .padding(horizontal = 4.dp),
                    color = DroporaOrange,
                    trackColor = DroporaWhite.copy(alpha = 0.25f)
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(stops, key = { _, s -> s.id }) { index, stop ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = DroporaWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = if (stop.delivered) DroporaBlue else DroporaOrange,
                                shape = CircleShape,
                                modifier = Modifier.size(34.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    if (stop.delivered) {
                                        Icon(
                                            Icons.Default.CheckCircle,
                                            contentDescription = null,
                                            tint = DroporaWhite,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    } else {
                                        Text(
                                            text = "${index + 1}",
                                            color = DroporaWhite,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stop.recipient,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.Schedule,
                                        contentDescription = null,
                                        tint = DroporaBlue,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "ETA ${stop.eta}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Surface(
                                color = if (stop.delivered) DroporaBlueLight else DroporaOrangeLight,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = if (stop.delivered) "Done" else "Pending",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (stop.delivered) DroporaBlueDark else DroporaOrangeDark,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = DroporaBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = stop.address,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Inventory2,
                                contentDescription = null,
                                tint = DroporaOrangeDark,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = stop.items,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = DroporaBlueDark
                            )
                        }

                        Button(
                            onClick = {
                                stops[index] = stop.copy(delivered = !stop.delivered)
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (stop.delivered) DroporaBlue else DroporaOrange,
                                contentColor = DroporaWhite
                            )
                        ) {
                            Text(
                                text = if (stop.delivered) "Mark Pending" else "Mark Delivered",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val file = generateRouteSheetPdf(context, stops)
                            if (file != null) {
                                Toast.makeText(
                                    context,
                                    "PDF saved: ${file.name}",
                                    Toast.LENGTH_LONG
                                ).show()
                            } else {
                                Toast.makeText(
                                    context,
                                    "Failed to create PDF",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Download,
                            contentDescription = null,
                            tint = DroporaBlue,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Download PDF", color = DroporaBlue, fontWeight = FontWeight.SemiBold)
                    }

                    OutlinedButton(
                        onClick = {
                            val file = generateRouteSheetPdf(context, stops)
                            if (file != null) {
                                shareRouteSheetPdf(context, file)
                            } else {
                                Toast.makeText(
                                    context,
                                    "Failed to share PDF",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = null,
                            tint = DroporaOrangeDark,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Share PDF", color = DroporaOrangeDark, fontWeight = FontWeight.SemiBold)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = { openRouteInMaps() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DroporaOrange,
                        contentColor = DroporaWhite
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Directions,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Open Route Sheet in Maps",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

private fun generateRouteSheetPdf(
    context: Context,
    stops: List<DeliverySheetStop>
): File? {
    return try {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)
        val canvas = page.canvas

        val headerPaint = Paint().apply {
            color = Color.parseColor("#1565C0")
        }
        val titlePaint = Paint().apply {
            color = Color.WHITE
            textSize = 22f
            isFakeBoldText = true
        }
        val subtitlePaint = Paint().apply {
            color = Color.parseColor("#E3F2FD")
            textSize = 12f
        }
        val headingPaint = Paint().apply {
            color = Color.parseColor("#0D47A1")
            textSize = 14f
            isFakeBoldText = true
        }
        val bodyPaint = Paint().apply {
            color = Color.parseColor("#0F172A")
            textSize = 12f
        }
        val accentPaint = Paint().apply {
            color = Color.parseColor("#F97316")
            textSize = 11f
            isFakeBoldText = true
        }

        // Header banner
        canvas.drawRect(0f, 0f, 595f, 96f, headerPaint)
        canvas.drawText("Dropora — Relief Delivery Route Sheet", 32f, 48f, titlePaint)
        val completed = stops.count { it.delivered }
        canvas.drawText(
            "Total Stops: ${stops.size}  |  Completed: $completed",
            32f,
            74f,
            subtitlePaint
        )

        var y = 136f
        stops.forEachIndexed { index, stop ->
            val statusText = if (stop.delivered) "DELIVERED" else "PENDING"
            canvas.drawText("${index + 1}. ${stop.recipient}", 32f, y, headingPaint)
            canvas.drawText(statusText, 480f, y, accentPaint)
            y += 18f
            canvas.drawText("Address: ${stop.address}", 48f, y, bodyPaint)
            y += 16f
            canvas.drawText("Items: ${stop.items}  |  ETA: ${stop.eta}", 48f, y, bodyPaint)
            y += 28f
        }

        pdfDocument.finishPage(page)

        val dir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) ?: context.cacheDir
        if (!dir.exists()) dir.mkdirs()
        val file = File(dir, "dropora_route_sheet.pdf")
        FileOutputStream(file).use { out ->
            pdfDocument.writeTo(out)
        }
        pdfDocument.close()
        file
    } catch (_: Exception) {
        null
    }
}

private fun shareRouteSheetPdf(context: Context, file: File) {
    val uri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        file
    )
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "application/pdf"
        putExtra(Intent.EXTRA_STREAM, uri)
        putExtra(Intent.EXTRA_SUBJECT, "Dropora Delivery Route Sheet")
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(shareIntent, "Share Route Sheet PDF"))
}
