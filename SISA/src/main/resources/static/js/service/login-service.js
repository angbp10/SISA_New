app.factory('LoginService', ['ApiService', function(ApiService) {
    return {
        login: function(credentials) {
            return ApiService.post('/api/auth/login', credentials);
        },
        logout: function(usuario) {
            return ApiService.post('/api/auth/logout', { usuario: usuario });
        },
        validateCredentials: function(usuario, password) {
            return usuario && usuario.length > 0 &&
                   password && password.length > 0;
        }
    };
}]);