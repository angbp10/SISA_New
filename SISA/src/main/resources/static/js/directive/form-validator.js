app.directive('formValidator', function() {
    return {
        restrict: 'A',
        link: function(scope, element) {
            element.on('submit', function(e) {
                var inputs = element.find('input');
                var isValid = true;

                inputs.forEach(function(input) {
                    if (!input.value) {
                        isValid = false;
                        angular.element(input).addClass('error');
                    } else {
                        angular.element(input).removeClass('error');
                    }
                });

                if (!isValid) {
                    e.preventDefault();
                }
            });
        }
    };
});