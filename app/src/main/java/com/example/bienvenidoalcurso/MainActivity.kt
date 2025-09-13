package com.example.componentescompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                LazyColumnExample()
            }
        }
    }
}


@Composable
fun LazyColumnExample() {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(20) { index ->
            Text(text = "Item #$index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyColumn() = LazyColumnExample()

@Composable
fun LazyRowExample() {
    LazyRow(modifier = Modifier.fillMaxWidth()) {
        items(20) { index ->
            Text(text = "Item #$index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyRow() = LazyRowExample()

@Composable
fun GridExample() {
    val itemsList = (1..20).toList()
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(itemsList) { item ->
            Surface(
                modifier = Modifier
                    .padding(4.dp)
                    .size(100.dp),
                color = Color.LightGray,
                shape = MaterialTheme.shapes.medium
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = "Item $item")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGrid() = GridExample()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldExample() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Scaffold Example") })
        },
        content = { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                Text("Contenido dentro de Scaffold", modifier = Modifier.padding(16.dp))
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewScaffold() = ScaffoldExample()

@Composable
fun SurfaceExample() {
    Surface(
        modifier = Modifier.size(150.dp),
        color = Color.Cyan,
        shadowElevation = 8.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text("Surface", modifier = Modifier.padding(16.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSurface() = SurfaceExample()

@Composable
fun ChipExample() {
    Surface(
        modifier = Modifier.padding(8.dp),
        color = Color.LightGray,
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = "Chip Example",
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewChip() = ChipExample()

// -------- CONTROLES ---------

@Composable
fun AlertDialogExample(showDialog: Boolean, onDismiss: () -> Unit) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Dialog Title") },
            text = { Text("This is an alert dialog.") },
            confirmButton = {
                Button(onClick = onDismiss) { Text("OK") }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertDialog() {
    var show by remember { mutableStateOf(true) }
    AlertDialogExample(showDialog = show, onDismiss = { show = false })
}

@Composable
fun CardExample() {
    Card(
        modifier = Modifier.padding(16.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Text("This is a card", modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCard() = CardExample()

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(false) }
    Checkbox(
        checked = checked,
        onCheckedChange = { checked = it }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewCheckbox() = CheckboxExample()

@Composable
fun FloatingActionButtonExample(onClick: () -> Unit) {
    FloatingActionButton(onClick = onClick) {
        Icon(Icons.Filled.Favorite, contentDescription = "Favorite")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFloatingActionButton() = FloatingActionButtonExample(onClick = {})

@Composable
fun IconExample() {
    Icon(
        imageVector = Icons.Filled.Favorite,
        contentDescription = "Favorite Icon",
        modifier = Modifier.size(48.dp),
        tint = MaterialTheme.colorScheme.primary
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewIcon() = IconExample()

@Composable
fun ProgressBarExample() {
    LinearProgressIndicator(progress = 0.5f, modifier = Modifier.fillMaxWidth())
}

@Preview(showBackground = true)
@Composable
fun PreviewProgressBar() = ProgressBarExample()

@Composable
fun RadioButtonExample() {
    var selected by remember { mutableStateOf(false) }
    RadioButton(
        selected = selected,
        onClick = { selected = !selected }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewRadioButton() = RadioButtonExample()

@Composable
fun SliderExample() {
    var sliderPosition by remember { mutableStateOf(0f) }
    Slider(value = sliderPosition, onValueChange = { sliderPosition = it })
}

@Preview(showBackground = true)
@Composable
fun PreviewSlider() = SliderExample()

@Composable
fun SwitchExample() {
    var switched by remember { mutableStateOf(false) }
    Switch(checked = switched, onCheckedChange = { switched = it })
}

@Preview(showBackground = true)
@Composable
fun PreviewSwitch() = SwitchExample()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarExample() {
    TopAppBar(title = { Text("TopAppBar Example") })
}

@Preview(showBackground = true)
@Composable
fun PreviewTopAppBar() = TopAppBarExample()

@Composable
fun BottomNavigationExample(selectedIndex: Int, onSelect: (Int) -> Unit) {
    NavigationBar {
        NavigationBarItem(
            selected = selectedIndex == 0,
            onClick = { onSelect(0) },
            label = { Text("Home") },
            icon = { Icon(Icons.Filled.Favorite, contentDescription = "Home") }
        )
        NavigationBarItem(
            selected = selectedIndex == 1,
            onClick = { onSelect(1) },
            label = { Text("Profile") },
            icon = { Icon(Icons.Filled.Favorite, contentDescription = "Profile") }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBottomNavigation() {
    var selected by remember { mutableStateOf(0) }
    BottomNavigationExample(selectedIndex = selected, onSelect = { selected = it })
}

@Composable
fun DialogExample(showDialog: Boolean, onDismiss: () -> Unit) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Dialog") },
            text = { Text("This is a simple dialog.") },
            confirmButton = {
                Button(onClick = onDismiss) { Text("OK") }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDialog() {
    var show by remember { mutableStateOf(true) }
    DialogExample(showDialog = show, onDismiss = { show = false })
}

@Composable
fun DividerExample() {
    Divider(color = MaterialTheme.colorScheme.primary, thickness = 2.dp)
}

@Preview(showBackground = true)
@Composable
fun PreviewDivider() = DividerExample()

@Composable
fun DropDownMenuExample() {
    var expanded by remember { mutableStateOf(false) }
    Box {
        Button(onClick = { expanded = true }) {
            Text("Show Menu")
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { Text("Option 1") },
                onClick = { expanded = false }
            )
            DropdownMenuItem(
                text = { Text("Option 2") },
                onClick = { expanded = false }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDropDownMenu() = DropDownMenuExample()

@Composable
fun NavigationRailExample(selectedIndex: Int, onSelect: (Int) -> Unit) {
    NavigationRail {
        NavigationRailItem(
            selected = selectedIndex == 0,
            onClick = { onSelect(0) },
            icon = { Icon(Icons.Filled.Favorite, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationRailItem(
            selected = selectedIndex == 1,
            onClick = { onSelect(1) },
            icon = { Icon(Icons.Filled.Favorite, contentDescription = "Profile") },
            label = { Text("Profile") }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNavigationRail() {
    var selected by remember { mutableStateOf(0) }
    NavigationRailExample(selectedIndex = selected, onSelect = { selected = it })
}

@Composable
fun OutlinedTextFieldExample() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Outlined TextField") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewOutlinedTextField() = OutlinedTextFieldExample()