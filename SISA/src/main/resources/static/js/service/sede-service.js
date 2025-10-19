app.factory('SedeService', ['ApiService', function(ApiService) {
    return {
        obtenerSedes: function() {
            return ApiService.get('/api/sedes');
        },
        obtenerSedePorId: function(id) {
            return ApiService.get('/api/sedes/' + id);
        },
        obtenerSedesPorEmpresa: function(codEmpresa) {
            return ApiService.get('/api/sedes/empresa/' + codEmpresa);
        }
    };
}]);