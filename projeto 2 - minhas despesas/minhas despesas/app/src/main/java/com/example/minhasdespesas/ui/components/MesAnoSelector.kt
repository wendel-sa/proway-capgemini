package com.example.minhasdespesas.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import java.text.DateFormatSymbols
import java.util.Locale

@Composable
fun MesAnoSelector(
    mes: Int,
    ano: Int,
    onMesAnoChange: (Int, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val nomeMes = DateFormatSymbols(Locale.forLanguageTag("pt-BR")).months[mes - 1]
        .replaceFirstChar { it.uppercaseChar() }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = {
            if (mes == 1) onMesAnoChange(12, ano - 1)
            else onMesAnoChange(mes - 1, ano)
        }) {
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Mês anterior")
        }

        Text(
            text = "$nomeMes $ano",
            style = MaterialTheme.typography.titleMedium
        )

        IconButton(onClick = {
            if (mes == 12) onMesAnoChange(1, ano + 1)
            else onMesAnoChange(mes + 1, ano)
        }) {
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Próximo mês")
        }
    }
}
