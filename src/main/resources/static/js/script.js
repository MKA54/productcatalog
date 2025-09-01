"use strict";

var saveChangeUpdateCategoryButton;
var saveChangeUpdateProductButton;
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
    };

    saveChangeUpdateProductButton = function saveChangeUpdateProduct(id) {
        const name = window.jQuery("#productUpdateName" + id).val();
        const description = window.jQuery("#productUpdateDescription" + id).val();
        const price = window.jQuery("#productUpdatePrice" + id).val();
        const dateAddToCatalog = window.jQuery("#productUpdateDateAddToCatalog" + id).val();
        const isActive = window.jQuery("#productUpdateIsActive" + id).val();

        window.jQuery.ajax({
            url: 'http://localhost:8080/update-product',
            method: 'POST',
            data: JSON.stringify({
                id: id,
                name: name,
                description: description,
                price: price,
                dateAddToCatalog: dateAddToCatalog,
                isActive: isActive
            }),
            success: function () {
                window.location.href = '/';
            },
            error: function () {

            }
        });
    }
});