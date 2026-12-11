package dev.anmitali.primercompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import dev.anmitali.primercompose.PrimerTheme

data class PrimerNavItem(
    val title: String,
    val icon: ImageVector,
    val count: Int? = null,
)

@Composable
fun PrimerUnderlineNav(
    items: List<PrimerNavItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
    ) {
        items.forEachIndexed { index, item ->
            PrimerUnderlineNavTab(item, selected = index == selectedIndex, onClick = { onSelect(index) })
        }
    }
}

@Composable
private fun PrimerUnderlineNavTab(item: PrimerNavItem, selected: Boolean, onClick: () -> Unit) {
    val scheme = PrimerTheme.colorScheme
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isFocused by interactionSource.collectIsFocusedAsState()
    val textStyle = PrimerTheme.typography.body.medium

    Column(
        modifier = Modifier
            .width(IntrinsicSize.Max)
            .selectable(
                selected = selected,
                interactionSource = interactionSource,
                indication = null,
                role = Role.Tab,
                onClick = onClick,
            ),
    ) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(PrimerTheme.radius.default))
                .background(if (isHovered || isFocused) scheme.bgColorNeutralMuted else Color.Transparent)
                .padding(horizontal = PrimerTheme.spacing.space.sm, vertical = PrimerTheme.spacing.space.sm),
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PrimerIcon(item.icon, contentDescription = null)
            BasicText(
                text = item.title,
                style = textStyle.copy(
                    color = scheme.fgColorDefault,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                ),
                softWrap = false,
            )
            if (item.count != null) PrimerCounter(item.count)
        }
        Box(
            modifier = Modifier
                .padding(top = PrimerTheme.spacing.space.xs)
                .fillMaxWidth()
                .height(PrimerTheme.borderWidth.thick)
                .background(if (selected) scheme.underlineNavBorderColorActive else Color.Transparent),
        )
    }
}
