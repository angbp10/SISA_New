app.factory('AuthService', ['$window', '$q', function($window, $q) {
    return {
        setToken: function(token) {
            $window.localStorage.setItem('auth_token', token);
        },
        getToken: function() {
            return $window.localStorage.getItem('auth_token');
        },
        removeToken: function() {
            $window.localStorage.removeItem('auth_token');
        },
        isAuthenticated: function() {
            return this.getToken() !== null;
        }
    };
}]);