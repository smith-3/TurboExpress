package com.stellaridea.turboexpress.login

import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.GoogleAuthProvider
import com.stellaridea.turboexpress.R
import com.stellaridea.turboexpress.navigation.Graph
import com.stellaridea.turboexpress.ui.common.InputField
import com.stellaridea.turboexpress.ui.common.TransparentButton


@Composable
fun SingUpScreen(navController: NavHostController, viewModel: SingUpViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val email = rememberSaveable {mutableStateOf("")}
    val password = rememberSaveable {mutableStateOf("")}
    val passwordVisible = rememberSaveable {mutableStateOf(false)}
    val enabled = rememberSaveable {mutableStateOf(true)}

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter =
                if (true)
                    painterResource(id = R.drawable.logo_patuju_claro)
                else
                    painterResource(id = R.drawable.logo_patuju_oscuro)
                ,
                contentDescription = "logo",
                modifier = Modifier
                    .size(120.dp)
            )
            EmailInput(emailState = email)
            PasswordInput(passwordState = password, passwordVisible = passwordVisible)
            TransparentButton(modifier = Modifier, text = "Iniciar Sesion", color = Color.Black, colorText = Color.White, activate = enabled.value)
            GoogleButton(modifier = Modifier, navController, viewModel)

        }
    }
}

@Composable
fun GoogleButton(modifier: Modifier, navController: NavHostController,viewModel: SingUpViewModel) {
    val token = "1080250340137-ugj0l1tvf4uh5kteokfv0me23e08hs0v.apps.googleusercontent.com"
    val context = LocalContext.current
    var clicked by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
        onResult = {
            val task = GoogleSignIn.getSignedInAccountFromIntent(it.data)
            clicked = try {
                val account = task.getResult(ApiException::class.java)
                val credential = GoogleAuthProvider.getCredential(account.idToken, null)
                viewModel.loginGoogle(credential) { navController.navigate(Graph.HOME) }
            } catch (ex: Exception) {
                Log.d("Turbo Express", "Google fall")
                false
            }
        })

    TransparentButton(
        modifier = modifier,
        text = "Continua con Google",
        isImageVector = false,
        imagePainter = painterResource(R.drawable.google),
        color = Color.Black,
        colorText = Color.White,
        clicked = clicked,
        action = {
            clicked = true
            val options = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(token)
                .requestEmail()
                .build()
            val googleSingInClient = GoogleSignIn.getClient(context, options)
            googleSingInClient.signOut()
            launcher.launch(googleSingInClient.signInIntent)
        }
    )
}

@Composable
fun EmailInput(
    emailState: MutableState<String>,
    labelId: String = "Email"
){
    InputField(
        valueState = emailState,
        labelId = labelId,
        keyboardType = KeyboardType.Email
    )
}

@Composable
fun PasswordInput(
    passwordState: MutableState<String>,
    labelId: String = "Password",
    passwordVisible: MutableState<Boolean>
){
    val visualTransformation = if (passwordVisible.value)
        VisualTransformation.None
    else PasswordVisualTransformation()
    InputField(
        valueState = passwordState,
        labelId = labelId,
        keyboardType = KeyboardType.Password,
        visualTransformation = visualTransformation,
        icon = {
            if (passwordState.value.isNotBlank()){
                val icon =
                    if (passwordVisible.value)
                        Icons.Filled.VisibilityOff
                    else
                        Icons.Outlined.Visibility
                IconButton(onClick = { passwordVisible.value = !passwordVisible.value}) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null
                    )
                }
            }
        }
    )
}