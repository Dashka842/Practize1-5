package com.samsungeducation.module2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.samsungeducation.module2.ui.theme.Practize15Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practize15Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column {
                        MyButton()
                        Hello(
                            name = "World",
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MyButton(){
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.LightGray,
            contentColor = Color.Black
        )
    ) {
        Text(text = "Нажми на меня")
    }
}

@Composable
fun Hello(name: String?, modifier: Modifier = Modifier) {
    Text(
        text = if (name != null) "Hello $name!" else "Имя не задано",
        modifier = modifier
    )
}

@Preview(
    name = "portrait",
    device = "spec:orientation=portrait,width=411dp,height=891dp",
    showBackground = true,
    showSystemUi = true)
@Preview(
    name = "landscape",
    device = "spec:orientation=landscape,width=411dp,height=891dp",
    showBackground = true,
    showSystemUi = true)
@Preview(
    name = "round",
    device = "spec:width=200dp,height=200dp,dpi=320,isRound=true",
    showBackground = true,
    backgroundColor = 0xFFFFEB3B,
    showSystemUi = true)
@Composable
fun HelloPreview() {
    Practize15Theme {
        Column {
            Surface(color = Color.Green) {
                Text(
                    text = stringResource(R.string.str1),
                    color = Color.Black,
                    fontSize = 24.sp,
                    textDecoration = TextDecoration.Underline,
                    style = TextStyle(
                        textIndent = TextIndent(firstLine = 48.sp)
                    )
                )
            }
            Hello("World")
            Text(
                text = stringResource(R.string.str1),
                color = Color.Green,
                fontSize = 16.sp,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(R.string.str1),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}