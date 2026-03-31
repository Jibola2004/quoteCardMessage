package com.example.myquote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat.enableEdgeToEdge
import com.example.myquote.ui.theme.MyQuoteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyQuoteTheme {
                Surface(modifier = Modifier.fillMaxSize().padding(8.dp), color = MaterialTheme.colorScheme.primary ) {
               QuoteMessage(quote="The pursuit of pleasure is the primary goal of the brain.",author="Rev. Christie Bature")}
            }
        }
    }
}


@Composable
fun QuoteMessage(modifier: Modifier= Modifier,quote:String,author:String){
    Column(Modifier.padding(8.dp).fillMaxSize(), verticalArrangement = Arrangement.Center ) {

            Text(text=" --$quote--",
                fontSize = 70.sp,
                lineHeight = 80.sp,
                textAlign = TextAlign.Center,

            )

            Text(
                text = "From $author",
                fontSize = 20.sp,
                lineHeight = 20.sp,
                modifier = Modifier.align(Alignment.End).padding(horizontal = 8.dp)

            )




    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyQuoteTheme {
        QuoteMessage(quote="The pursuit of pleasure is the primary goal of the brain.",author="Rev. Christie Bature")
    }
}