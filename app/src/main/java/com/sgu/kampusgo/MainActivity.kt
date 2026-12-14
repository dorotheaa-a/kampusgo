package com.sgu.kampusgo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.sgu.kampusgo.ui.theme.KampusGoTheme
import android.content.Intent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    private var openNotes by mutableIntStateOf(0)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (intent.getStringExtra("open") == "notes") openNotes += 1
        setContent {
            KampusGoTheme {
                KampusApp(openNotes = openNotes)
            }
        }
    }
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (intent.getStringExtra("open") == "notes") openNotes += 1
    }
}
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
////        val activity = this
//        setContent {
//            KampusGoTheme {
//                KampusApp()
//                // Holds the typed text while this screen is open. A redraw keeps it. Rotation still runs onCreate again.
//               // var name by remember { mutableStateOf("") }
//               // var studentNum by remember {mutableStateOf("")}
////                var showEmpty by remember { mutableStateOf(false) }
////                val events = if (showEmpty) emptyList() else sampleEvents
////                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
////                    Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
////                        EventList(
////                            events = events,
////                            onEventClick = { id ->
////                                val intent = Intent(activity, EventDetailActivity::class.java)
////                                intent.putExtra("id", id)
////                                activity.startActivity(intent)
////                            },
////                            modifier = Modifier.weight(1f),
////                        )
////                        Button(onClick = { showEmpty = !showEmpty }) {
////                            Text(if (showEmpty) "Show events" else "Show empty")
////                        }
////                        Button(onClick = {
////                            activity.startActivity(Intent(activity, ProfileXmlActivity::class.java))
////                        }) {
////                            Text("XML form")
////                        }
////                    }
////                }
////                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
////                    Column(
////                        modifier = Modifier
////                            .padding(innerPadding)
////                            .verticalScroll(rememberScrollState())
////                    ) {
////                        ProfileForm(modifier = Modifier.padding(24.dp))
////                        Button(onClick = {
////                            activity.startActivity(Intent(activity, ProfileXmlActivity::class.java))
////                        }) {
////                            Text("XML form")
////                        }
////                    }
////                }
////                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
////                    Column(
////                        modifier = Modifier
////                            .padding(innerPadding)
////                            .padding(24.dp)
////                    ) {
////                        Text(text = "KampusGo")
////                        // Screen 1 input. "name" here is the text, not the Intent
////                        OutlinedTextField(
////                            value = name,
////                            onValueChange = { name = it },
////                            label = { Text("Your name") }
////                        )
////                        OutlinedTextField(
////                            value = studentNum,
////                            onValueChange = { studentNum = it },
////                            label = { Text("Your student number") }
////                        )
////                        Button(onClick = {
////                            // Explicit Intent: open ProfileActivity, which is our own screen.
////                            val intent = Intent(activity, ProfileActivity::class.java)
////                            // Attach the typed name under the label "name". Screen 2 reads that same label.
////                            intent.putExtra("name", name)
////                            intent.putExtra("studentNum", studentNum)
////                            // Ask Android to create screen 2 and show it.
////                            activity.startActivity(intent)
////                        }) {
////                            Text("Open profile")
////                        }
////                        Button(onClick = {
////                            // Explicit Intent. This opens the XML activity, not ProfileActivity.
////                            val intent = Intent(activity, ProfileXmlActivity::class.java)
////                            activity.startActivity(intent)
////                        }) {
////                            Text("XML form")
////                        }
////                    }
////                }
//            }
//        }
//    }

    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        KampusGoTheme {
            Greeting("Abigail")
        }
    }
