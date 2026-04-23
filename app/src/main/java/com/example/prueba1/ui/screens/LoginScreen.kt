/*
 * Pantalla de inicio de sesion para CONTROL DE OBRA.
 * Autor principal del componente: ANTHONY GARAMENDI.
 */
package com.example.prueba1.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.prueba1.R
import com.example.prueba1.ui.theme.Prueba1Theme
import kotlinx.coroutines.delay

internal val Night = Color(0xFF0B111C)
internal val Steel = Color(0xFF172131)
internal val Panel = Color(0xCC151F2D)
internal val Amber = Color(0xFFFFB020)
internal val Orange = Color(0xFFFF7A1A)
internal val TextSoft = Color(0xFFC8D0DA)
internal val BorderSoft = Color(0x33FFFFFF)

@Composable
fun ControlDeObraLoginScreen(
    isLoading: Boolean,
    errorMessage: String?,
    onLoginClick: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var logoVisible by remember { mutableStateOf(false) }
    var formVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        logoVisible = true
        delay(900)
        formVisible = true
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Night, Steel, Color(0xFF202837))))
            .statusBarsPadding()
            .imePadding()
            .padding(horizontal = 22.dp),
        contentAlignment = Alignment.Center
    ) {
        BlueprintBackground()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedVisibility(
                visible = logoVisible,
                enter = fadeIn(tween(700)) + scaleIn(
                    animationSpec = tween(700, easing = FastOutSlowInEasing),
                    initialScale = 0.92f
                )
            ) {
                CorporateLogo(modifier = Modifier.padding(bottom = 26.dp))
            }

            AnimatedVisibility(
                visible = formVisible,
                enter = fadeIn(tween(550)) + slideInVertically(
                    animationSpec = tween(650, easing = FastOutSlowInEasing),
                    initialOffsetY = { it / 5 }
                )
            ) {
                LoginFormCard(
                    isLoading = isLoading,
                    errorMessage = errorMessage,
                    onLoginClick = onLoginClick
                )
            }
        }

        AnimatedVisibility(
            visible = isLoading,
            enter = fadeIn(tween(180)) + scaleIn(initialScale = 0.96f)
        ) {
            LoadingOverlay(message = "Validando acceso seguro")
        }
    }
}

@Composable
fun ControlDeObraSplashScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Night, Steel, Color(0xFF202837)))),
        contentAlignment = Alignment.Center
    ) {
        BlueprintBackground()
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CorporateLogo()
            Spacer(modifier = Modifier.height(30.dp))
            CircularProgressIndicator(
                modifier = Modifier.size(30.dp),
                strokeWidth = 2.8.dp,
                color = Amber
            )
            Text(
                text = "Validando credenciales",
                modifier = Modifier.padding(top = 14.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = TextSoft
            )
        }
    }
}

@Composable
private fun CorporateLogo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier.size(92.dp),
            shape = RoundedCornerShape(26.dp),
            color = Color.White.copy(alpha = 0.08f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.18f)),
            shadowElevation = 12.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Surface(
                    modifier = Modifier.size(58.dp),
                    shape = CircleShape,
                    color = Amber.copy(alpha = 0.18f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_building),
                            contentDescription = null,
                            tint = Amber,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "CONTROL DE OBRA",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Control de asistencia inteligente",
            modifier = Modifier.padding(top = 6.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = TextSoft,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun LoginFormCard(
    isLoading: Boolean,
    errorMessage: String?,
    onLoginClick: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var user by remember { mutableStateOf("supervisor.demo") }
    var password by remember { mutableStateOf("Obra2026") }
    var passwordVisible by remember { mutableStateOf(false) }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = Panel),
        border = BorderStroke(1.dp, BorderSoft),
        elevation = CardDefaults.cardElevation(defaultElevation = 14.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 22.dp, vertical = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Inicio de sesion",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "Usuario: supervisor.demo  |  Contrasena: Obra2026",
                modifier = Modifier.padding(top = 8.dp),
                style = MaterialTheme.typography.bodySmall,
                color = Amber,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            LoginTextField(
                value = user,
                onValueChange = { user = it },
                label = "Usuario",
                placeholder = "supervisor.demo",
                leadingIcon = R.drawable.ic_person
            )

            Spacer(modifier = Modifier.height(15.dp))

            LoginTextField(
                value = password,
                onValueChange = { password = it },
                label = "Contrasena",
                placeholder = "Obra2026",
                leadingIcon = R.drawable.ic_lock,
                keyboardType = KeyboardType.Password,
                visualTransformation = if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            painter = painterResource(
                                id = if (passwordVisible) {
                                    R.drawable.ic_visibility_off
                                } else {
                                    R.drawable.ic_visibility
                                }
                            ),
                            contentDescription = if (passwordVisible) {
                                "Ocultar contrasena"
                            } else {
                                "Mostrar contrasena"
                            },
                            tint = TextSoft
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            AnimatedVisibility(
                visible = errorMessage != null,
                enter = fadeIn(tween(180)) + slideInVertically { -it / 3 }
            ) {
                ErrorMessageCard(message = errorMessage.orEmpty())
            }

            if (errorMessage != null) {
                Spacer(modifier = Modifier.height(14.dp))
            }

            LoginButton(
                isLoading = isLoading,
                onClick = { onLoginClick(user.trim(), password) }
            )

            Text(
                text = "Acceso seguro para personal autorizado",
                modifier = Modifier.padding(top = 16.dp),
                style = MaterialTheme.typography.bodySmall,
                color = TextSoft.copy(alpha = 0.82f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun LoginTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    leadingIcon: Int,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        singleLine = true,
        shape = RoundedCornerShape(18.dp),
        leadingIcon = {
            Icon(
                painter = painterResource(id = leadingIcon),
                contentDescription = null,
                tint = Amber
            )
        },
        trailingIcon = trailingIcon,
        visualTransformation = visualTransformation,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = ImeAction.Next
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedContainerColor = Color.White.copy(alpha = 0.06f),
            unfocusedContainerColor = Color.White.copy(alpha = 0.04f),
            focusedBorderColor = Amber,
            unfocusedBorderColor = Color.White.copy(alpha = 0.18f),
            focusedLabelColor = Amber,
            unfocusedLabelColor = TextSoft,
            focusedPlaceholderColor = TextSoft.copy(alpha = 0.6f),
            unfocusedPlaceholderColor = TextSoft.copy(alpha = 0.5f),
            cursorColor = Amber
        )
    )
}

@Composable
private fun ErrorMessageCard(message: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFFF6B6B).copy(alpha = 0.12f),
        border = BorderStroke(1.dp, Color(0xFFFF6B6B).copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(9.dp)
                    .background(Color(0xFFFF6B6B), CircleShape)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFFFD6D6)
            )
        }
    }
}

@Composable
private fun LoginButton(
    isLoading: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.98f else 1f,
        animationSpec = tween(160),
        label = "Boton presionado"
    )

    Button(
        onClick = onClick,
        enabled = !isLoading,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .scale(scale),
        interactionSource = interactionSource,
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Amber,
            disabledContainerColor = Amber.copy(alpha = 0.72f)
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 8.dp,
            pressedElevation = 2.dp
        )
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(21.dp),
                    strokeWidth = 2.4.dp,
                    color = Night
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Ingresando",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Night
                )
            } else {
                Text(
                    text = "Ingresar",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Night
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_forward),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = Night
                )
            }
        }
    }
}

@Composable
private fun LoadingOverlay(message: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.38f)),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color(0xEE151F2D),
            border = BorderStroke(1.dp, BorderSoft),
            shadowElevation = 10.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 22.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 2.6.dp,
                    color = Amber
                )
                Spacer(modifier = Modifier.width(14.dp))
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
internal fun BlueprintBackground(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_blueprint),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.16f)
                .graphicsLayer(scaleX = 1.08f, scaleY = 1.08f)
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Orange.copy(alpha = 0.18f),
                            Color.Transparent
                        ),
                        radius = 720f
                    )
                )
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ControlDeObraLoginScreenPreview() {
    Prueba1Theme(dynamicColor = false) {
        ControlDeObraLoginScreen(
            isLoading = false,
            errorMessage = null,
            onLoginClick = { _, _ -> }
        )
    }
}
