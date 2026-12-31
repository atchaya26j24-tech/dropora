package com.dropora.app.ui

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dropora.app.model.ReliefRequest
import com.dropora.app.model.RequestStatus
import com.dropora.app.ui.theme.DroporaBackground
import com.dropora.app.ui.theme.DroporaBlue
import com.dropora.app.ui.theme.DroporaBlueDark
import com.dropora.app.ui.theme.DroporaBlueLight
import com.dropora.app.ui.theme.DroporaOrange
import com.dropora.app.ui.theme.DroporaOrangeDark
import com.dropora.app.ui.theme.DroporaOrangeLight
import com.dropora.app.ui.theme.DroporaWhite

@Composable
fun ReliefManagementScreen(
    onBack: () -> Unit
) {
    val requests = remember {
        mutableStateListOf(
            ReliefRequest(
                id = 1L,
                requesterName = "Ananya R.",
                phone = "+91 98450 11223",
                location = "Ward 4, North Street",
                category = "Food",
                urgency = "High",
                details = "Food packets needed for 12 families.",
                status = RequestStatus.PENDING
            ),
            ReliefRequest(
                id = 2L,
                requesterName = "Karthik M.",
                phone = "+91 97890 44556",
                location = "Gandhi Nagar Shelter",
                category = "Water",
                urgency = "Medium",
                details = "Drinking water cans required urgently.",
                status = RequestStatus.IN_PROGRESS
            ),
            ReliefRequest(
                id = 3L,
                requesterName = "Priya S.",
                phone = "+91 99440 77889",
                location = "East Colony Clinic",
                category = "Medical",
                urgency = "High",
                details = "First-aid kits and basic medicines delivered.",
                status = RequestStatus.COMPLETED
            )
        )
    }

    var selectedStatus by remember { mutableStateOf<RequestStatus?>(null) }

    val filteredRequests = if (selectedStatus == null) {
        requests
    } else {
        requests.filter { it.status == selectedStatus }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DroporaBackground)
            .navigationBarsPadding()
    ) {
        // Blue gradient header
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
                        text = "Manage Requests",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = DroporaWhite
                    )
                    Text(
                        text = "${requests.size} total relief requests",
                        style = MaterialTheme.typography.bodySmall,
                        color = DroporaBlueLight
                    )
                }
                Surface(
                    color = DroporaOrange,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "${requests.count { it.status == RequestStatus.PENDING }} pending",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = DroporaWhite,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        // Status filter chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = selectedStatus == null,
                    onClick = { selectedStatus = null },
                    label = { Text("All") },
                    shape = RoundedCornerShape(50),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = DroporaWhite,
                        labelColor = DroporaBlueDark,
                        selectedContainerColor = DroporaBlue,
                        selectedLabelColor = DroporaWhite
                    )
                )
            }
            items(RequestStatus.entries) { status ->
                FilterChip(
                    selected = selectedStatus == status,
                    onClick = {
                        selectedStatus = if (selectedStatus == status) null else status
                    },
                    label = { Text(status.label) },
                    shape = RoundedCornerShape(50),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = DroporaWhite,
                        labelColor = DroporaBlueDark,
                        selectedContainerColor = DroporaBlue,
                        selectedLabelColor = DroporaWhite
                    )
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredRequests, key = { it.id }) { req ->
                val (nextStatus, actionLabel) = when (req.status) {
                    RequestStatus.PENDING -> RequestStatus.IN_PROGRESS to "Start"
                    RequestStatus.IN_PROGRESS -> RequestStatus.COMPLETED to "Complete"
                    RequestStatus.COMPLETED -> RequestStatus.PENDING to "Reopen"
                }

                ReliefRequestCard(
                    request = req,
                    actionLabel = actionLabel,
                    onAdvanceStatus = {
                        val idx = requests.indexOf(req)
                        if (idx >= 0) {
                            requests[idx] = req.copy(status = nextStatus)
                        }
                    },
                    onDelete = { requests.remove(req) }
                )
            }
        }
    }
}

@Composable
private fun ReliefRequestCard(
    request: ReliefRequest,
    actionLabel: String,
    onAdvanceStatus: () -> Unit,
    onDelete: () -> Unit
) {
    val statusBg = when (request.status) {
        RequestStatus.PENDING -> DroporaOrangeLight
        RequestStatus.IN_PROGRESS -> DroporaBlueLight
        RequestStatus.COMPLETED -> DroporaBlueLight
    }
    val statusTint = when (request.status) {
        RequestStatus.PENDING -> DroporaOrangeDark
        RequestStatus.IN_PROGRESS -> DroporaBlue
        RequestStatus.COMPLETED -> DroporaBlueDark
    }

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
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = request.requesterName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Surface(
                    color = statusBg,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = request.status.label,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = statusTint,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(color = DroporaBlueLight, shape = RoundedCornerShape(50)) {
                    Text(
                        text = request.category,
                        style = MaterialTheme.typography.labelSmall,
                        color = DroporaBlueDark,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                }
                Surface(color = DroporaOrangeLight, shape = RoundedCornerShape(50)) {
                    Text(
                        text = "${request.urgency} urgency",
                        style = MaterialTheme.typography.labelSmall,
                        color = DroporaOrangeDark,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                }
            }

            Text(
                text = request.details,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = DroporaBlue,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = request.location,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = null,
                    tint = DroporaBlue,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = request.phone,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onAdvanceStatus,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DroporaOrange,
                        contentColor = DroporaWhite
                    )
                ) {
                    Text(actionLabel, fontWeight = FontWeight.Bold)
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Delete request",
                        tint = DroporaOrangeDark
                    )
                }
            }
        }
    }
}
