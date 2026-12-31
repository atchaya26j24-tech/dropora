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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Note
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dropora.app.model.DropItem
import com.dropora.app.model.DropType
import com.dropora.app.ui.theme.DroporaBackground
import com.dropora.app.ui.theme.DroporaBlue
import com.dropora.app.ui.theme.DroporaBlueDark
import com.dropora.app.ui.theme.DroporaBlueLight
import com.dropora.app.ui.theme.DroporaOrange
import com.dropora.app.ui.theme.DroporaOrangeDark
import com.dropora.app.ui.theme.DroporaOrangeLight
import com.dropora.app.ui.theme.DroporaWhite
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DroporaApp(onOpenProfile: () -> Unit = {}) {
    var nextId by remember { mutableLongStateOf(4L) }
    val drops = remember {
        mutableStateListOf(
            DropItem(
                id = 1L,
                title = "Welcome to Dropora",
                content = "Quickly save notes, links, and file references in one clean space.",
                type = DropType.NOTE,
                timestamp = "Just now"
            ),
            DropItem(
                id = 2L,
                title = "Android Developers",
                content = "https://developer.android.com/compose",
                type = DropType.LINK,
                timestamp = "Today"
            ),
            DropItem(
                id = 3L,
                title = "Project_Spec.pdf",
                content = "Ready for review • 2.4 MB",
                type = DropType.FILE,
                timestamp = "Today"
            )
        )
    }

    var selectedFilter by remember { mutableStateOf<DropType?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    val visibleDrops = if (selectedFilter == null) {
        drops
    } else {
        drops.filter { it.type == selectedFilter }
    }

    Scaffold(
        containerColor = DroporaBackground,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = DroporaOrange,
                contentColor = DroporaWhite,
                shape = RoundedCornerShape(18.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add drop")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            DroporaHeader(
                totalDrops = drops.size,
                noteCount = drops.count { it.type == DropType.NOTE },
                linkCount = drops.count { it.type == DropType.LINK },
                fileCount = drops.count { it.type == DropType.FILE },
                onOpenProfile = onOpenProfile
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    CategoryFilterChip(
                        label = "All",
                        selected = selectedFilter == null,
                        onClick = { selectedFilter = null }
                    )
                }
                items(DropType.entries) { type ->
                    CategoryFilterChip(
                        label = type.label,
                        selected = selectedFilter == type,
                        onClick = {
                            selectedFilter = if (selectedFilter == type) null else type
                        }
                    )
                }
            }

            if (visibleDrops.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(DroporaBlueLight),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Inbox,
                            contentDescription = null,
                            tint = DroporaBlue,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "No drops yet",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Tap the orange + button to add a note, link, or file.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(visibleDrops, key = { it.id }) { item ->
                        DropCard(
                            item = item,
                            onDelete = { drops.remove(item) }
                        )
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddDropDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { title, content, type ->
                val time = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
                drops.add(
                    0,
                    DropItem(
                        id = nextId++,
                        title = title.ifBlank { "${type.label} drop" },
                        content = content,
                        type = type,
                        timestamp = time
                    )
                )
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun DroporaHeader(
    totalDrops: Int,
    noteCount: Int,
    linkCount: Int,
    fileCount: Int,
    onOpenProfile: () -> Unit
) {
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
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Dropora",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = DroporaWhite
                    )
                    Text(
                        text = "Your quick drop workspace",
                        style = MaterialTheme.typography.bodySmall,
                        color = DroporaBlueLight
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = DroporaOrange,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "$totalDrops drops",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = DroporaWhite,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                    Surface(
                        color = DroporaWhite.copy(alpha = 0.2f),
                        shape = CircleShape
                    ) {
                        IconButton(
                            onClick = onOpenProfile,
                            modifier = Modifier.size(38.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Open profile",
                                tint = DroporaWhite,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatPill(label = "Notes", count = noteCount, modifier = Modifier.weight(1f))
                StatPill(label = "Links", count = linkCount, modifier = Modifier.weight(1f))
                StatPill(label = "Files", count = fileCount, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun StatPill(
    label: String,
    count: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = DroporaWhite.copy(alpha = 0.14f),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DroporaWhite
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = DroporaBlueLight
            )
        }
    }
}

@Composable
private fun CategoryFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                text = label,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
            )
        },
        shape = RoundedCornerShape(50),
        colors = FilterChipDefaults.filterChipColors(
            containerColor = DroporaWhite,
            labelColor = DroporaBlueDark,
            selectedContainerColor = DroporaBlue,
            selectedLabelColor = DroporaWhite
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = DroporaBlueLight,
            selectedBorderColor = DroporaBlue
        )
    )
}

@Composable
private fun DropCard(
    item: DropItem,
    onDelete: () -> Unit
) {
    val (icon, badgeBg, badgeTint) = when (item.type) {
        DropType.NOTE -> Triple(Icons.Default.Note, DroporaBlueLight, DroporaBlue)
        DropType.LINK -> Triple(Icons.Default.Link, DroporaOrangeLight, DroporaOrangeDark)
        DropType.FILE -> Triple(Icons.Default.Description, DroporaBlueLight, DroporaBlueDark)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = DroporaWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(badgeBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = item.type.label,
                    tint = badgeTint,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = badgeBg,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = item.type.label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = badgeTint,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = item.timestamp,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = "Delete drop",
                    tint = DroporaOrangeDark
                )
            }
        }
    }
}

@Composable
private fun AddDropDialog(
    onDismiss: () -> Unit,
    onAdd: (title: String, content: String, type: DropType) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf(DropType.NOTE) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DroporaWhite,
        title = {
            Text(
                text = "New Drop",
                fontWeight = FontWeight.Bold,
                color = DroporaBlueDark
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DropType.entries.forEach { type ->
                        CategoryFilterChip(
                            label = type.label,
                            selected = selectedType == type,
                            onClick = { selectedType = type }
                        )
                    }
                }
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("Content or URL") },
                    minLines = 2,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onAdd(title.trim(), content.trim(), selectedType) },
                enabled = content.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DroporaOrange,
                    contentColor = DroporaWhite
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = DroporaBlue)
            }
        }
    )
}
