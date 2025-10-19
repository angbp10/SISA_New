var app = angular.module('appLogin', []);

// Configuración global
app.config(['$httpProvider', function($httpProvider) {
    $httpProvider.defaults.headers.common['Content-Type'] = 'application/json';
}]);

// Interceptor para manejar errores globales
app.factory('HttpInterceptor', ['$q', '$location', function($q, $location) {
    return {
        responseError: function(rejection) {
            if (rejection.status === 401) {
                $location.path('/login');
            }
            return $q.reject(rejection);
        }
    };
}]);

app.config(['$httpProvider', function($httpProvider) {
    $httpProvider.interceptors.push('HttpInterceptor');
}]);