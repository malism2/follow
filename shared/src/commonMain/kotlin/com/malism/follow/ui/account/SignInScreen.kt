package com.malism.follow.ui.account

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_email_hint
import com.malism.follow.shared.resources.sh_password_hint
import com.malism.follow.shared.resources.sh_sign_in
import com.malism.follow.ui.LocalNavController
import com.malism.widget.ui.Loading
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInScreen(nav: NavHostController = LocalNavController.current) {
    val vm: AccountViewModel = koinViewModel()
    val scop = rememberCoroutineScope()
    var email by rememberSaveable { mutableStateOf("") }
    var pass by rememberSaveable { mutableStateOf("")}
    val state = vm.viewState.collectAsStateWithLifecycle()
    LaunchedEffect(state.value.hasSign) {
        if (state.value.hasSign) {
            nav.popBackStack()
        }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(Res.string.sh_sign_in))
                }
            )
        }
    ) { p ->
        Column(modifier = Modifier.padding(p).padding(24.dp)) {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                singleLine = true,
                placeholder = {
                    Text(text = stringResource(Res.string.sh_email_hint))
                },
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
            )
            OutlinedTextField(
                value = pass,
                onValueChange = { pass = it },
                singleLine = true,
                placeholder = {
                    Text(text = stringResource(Res.string.sh_password_hint))
                },
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Password),
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
            )
            Button(
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp).height(44.dp),
                onClick = {
                    scop.launch {
                        vm.sendIntent(CaptchaIntent(0))
                    }
                }
            ) {
                Text(text = stringResource(Res.string.sh_sign_in))
            }
        }
        if (state.value.isCaptcha) {
            HCaptchaScreen { r, t ->
                when (r) {
                    0 -> {
                        scop.launch {
                            vm.sendIntent(LoginIntent(t, email, pass))
                        }
                    }
                    1 -> { // fail
                        scop.launch {
                            vm.sendIntent(CaptchaIntent(1))
                        }
                    }
                    2 -> {
                        scop.launch {
                            vm.sendIntent(CaptchaIntent(2))
                        }
                    }
                }
            }
        }
        if (state.value.isLoading) {
            Loading {
                if (!state.value.isCaptcha) {
                    nav.popBackStack()
                }
            }
        }
    }
}