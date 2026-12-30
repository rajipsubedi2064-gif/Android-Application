package com.example.myapplication.view

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.model.UserModel
import com.example.myapplication.repository.UserRepo
import com.example.myapplication.repository.UserRepoImpl
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.UserViewModel

class RegistterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                RegisterBody()
            }
        }
    }
}

@Composable
fun RegisterBody() {
    val context = LocalContext.current
    val activity = context as? Activity
    var userName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    val isPreview = LocalInspectionMode.current
    val userViewModel = remember {
        UserViewModel(
            if (isPreview) {
                object : UserRepo {
                    override fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {}
                    override fun register(email: String, password: String, callback: (Boolean, String, String?) -> Unit) {}
                    override fun logout(callback: (Boolean, String) -> Unit) {}
                    override fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {}
                    override fun addUserToDatabase(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {}
                    override fun getUserById(id: String, callback: (Boolean, String, UserModel?) -> Unit) {}
                    override fun getAllUser(callback: (Boolean, String, List<UserModel>?) -> Unit) {}
                    override fun editProfile(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {}
                    override fun deleteUser(id: String, callback: (Boolean, String) -> Unit) {}
                    override fun getCurrentUser(): String? = null
                }
            } else {
                UserRepoImpl()
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.heightIn(40.dp))
        Text(
            text = "Sign Up",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Blue
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "It was popularised in the 1960s with the release of\nLetraset sheets containing Lorem Ipsum.",
            fontSize = 12.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SocialMediaCard(
                label = "Facebook",
                image = R.drawable.facebook,
                modifier = Modifier.weight(1f)
            )
            SocialMediaCard(
                label = "Google",
                image = R.drawable.google,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                thickness = 2.dp,
                color = Color(0xFFE2E8F0)
            )
            Text(
                text = "  Or  ",
                color = Color.Gray,
                fontSize = 12.sp
            )
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                thickness = 2.dp,
                color = Color(0xFFE2E8F0)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        TextFields(
            value = userName,
            onValueChange = { name -> userName = name },
            label = "Username",
            placeholder = "Enter your username"
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextFields(
            value = email,
            onValueChange = { mail -> email = mail },
            label = "Email",
            placeholder = "Enter your email"
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextFields(
            value = password,
            onValueChange = { pass -> password = pass },
            label = "Password",
            placeholder = "Enter your password"
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextFields(
            value = confirmPassword,
            onValueChange = { confirmPass -> confirmPassword = confirmPass },
            label = "Confirm Password",
            placeholder = "Re-enter your password"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (email.isNotBlank() && password.isNotBlank()) {
                    userViewModel.register(email, password) { success, message, userId ->
                        if (success && userId != null) {
                            val model = UserModel(
                                id = userId,
                                name = userName,
                                email = email,
                                password = password
                            )
                            userViewModel.addUserToDatabase(userId, model) { dbSuccess, dbMessage ->
                                Toast.makeText(context, dbMessage, Toast.LENGTH_SHORT).show()
                                if (dbSuccess) {
                                    activity?.finish()
                                }
                            }
                        } else {
                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
        ) {
            Text(
                text = "Sign Up",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already have an account? ",
                color = Color.Gray,
                fontSize = 13.sp
            )
            Text(
                text = "Sign In",
                color = Color.Blue,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                modifier = Modifier.clickable {
                    val intent = Intent(context, LoginActivity::class.java)
                    context.startActivity(intent)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistterActivityPreview() {
    MyApplicationTheme {
        RegisterBody()
    }
}
