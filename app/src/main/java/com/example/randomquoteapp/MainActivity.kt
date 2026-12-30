package com.example.randomquoteapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class Quote(val text: String, val author: String)

private val quoteList = listOf(
    Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"),
    Quote("Dream big and dare to fail.", "Norman Vaughan"),
    Quote("The future depends on what you do today.", "Mahatma Gandhi"),
    Quote("Stay hungry, stay foolish.", "Steve Jobs"),
    Quote("It always seems impossible until it's done.", "Nelson Mandela"),
    Quote("Great things never come from comfort zones.", "Unknown"),
    Quote("Success is not final, failure is not fatal.", "Winston Churchill"),
    Quote("Do what you can, with what you have.", "Theodore Roosevelt"),
    Quote("Your limitation is only your imagination.", "Unknown"),
    Quote("Make each day your masterpiece.", "John Wooden"),
    Quote("Believe in yourself and all that you are.", "Christian D. Larson"),
    Quote("Small steps every day lead to big results.", "Unknown"),
    Quote("The secret of getting ahead is getting started.", "Mark Twain"),
    Quote("Happiness depends upon ourselves.", "Aristotle"),
    Quote("Act as if what you do makes a difference. It does.", "William James")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { QuoteApp() }
    }
}

@Composable
private fun QuoteApp() {
    var isDarkMode by remember { mutableStateOf(false) }
    var currentQuote by remember { mutableStateOf(quoteList.random()) }
    val context = LocalContext.current

    val red = Color(0xFFE53935)
    val background = if (isDarkMode) Color(0xFF171717) else Color(0xFFFFF7F7)
    val cardBackground = if (isDarkMode) Color(0xFF292929) else Color.White
    val mainText = if (isDarkMode) Color(0xFFF5F5F5) else Color(0xFF222222)
    val secondaryText = if (isDarkMode) Color(0xFFBDBDBD) else Color(0xFF777777)

    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = background) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("PIXERS QUOTE.", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, color = red)
                    TextButton(onClick = { isDarkMode = !isDarkMode }) {
                        Text(
                            if (isDarkMode) "☀ Light mode" else "☾ Dark mode",
                            color = mainText,
                            fontSize = 14.sp
                        )
                    }
                }

                Spacer(Modifier.height(32.dp))
                Text(
                    "Words that\ninspire you.",
                    fontSize = 35.sp,
                    fontWeight = FontWeight.Bold,
                    color = mainText,
                    textAlign = TextAlign.Center,
                    lineHeight = 43.sp
                )
                Spacer(Modifier.height(12.dp))
                Text("A little inspiration for your day", fontSize = 15.sp, color = secondaryText)
                Spacer(Modifier.height(36.dp))

                Card(
                    modifier = Modifier.fillMaxWidth().heightIn(min = 270.dp),
                    shape = RoundedCornerShape(25.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBackground),
                    elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp, vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("“", fontSize = 72.sp, fontWeight = FontWeight.Bold, color = red)
                        Text(
                            currentQuote.text,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = mainText,
                            textAlign = TextAlign.Center,
                            lineHeight = 34.sp
                        )
                        Spacer(Modifier.height(24.dp))
                        Text(
                            "— ${currentQuote.author}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = red,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(Modifier.height(30.dp))
                Button(
                    onClick = {
                        currentQuote = quoteList.filter { it != currentQuote }.random()
                    },
                    modifier = Modifier.fillMaxWidth().height(55.dp),
                    shape = RoundedCornerShape(15.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = red,
                        contentColor = Color.White
                    )
                ) {
                    Text("✦  New Quote", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.height(14.dp))
                OutlinedButton(
                    onClick = {
                        val shareText = "\"${currentQuote.text}\"\n\n— ${currentQuote.author}"
                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, shareText)
                        }
                        context.startActivity(Intent.createChooser(sendIntent, "Share Quote"))
                    },
                    modifier = Modifier.fillMaxWidth().height(55.dp),
                    shape = RoundedCornerShape(15.dp)
                ) {
                    Text(
                        "↗  Share Quote",
                        fontSize = 16.sp,
                        color = if (isDarkMode) Color.White else red
                    )
                }

                Spacer(Modifier.weight(1f))
                Text(
                    "MAKE TODAY COUNT ♥",
                    fontSize = 12.sp,
                    letterSpacing = 2.sp,
                    fontWeight = FontWeight.Bold,
                    color = secondaryText
                )
                Spacer(Modifier.height(10.dp))
            }
        }
    }
}
