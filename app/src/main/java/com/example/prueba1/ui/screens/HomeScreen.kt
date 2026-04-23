/*
 * Pantallas principales para CONTROL DE OBRA.
 * Autor principal del componente: ANTHONY GARAMENDI.
 */
package com.example.prueba1.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.prueba1.R
import com.example.prueba1.ui.theme.Prueba1Theme
import kotlinx.coroutines.delay

private val GreenLed = Color(0xFF39D98A)
private val Danger = Color(0xFFFF6B6B)

private enum class MainTab(
    val label: String,
    val icon: Int
) {
    Home("Inicio", R.drawable.ic_home),
    History("Historial", R.drawable.ic_calendar),
    Notifications("Avisos", R.drawable.ic_notifications),
    Profile("Perfil", R.drawable.ic_account_box)
}

private data class UiPalette(
    val backgroundTop: Color,
    val backgroundBottom: Color,
    val panel: Color,
    val panelStrong: Color,
    val text: Color,
    val textMuted: Color,
    val border: Color,
    val nav: Color
)

@Composable
private fun animatedPalette(darkTheme: Boolean): UiPalette {
    val target = if (darkTheme) {
        UiPalette(
            backgroundTop = Night,
            backgroundBottom = Steel,
            panel = Color.White.copy(alpha = 0.10f),
            panelStrong = Color(0xE6121924),
            text = Color.White,
            textMuted = TextSoft,
            border = Color.White.copy(alpha = 0.16f),
            nav = Color(0xF0111925)
        )
    } else {
        UiPalette(
            backgroundTop = Color(0xFFF7F9FC),
            backgroundBottom = Color(0xFFE8EDF4),
            panel = Color.White.copy(alpha = 0.86f),
            panelStrong = Color.White,
            text = Color(0xFF111827),
            textMuted = Color(0xFF5F6B7A),
            border = Color(0x1F111827),
            nav = Color.White
        )
    }

    return UiPalette(
        backgroundTop = animateColorAsState(target.backgroundTop, tween(420), label = "Fondo superior").value,
        backgroundBottom = animateColorAsState(target.backgroundBottom, tween(420), label = "Fondo inferior").value,
        panel = animateColorAsState(target.panel, tween(420), label = "Panel").value,
        panelStrong = animateColorAsState(target.panelStrong, tween(420), label = "Panel fuerte").value,
        text = animateColorAsState(target.text, tween(420), label = "Texto").value,
        textMuted = animateColorAsState(target.textMuted, tween(420), label = "Texto secundario").value,
        border = animateColorAsState(target.border, tween(420), label = "Borde").value,
        nav = animateColorAsState(target.nav, tween(420), label = "Navegacion").value
    )
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ControlDeObraMainScreen(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableStateOf(MainTab.Home) }
    var unreadNotifications by rememberSaveable { mutableIntStateOf(3) }
    var changingScreen by remember { mutableStateOf(false) }
    var markedAttendance by rememberSaveable { mutableStateOf(false) }
    val colors = animatedPalette(darkTheme)

    LaunchedEffect(selectedTab) {
        changingScreen = true
        delay(320)
        changingScreen = false
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(colors.backgroundTop, colors.backgroundBottom)))
    ) {
        BlueprintBackground()

        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                BottomNavigationBar(
                    selectedTab = selectedTab,
                    unreadNotifications = unreadNotifications,
                    colors = colors,
                    onTabSelected = { selectedTab = it }
                )
            },
            floatingActionButton = {
                AnimatedVisibility(
                    visible = selectedTab == MainTab.Home,
                    enter = fadeIn(tween(260)) + scaleIn(tween(260), initialScale = 0.82f),
                    exit = fadeOut(tween(180)) + scaleOut(tween(180), targetScale = 0.82f)
                ) {
                    ExtendedFloatingActionButton(
                        onClick = { markedAttendance = true },
                        containerColor = Amber,
                        contentColor = Night,
                        icon = {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_time),
                                contentDescription = null
                            )
                        },
                        text = {
                            Text(
                                text = "Marcar asistencia",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    )
                }
            }
        ) { innerPadding ->
            AnimatedContent(
                targetState = selectedTab,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                transitionSpec = {
                    (fadeIn(tween(260)) + slideInHorizontally { it / 8 }) togetherWith
                        (fadeOut(tween(180)) + slideOutHorizontally { -it / 10 })
                },
                label = "Navegacion interna"
            ) { tab ->
                when (tab) {
                    MainTab.Home -> HomeContent(markedAttendance, colors)
                    MainTab.History -> HistoryContent(colors)
                    MainTab.Notifications -> NotificationsContent(
                        unreadNotifications = unreadNotifications,
                        colors = colors,
                        onMarkAllRead = { unreadNotifications = 0 }
                    )

                    MainTab.Profile -> ProfileContent(
                        darkTheme = darkTheme,
                        colors = colors,
                        onDarkThemeChange = onDarkThemeChange,
                        onLogout = onLogout
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = changingScreen,
            enter = fadeIn(tween(120)),
            exit = fadeOut(tween(180))
        ) {
            ScreenLoader()
        }
    }
}

@Composable
private fun BottomNavigationBar(
    selectedTab: MainTab,
    unreadNotifications: Int,
    colors: UiPalette,
    onTabSelected: (MainTab) -> Unit
) {
    NavigationBar(
        containerColor = colors.nav,
        tonalElevation = 8.dp
    ) {
        MainTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = selectedTab == tab,
                onClick = { onTabSelected(tab) },
                icon = {
                    if (tab == MainTab.Notifications && unreadNotifications > 0) {
                        BadgedBox(
                            badge = {
                                Badge(containerColor = Danger) {
                                    Text(text = unreadNotifications.toString())
                                }
                            }
                        ) {
                            NavIcon(tab)
                        }
                    } else {
                        NavIcon(tab)
                    }
                },
                label = { Text(tab.label) }
            )
        }
    }
}

@Composable
private fun NavIcon(tab: MainTab) {
    Icon(
        painter = painterResource(id = tab.icon),
        contentDescription = tab.label
    )
}

@Composable
private fun HomeContent(markedAttendance: Boolean, colors: UiPalette) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item { Spacer(modifier = Modifier.height(8.dp)) }
        item { HomeTopBar(colors) }
        item { WelcomeGlassPanel(markedAttendance, colors) }
        item { QuickAccessGrid(colors) }
        item { MetricsSection(colors) }
        item { DailySummaryCard(colors) }
    }
}

@Composable
private fun HomeTopBar(colors: UiPalette) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "CONTROL DE OBRA",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = Amber
            )
            Text(
                text = "Hola",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = colors.text
            )
        }

        ConnectionIndicator(online = true, colors = colors)
    }
}

@Composable
private fun ConnectionIndicator(online: Boolean, colors: UiPalette) {
    val indicatorColor = if (online) GreenLed else Danger
    Surface(
        shape = RoundedCornerShape(100.dp),
        color = colors.panel,
        border = BorderStroke(1.dp, colors.border)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(indicatorColor, CircleShape)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (online) "Online" else "Offline",
                style = MaterialTheme.typography.labelMedium,
                color = colors.text
            )
        }
    }
}

@Composable
private fun WelcomeGlassPanel(markedAttendance: Boolean, colors: UiPalette) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = colors.panel),
        border = BorderStroke(1.dp, colors.border),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Panel de asistencia",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = colors.text
                    )
                    Text(
                        text = "Obra Norte - Turno dia",
                        modifier = Modifier.padding(top = 6.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.textMuted
                    )
                }
                AttendanceStatus(colors)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = if (markedAttendance) "Entrada registrada" else "Sin marca hoy",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = colors.text
            )
            Text(
                text = if (markedAttendance) {
                    "Asistencia marcada a las 08:00. El resumen diario se actualizo."
                } else {
                    "Registra la entrada del personal para iniciar el control diario."
                },
                modifier = Modifier.padding(top = 6.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textMuted
            )
        }
    }
}

@Composable
private fun AttendanceStatus(colors: UiPalette) {
    val transition = rememberInfiniteTransition(label = "Pulso LED")
    val alpha by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Intensidad LED"
    )

    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(GreenLed.copy(alpha = alpha * 0.22f), CircleShape)
            )
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(GreenLed.copy(alpha = alpha), CircleShape)
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Activo",
            style = MaterialTheme.typography.labelLarge,
            color = colors.textMuted
        )
    }
}

@Composable
private fun QuickAccessGrid(colors: UiPalette) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickAccessItem("Hora", "08:00", R.drawable.ic_time, colors, Modifier.weight(1f))
            QuickAccessItem("Calendario", "22 Abr", R.drawable.ic_calendar, colors, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickAccessItem("Ubicacion", "Zona A", R.drawable.ic_location, colors, Modifier.weight(1f))
            QuickAccessItem("Resumen", "Diario", R.drawable.ic_chart, colors, Modifier.weight(1f))
        }
    }
}

@Composable
private fun QuickAccessItem(
    title: String,
    value: String,
    icon: Int,
    colors: UiPalette,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        color = colors.panel,
        border = BorderStroke(1.dp, colors.border)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(38.dp),
                shape = RoundedCornerShape(14.dp),
                color = Amber.copy(alpha = 0.16f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(id = icon),
                        contentDescription = null,
                        tint = Amber,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.textMuted
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colors.text
                )
            }
        }
    }
}

@Composable
private fun MetricsSection(colors: UiPalette) {
    Column {
        Text(
            text = "Metricas del dia",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = colors.text
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard("24", "Asistencias", Amber, colors, Modifier.weight(1f))
            MetricCard("03", "Tardanzas", Orange, colors, Modifier.weight(1f))
            MetricCard("7.5 h", "Trabajado", GreenLed, colors, Modifier.weight(1f))
        }
    }
}

@Composable
private fun MetricCard(
    value: String,
    label: String,
    accent: Color,
    colors: UiPalette,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = colors.panel),
        border = BorderStroke(1.dp, colors.border)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(accent, CircleShape)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = colors.text
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = colors.textMuted
            )
        }
    }
}

@Composable
private fun DailySummaryCard(colors: UiPalette) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = colors.panelStrong),
        border = BorderStroke(1.dp, colors.border)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_chart),
                contentDescription = null,
                tint = Amber,
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = "Resumen diario",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colors.text
                )
                Text(
                    text = "Sin incidencias criticas registradas.",
                    modifier = Modifier.alpha(0.86f),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textMuted
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HistoryContent(colors: UiPalette) {
    var selectedDate by rememberSaveable { mutableStateOf("Hoy") }
    var selectedStatus by rememberSaveable { mutableStateOf("Todos") }
    val records = listOf(
        Triple("22 Abr", "Entrada 08:00 - Salida 17:30", "Puntual"),
        Triple("21 Abr", "Entrada 08:19 - Salida 17:20", "Tardanza"),
        Triple("20 Abr", "Sin marca registrada", "Falta")
    ).filter { selectedStatus == "Todos" || it.third == selectedStatus }

    ScreenList(colors) {
        item { ScreenHeader("Historial", "Filtros por fecha y estado", colors) }
        item {
            FilterRow(
                title = "Fecha",
                options = listOf("Hoy", "Semana", "Mes"),
                selected = selectedDate,
                colors = colors,
                onSelect = { selectedDate = it }
            )
        }
        item {
            FilterRow(
                title = "Estado",
                options = listOf("Todos", "Puntual", "Tardanza", "Falta"),
                selected = selectedStatus,
                colors = colors,
                onSelect = { selectedStatus = it }
            )
        }
        items(records) { record ->
            HistoryItem(record.first, record.second, record.third, colors)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FilterRow(
    title: String,
    options: List<String>,
    selected: String,
    colors: UiPalette,
    onSelect: (String) -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = colors.textMuted
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            options.forEach { option ->
                FilterChip(
                    selected = selected == option,
                    onClick = { onSelect(option) },
                    label = { Text(option) }
                )
            }
        }
    }
}

@Composable
private fun HistoryItem(date: String, detail: String, status: String, colors: UiPalette) {
    val statusColor = when (status) {
        "Puntual" -> GreenLed
        "Tardanza" -> Amber
        else -> Danger
    }
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = colors.panel,
        border = BorderStroke(1.dp, colors.border)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(date, fontWeight = FontWeight.Bold, color = colors.text)
                Text(detail, color = colors.textMuted, style = MaterialTheme.typography.bodyMedium)
            }
            StatusPill(status, statusColor)
        }
    }
}

@Composable
private fun NotificationsContent(
    unreadNotifications: Int,
    colors: UiPalette,
    onMarkAllRead: () -> Unit
) {
    val notifications = listOf(
        "Nueva asistencia pendiente de aprobacion",
        "Reporte diario listo para revisar",
        "Personal sin salida registrada"
    )

    ScreenList(colors) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ScreenHeader("Notificaciones", "$unreadNotifications sin leer", colors)
                TextButton(onClick = onMarkAllRead) {
                    Text("Marcar leidas")
                }
            }
        }
        items(notifications) { message ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = colors.panel,
                border = BorderStroke(1.dp, colors.border)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(if (unreadNotifications > 0) Amber else colors.textMuted, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = message,
                        color = colors.text,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileContent(
    darkTheme: Boolean,
    colors: UiPalette,
    onDarkThemeChange: (Boolean) -> Unit,
    onLogout: () -> Unit
) {
    var showLogoutDialog by rememberSaveable { mutableStateOf(false) }

    ScreenList(colors) {
        item { ScreenHeader("Perfil", "Supervisor de obra", colors) }
        item {
            ProfileOption(
                title = "Modo oscuro",
                subtitle = "Alterna entre tema claro y oscuro",
                colors = colors,
                trailing = {
                    Switch(
                        checked = darkTheme,
                        onCheckedChange = onDarkThemeChange
                    )
                }
            )
        }
        item {
            ProfileOption(
                title = "Conexion",
                subtitle = "Sincronizacion en linea activa",
                colors = colors,
                trailing = { ConnectionIndicator(online = true, colors = colors) }
            )
        }
        item {
            Button(
                onClick = { showLogoutDialog = true },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Danger)
            ) {
                Text("Cerrar sesion", fontWeight = FontWeight.Bold)
            }
        }
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Cerrar sesion") },
            text = { Text("Deseas salir de CONTROL DE OBRA? Se cerrara la sesion actual.") },
            confirmButton = {
                TextButton(onClick = onLogout) {
                    Text("Confirmar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun ProfileOption(
    title: String,
    subtitle: String,
    colors: UiPalette,
    trailing: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = colors.panel,
        border = BorderStroke(1.dp, colors.border)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, color = colors.text)
                Text(subtitle, color = colors.textMuted, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier = Modifier.width(12.dp))
            trailing()
        }
    }
}

@Composable
private fun ScreenList(
    colors: UiPalette,
    content: androidx.compose.foundation.lazy.LazyListScope.() -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        content = {
            item { Spacer(modifier = Modifier.height(8.dp)) }
            content()
        }
    )
}

@Composable
private fun ScreenHeader(title: String, subtitle: String, colors: UiPalette) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = colors.text
                )
                Text(
                    text = subtitle,
                    modifier = Modifier.padding(top = 4.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textMuted
                )
            }
            ConnectionIndicator(online = true, colors = colors)
        }
    }
}

@Composable
private fun StatusPill(label: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(100.dp),
        color = color.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.35f))
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Composable
private fun ScreenLoader() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.18f)),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = Color(0xEE151F2D),
            border = BorderStroke(1.dp, BorderSoft)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    strokeWidth = 2.4.dp,
                    color = Amber
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text("Cargando", color = Color.White, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ControlDeObraMainScreenPreview() {
    Prueba1Theme(dynamicColor = false, darkTheme = true) {
        ControlDeObraMainScreen(
            darkTheme = true,
            onDarkThemeChange = {},
            onLogout = {}
        )
    }
}
