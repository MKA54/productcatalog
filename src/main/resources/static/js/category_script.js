"use strict";

window.jQuery(window).on('load', function () {
    function saveChange(id) {
        const name = window.jQuery("#categoryName" + id).val();
        const description = window.jQuery("#categoryDescription" + id).val();

        window.jQuery.ajax({
            url: 'http://localhost:8080/update-category',
            method: 'POST',
            data: {
                id: id,
                name: name,
                description: description
            },
            success: function (response) {
                console.log('Успех:', response);
            },
            error: function (error) {
                console.error('Ошибка:', error);
            }
        });
    }
});