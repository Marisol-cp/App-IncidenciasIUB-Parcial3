package co.edu.iub.incidencias.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import co.edu.iub.incidencias.ui.components.common.AppDrawerContent
import co.edu.iub.incidencias.ui.screens.AdminCatalogosScreen
import co.edu.iub.incidencias.ui.screens.CrearIncidenciaScreen
import co.edu.iub.incidencias.ui.screens.IncidenciaDetalleScreen
import co.edu.iub.incidencias.ui.screens.IncidenciasListScreen
import co.edu.iub.incidencias.ui.screens.PerfilScreen
import co.edu.iub.incidencias.ui.screens.QrScanScreen
import co.edu.iub.incidencias.ui.screens.UbicacionesScreen
import co.edu.iub.incidencias.ui.screens.UsuariosScreen
import co.edu.iub.incidencias.ui.screens.auth.LoginScreen
import co.edu.iub.incidencias.ui.screens.dashboard.DashboardScreen
import co.edu.iub.incidencias.ui.theme.Background
import co.edu.iub.incidencias.ui.theme.Navy
import co.edu.iub.incidencias.ui.theme.Surface
import co.edu.iub.incidencias.ui.viewModel.AuthViewModel
import co.edu.iub.incidencias.ui.viewModel.CatalogoViewModel
import co.edu.iub.incidencias.ui.viewModel.IncidenciaViewModel
import co.edu.iub.incidencias.ui.viewModel.PerfilViewModel
import co.edu.iub.incidencias.ui.viewModel.UsuariosViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.uiState.collectAsStateWithLifecycle()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val startDestination = if (authState.isLoggedIn) Routes.HOME else Routes.LOGIN

    LaunchedEffect(authState.isLoggedIn, authState.checkingSession) {
        if (authState.checkingSession) return@LaunchedEffect
        if (authState.isLoggedIn) {
            navController.navigate(Routes.HOME) {
                popUpTo(Routes.LOGIN) { inclusive = true }
                launchSingleTop = true
            }
        } else {
            navController.navigate(Routes.LOGIN) {
                popUpTo(0) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    if (!authState.isLoggedIn) {
        NavHost(navController = navController, startDestination = Routes.LOGIN) {
            composable(Routes.LOGIN) {
                LoginScreen(
                    uiState = authState,
                    onCorreoChange = authViewModel::onCorreoChange,
                    onPasswordChange = authViewModel::onPasswordChange,
                    onLogin = authViewModel::login
                )
            }
            composable(Routes.HOME) { /* placeholder while redirecting */ }
        }
        return
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(drawerContainerColor = Surface) {
                AppDrawerContent(
                    user = authState.user,
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        scope.launch { drawerState.close() }
                        if (route != currentRoute) {
                            navController.navigate(route) { launchSingleTop = true }
                        }
                    },
                    onLogout = {
                        scope.launch { drawerState.close() }
                        authViewModel.logout()
                    }
                )
            }
        }
    ) {
        Scaffold(
            containerColor = Background,
            topBar = {
                TopAppBar(
                    title = { Text("IUB Incidencias", fontWeight = FontWeight.Bold, color = Navy) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Navy)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Surface)
                )
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Routes.HOME,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Routes.HOME) {
                    DashboardScreen(user = authState.user, onNavigate = { route -> navController.navigate(route) })
                }

                composable(Routes.PERFIL) {
                    val vm: PerfilViewModel = hiltViewModel()
                    val state by vm.uiState.collectAsStateWithLifecycle()
                    PerfilScreen(uiState = state, onBack = { navController.popBackStack() }, onRetry = vm::cargar)
                }

                composable(Routes.QR_SCAN) {
                    val parentEntry = navController.getBackStackEntry(Routes.HOME)
                    val vm: IncidenciaViewModel = hiltViewModel(parentEntry)
                    val state by vm.uiState.collectAsStateWithLifecycle()
                    QrScanScreen(
                        qrContext = state.qrContext,
                        error = state.error,
                        onQrDetected = vm::resolverQr,
                        onConfirm = { navController.popBackStack() },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Routes.UBICACIONES) {
                    val vm: CatalogoViewModel = hiltViewModel()
                    val state by vm.uiState.collectAsStateWithLifecycle()
                    UbicacionesScreen(
                        uiState = state,
                        onLoad = vm::cargarTodo,
                        onCrearEdificio = vm::crearEdificio,
                        onActualizarEdificio = vm::actualizarEdificio,
                        onEliminarEdificio = vm::eliminarEdificio,
                        onCrearUbicacion = vm::crearUbicacion,
                        onActualizarUbicacion = vm::actualizarUbicacion,
                        onEliminarUbicacion = vm::eliminarUbicacion,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Routes.CREAR_INCIDENCIA) {
                    val parentEntry = navController.getBackStackEntry(Routes.HOME)
                    val vm: IncidenciaViewModel = hiltViewModel(parentEntry)
                    val state by vm.uiState.collectAsStateWithLifecycle()
                    CrearIncidenciaScreen(
                        uiState = state,
                        onLoadOpciones = vm::cargarOpciones,
                        onScanQr = { navController.navigate(Routes.QR_SCAN) },
                        onTituloChange = vm::onTituloChange,
                        onDescripcionChange = vm::onDescripcionChange,
                        onCategoriaChange = vm::onCategoriaChange,
                        onPrioridadChange = vm::onPrioridadChange,
                        onEnviar = { vm.crearIncidencia { } },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Routes.INCIDENCIAS) {
                    val vm: IncidenciaViewModel = hiltViewModel()
                    val state by vm.uiState.collectAsStateWithLifecycle()
                    IncidenciasListScreen(
                        uiState = state,
                        onLoad = vm::cargarIncidencias,
                        onLoadGestion = vm::cargarGestion,
                        onBusquedaChange = vm::onBusquedaChange,
                        onIncidenciaClick = { id -> navController.navigate(Routes.incidenciaDetalle(id)) },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(
                    route = Routes.INCIDENCIA_DETALLE,
                    arguments = listOf(navArgument("publicId") { type = NavType.StringType })
                ) { backStackEntry2 ->
                    val vm: IncidenciaViewModel = hiltViewModel()
                    val state by vm.uiState.collectAsStateWithLifecycle()
                    val publicId = backStackEntry2.arguments?.getString("publicId").orEmpty()
                    IncidenciaDetalleScreen(
                        publicId = publicId,
                        uiState = state,
                        onLoad = vm::cargarDetalle,
                        onLoadGestion = vm::cargarGestionDetalle,
                        onLoadOpciones = vm::cargarOpciones,
                        onTomar = vm::tomarIncidencia,
                        onAsignar = vm::asignarIncidencia,
                        onCambiarEstado = vm::cambiarEstado,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Routes.ADMIN_CATALOGOS) {
                    val vm: CatalogoViewModel = hiltViewModel()
                    val state by vm.uiState.collectAsStateWithLifecycle()
                    AdminCatalogosScreen(
                        uiState = state,
                        onLoad = vm::cargarTodo,
                        onCrearCategoria = vm::crearCategoria,
                        onActualizarCategoria = vm::actualizarCategoria,
                        onEliminarCategoria = vm::eliminarCategoria,
                        onCrearPrioridad = vm::crearPrioridad,
                        onActualizarPrioridad = vm::actualizarPrioridad,
                        onEliminarPrioridad = vm::eliminarPrioridad,
                        onCrearEstado = vm::crearEstado,
                        onActualizarEstado = vm::actualizarEstado,
                        onEliminarEstado = vm::eliminarEstado,
                        onCrearQr = vm::crearQr,
                        onActualizarQr = vm::actualizarQr,
                        onEliminarQr = vm::eliminarQr,
                        onCrearRol = vm::crearRol,
                        onActualizarRol = vm::actualizarRol,
                        onEliminarRol = vm::eliminarRol,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Routes.USUARIOS) {
                    val vm: UsuariosViewModel = hiltViewModel()
                    val state by vm.uiState.collectAsStateWithLifecycle()
                    UsuariosScreen(
                        uiState = state,
                        onLoad = vm::cargar,
                        onSelect = vm::seleccionar,
                        onClearSelection = vm::limpiarSeleccion,
                        onCrear = vm::crear,
                        onActualizar = vm::actualizar,
                        onDesactivar = vm::desactivar,
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
