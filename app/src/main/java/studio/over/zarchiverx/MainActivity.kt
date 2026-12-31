package studio.over.zarchiverx

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.documentfile.provider.DocumentFile
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeController

class MainActivity : ComponentActivity() {
    private var selectedTree by mutableStateOf<Uri?>(null)
    private val picker = registerForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) {
            contentResolver.takePersistableUriPermission(
                uri, Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            )
            selectedTree = uri
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val theme = remember { ThemeController(ColorSchemeMode.System) }
            MiuixTheme(controller = theme) {
                BrowserScreen(selectedTree, chooseFolder = { picker.launch(null) })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BrowserScreen(selectedTree: Uri?, chooseFolder: () -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var search by remember { mutableStateOf("") }
    val folder = selectedTree?.let { DocumentFile.fromTreeUri(context, it) }
    val files = remember(selectedTree, search) {
        folder?.listFiles()?.filter { (it.name ?: "").contains(search, ignoreCase = true) }
            ?.sortedWith(compareByDescending<DocumentFile> { it.isDirectory }.thenBy { it.name?.lowercase() })
            ?: emptyList()
    }
    MaterialTheme {
        Scaffold(
            topBar = { TopAppBar(title = { Text("ZArchiver X") }) },
            floatingActionButton = {
                FloatingActionButton(onClick = chooseFolder) {
                    Icon(Icons.Default.FolderOpen, contentDescription = "Choose folder")
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text("OVERSTUDIO / FILE MANAGER", style = MaterialTheme.typography.labelSmall)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = search, onValueChange = { search = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Search files") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    singleLine = true
                )
                Spacer(Modifier.height(12.dp))
                Text(folder?.name ?: "No folder selected")
                if (selectedTree == null) {
                    Text("Tap the folder button to grant access to a storage location.")
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(files, key = { it.uri.toString() }) { item ->
                            ListItem(
                                headlineContent = { Text(item.name ?: "Unnamed") },
                                supportingContent = { Text(if (item.isDirectory) "Folder" else "${item.length()} bytes") },
                                leadingContent = { Icon(Icons.Default.Folder, null) },
                                modifier = Modifier.clickable { /* Nested navigation is next milestone. */ }
                            )
                        }
                    }
                }
            }
        }
    }
}
