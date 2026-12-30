package com.example.myapplication.view

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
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

class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                LoginBody()
            }
        }
    }
}



@Composable
fun LoginBody() {

    val context = LocalContext.current
    val sharedPreference = context.getSharedPreferences("User", Context.MODE_PRIVATE)

    var email by remember {
        mutableStateOf(sharedPreference.getString("email", "") ?: "")
    }

    var password by remember {
        mutableStateOf(sharedPreference.getString("password", "") ?: "")
    }

    var rememberMe by remember {
        mutableStateOf(!sharedPreference.getString("email", "").isNullOrEmpty())
    }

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

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.heightIn(60.dp))

        Text(
            text = "Sign In",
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

        Spacer(modifier = Modifier.height(28.dp))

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

        // Email Field
        TextFields(
            value = email,
            onValueChange = { text ->
                email = text
            },
            label = "Email",
            placeholder = "Enter your email",
            modifier = Modifier.fillMaxWidth().testTag("email")
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Password Field
        TextFields(
            value = password,
            onValueChange = { pass ->
                password = pass
            },
            label = "Password",
            placeholder = "Enter your password",
            modifier = Modifier.fillMaxWidth().testTag("password")
        )

        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = rememberMe,
                    onCheckedChange = { rememberMe = it }
                )
                Text(
                    text = "Remember Me",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Text(
                text = "Forgot Password?",
                color = Color.Blue,
                fontSize = 12.sp,
                modifier = Modifier.clickable {
                    val intent = Intent(context, ForgetActivity::class.java)
                    context.startActivity(intent)
                }
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        // Sign In Button
        Button(
            onClick = {
                val editor = sharedPreference.edit()
                if (rememberMe) {
                    editor.putString("email", email)
                    editor.putString("password", password)
                    editor.apply()
                } else {
                    editor.remove("email")
                    editor.remove("password")
                    editor.apply()
                }

                userViewModel.login(email, password) { success, message ->

                    if (success) {
                        val intent = Intent(context, DashboardActivity::class.java).apply {
                            putExtra("email", email)
                        }
                        context.startActivity(intent)
                    }else{
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }
                }

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("loginButton"),

            shape = RoundedCornerShape(12.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue
            )
        ) {

            Text(
                text = "Sign In",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Sign Up Navigation
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Don't have an account? ",
                color = Color.Gray,
                fontSize = 13.sp
            )

            Text(
                text = "Sign Up",
                color = Color.Blue,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,

                modifier = Modifier.clickable {

                    val intent = Intent(
                        context,
                        RegistterActivity::class.java
                    )

                    context.startActivity(intent)
                }
            )
        }
    }
}


// Reusable Text Field
@Composable
fun TextFields(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    colors: TextFieldColors = OutlinedTextFieldDefaults.colors()
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,

        label = {
            Text(label)
        },

        placeholder = {
            Text(placeholder)
        },

        modifier = modifier,

        shape = RoundedCornerShape(12.dp),

        colors = colors
    )
}


// Social Media Card
@Composable
fun SocialMediaCard(
    label: String,
    image: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {

    Card(
        onClick = onClick,

        modifier = modifier.height(50.dp),

        shape = RoundedCornerShape(12.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Blue.copy(alpha = 0.1f)
        ),

        elevation = CardDefaults.cardElevation(0.dp)
    ) {

        Box(
            modifier = Modifier.fillMaxSize(),

            contentAlignment = Alignment.Center
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,

                horizontalArrangement = Arrangement.Center
            ) {

                Image(
                    painter = painterResource(id = image),
                    contentDescription = label,
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = label,
                    color = Color(0xFF4A5568),
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp
                )
            }
        }
    }
}

// Preview
@Preview(showBackground = true)
@Composable
fun LoginActivityPreview() {

    MyApplicationTheme {
        LoginBody()
    }
}