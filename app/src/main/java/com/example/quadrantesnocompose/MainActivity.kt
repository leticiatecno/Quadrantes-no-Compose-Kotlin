package com.example.quadrantesnocompose

import android.R.attr.bottom
import android.R.attr.fontWeight
import android.R.attr.text
import android.R.id.text2
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quadrantesnocompose.ui.theme.QuadrantesNoComposeTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuadrantesNoComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        titulo1 = stringResource(R.string.quadrante1_text1),
                        titulo2 = stringResource(R.string.quadrante2_titulo2),
                        titulo3 = stringResource(R.string.quadrante3_titulo1),
                        titulo4 = stringResource(R.string.quadrante4_titulo),
                        descricao1 = stringResource(R.string.quadrante1_text2),
                        descricao2 = stringResource(R.string.quadrante2_descricao2),
                        descricao3 = stringResource(R.string.quadrante3_descricao),
                        descricao4 = stringResource(R.string.quadrante4_descricao),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(titulo1: String, titulo2: String, titulo3: String, titulo4: String, descricao1: String, descricao2: String, descricao3: String, descricao4: String, modifier: Modifier = Modifier) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(modifier = Modifier.weight(1f)) {
                Quadrant(
                    backgroundColor = Color(0xFFEADDFF),
                    titulo = titulo1,
                    tituloTextAlign = TextAlign.Center,
                    tituloFontWeight = FontWeight.Bold,
                    descricao = descricao1,
                    descricaoTextAlign = TextAlign.Justify,
                    descricaoFontWeight = FontWeight.Normal,
                    modifier = Modifier.weight(1f)
                )
            Quadrant(
                backgroundColor = Color(0xFFD0BCFF),
                titulo = titulo2,
                tituloTextAlign = TextAlign.Center,
                tituloFontWeight = FontWeight.Bold,
                descricao = descricao2,
                descricaoTextAlign = TextAlign.Justify,
                descricaoFontWeight = FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )


    }

        Row(modifier = Modifier.weight(1f)) {
            Quadrant(
                backgroundColor = Color(0xFFB69DF8),
                titulo = titulo3,
                tituloTextAlign = TextAlign.Center,
                tituloFontWeight = FontWeight.Bold,
                descricao = descricao3,
                descricaoTextAlign = TextAlign.Justify,
                descricaoFontWeight = FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )
            Quadrant(
                backgroundColor = Color(0xFFF6EDFF),
                titulo = titulo4,
                tituloTextAlign = TextAlign.Center,
                tituloFontWeight = FontWeight.Bold,
                descricao = descricao4,
                descricaoTextAlign = TextAlign.Justify,
                descricaoFontWeight = FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )


        }
    }
}

@Composable
fun Quadrant(
    backgroundColor: Color,
    titulo: String,
    tituloTextAlign: TextAlign,
    tituloFontWeight: FontWeight,
    descricao: String,
    descricaoTextAlign: TextAlign,
    descricaoFontWeight: FontWeight,
    modifier: Modifier = Modifier

) {
    Surface(
        color = backgroundColor,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = titulo,
                fontWeight = tituloFontWeight,
                textAlign = tituloTextAlign,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = descricao,
                fontWeight = descricaoFontWeight,
                textAlign = descricaoTextAlign
            )
        }
    }


    }
