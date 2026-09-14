import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import dev.anmitali.primercompose.PrimerAppearance
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerButtonVariant
import dev.anmitali.primercompose.component.PrimerCard

private data class Note(val title: String, val timestamp: String, val body: String)

private val sampleNotes = listOf(
    Note("Grocery list", "Today, 09:14", "Milk, eggs, coffee, bread."),
    Note(
        "Sprint retro notes",
        "Yesterday, 17:40",
        "Ship the token layer first, components after. Keep the disclaimer out of code comments.",
    ),
    Note("Reading list", "Sep 12, 21:03", "Primer design tokens spec, Compose Multiplatform docs."),
)

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Primer Compose sample") {
        App()
    }
}

@Composable
private fun App() {
    var isDark by remember { mutableStateOf(false) }
    PrimerTheme(appearance = if (isDark) PrimerAppearance.Dark else PrimerAppearance.Light) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PrimerTheme.colorScheme.bgColorDefault),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(PrimerTheme.spacing.stack.padding.normal),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                BasicText(
                    text = "Notes",
                    style = PrimerTheme.typography.title.medium.copy(color = PrimerTheme.colorScheme.fgColorDefault),
                )
                PrimerButton(
                    onClick = { isDark = !isDark },
                    text = if (isDark) "Light theme" else "Dark theme",
                )
            }
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    horizontal = PrimerTheme.spacing.stack.padding.normal,
                    vertical = PrimerTheme.spacing.stack.gap.condensed,
                ),
                verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal),
            ) {
                items(sampleNotes) { note -> NoteCard(note) }
            }
        }
    }
}

@Composable
private fun NoteCard(note: Note) {
    PrimerCard(modifier = Modifier.fillMaxWidth()) {
        BasicText(
            text = note.title,
            style = PrimerTheme.typography.title.small.copy(color = PrimerTheme.colorScheme.fgColorDefault),
        )
        BasicText(
            text = note.timestamp,
            style = PrimerTheme.typography.caption.copy(color = PrimerTheme.colorScheme.fgColorMuted),
        )
        BasicText(
            text = note.body,
            style = PrimerTheme.typography.body.medium.copy(color = PrimerTheme.colorScheme.fgColorDefault),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm)) {
            PrimerButton(onClick = {}, text = "Open", variant = PrimerButtonVariant.Default)
            PrimerButton(onClick = {}, text = "Delete", variant = PrimerButtonVariant.Danger)
        }
    }
}
