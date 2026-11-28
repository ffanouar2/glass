package com.drdisagree.glasslayer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.drdisagree.glasslayer.R
import com.drdisagree.glasslayer.ui.theme.OnInk
import com.drdisagree.glasslayer.ui.theme.OnInkMuted

@Composable
internal fun AppTitle(
    style: TextStyle,
    modifier: Modifier = Modifier,
    centered: Boolean = false
) {
    Row(
        modifier,
        horizontalArrangement = Arrangement.spacedBy(
            6.dp,
            if (centered) Alignment.CenterHorizontally else Alignment.Start
        )
    ) {
        Text(
            stringResource(R.string.app_name),
            style = style,
            color = OnInk,
            textAlign = if (centered) TextAlign.Center else TextAlign.Start,
            modifier = Modifier.weight(1f, fill = false).alignByBaseline()
        )
        Text(
            stringResource(R.string.app_credit),
            style = MaterialTheme.typography.labelSmall,
            fontSize = 10.sp,
            color = OnInkMuted,
            maxLines = 1,
            modifier = Modifier.alignByBaseline()
        )
    }
}
