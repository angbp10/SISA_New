app.controller('LoginController', ['$scope', '$http', 'LoginService', 'SedeService', 'AuthService',
    function($scope, $http, LoginService, SedeService, AuthService) {

    var log = this;

    // Inicializar variables
    log.segusuarsi = {
        codempresa: '01',
        ususisusuar: '',
        ususisclave: '',
        t01sedeairm: '',
        path: window.location.pathname
    };

    log.listaSedes = [];
    log.logMessage = '';
    log.isLoading = false;
    log.empresas = [
        { codigo: '01', nombre: 'AIR MAJORO' },
        { codigo: '02', nombre: 'AIR MAJORO SELVA' }
    ];

    // Cargar sedes al iniciar
    log.cargarSedes = function() {
        SedeService.obtenerSedes().then(function(response) {
            log.listaSedes = response.data;
        }, function(error) {
            log.logMessage = 'Error al cargar sedes';
            console.error('Error:', error);
        });
    };

    // Cambiar empresa
    log.changeEmpresa = function() {
        console.log('Empresa seleccionada:', log.segusuarsi.codempresa);
        log.cargarSedes();
    };

    // Manejar tecla Enter
    log.keyLogin = function(keyCode) {
        if (keyCode === 13) { // Enter
            log.login();
        }
    };

    // Función de login
    log.login = function() {
        // Validar campos
        if (!log.segusuarsi.ususisusuar || !log.segusuarsi.ususisclave) {
            log.logMessage = 'Por favor, complete todos los campos';
            return;
        }

        if (!log.segusuarsi.t01sedeairm) {
            log.logMessage = 'Por favor, seleccione una sede';
            return;
        }

        log.isLoading = true;
        log.logMessage = '';

        LoginService.login(log.segusuarsi).then(
            function(response) {
                if (response.data.success) {
                    log.logMessage = 'Login exitoso';
                    // Guardar token si está disponible
                    if (response.data.token) {
                        AuthService.setToken(response.data.token);
                    }
                    // Redirigir después de 1.5 segundos
                    setTimeout(function() {
                        window.location.href = '/dashboard';
                    }, 1500);
                } else {
                    log.logMessage = response.data.message;
                }
                log.isLoading = false;
            },
            function(error) {
                log.logMessage = error.data && error.data.message ?
                    error.data.message : 'Error en la conexión con el servidor';
                log.isLoading = false;
            }
        );
    };

    // Inicializar
    log.cargarSedes();
}]);