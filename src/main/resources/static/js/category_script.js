"use strict";

var saveChangeUpdateCategoryButton;
window.jQuery(window).on('load', function () {
    saveChangeUpdateCategoryButton = function saveChangeUpdateCategory(id) {
        const name = window.jQuery("#categoryUpdateName" + id).val();
        const description = window.jQuery("#categoryUpdateDescription" + id).val();

        window.jQuery.ajax({
            url: 'http://localhost:8080/update-category',
            method: 'POST',
            data: {
                id: id,
                name: name,
                description: description
            },
            success: function () {
                window.location.href = '/';
            },
            error: function () {

            }
        });
    }
});