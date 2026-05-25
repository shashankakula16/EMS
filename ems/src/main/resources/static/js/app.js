/**
 * APP.JS - Client-side JavaScript
 * File: src/main/resources/static/js/app.js
 */

/**
 * Confirm before deleting an employee.
 * Called from the delete buttons in the HTML templates.
 *
 * @param {string} name - Employee's full name
 * @returns {boolean} - true = proceed, false = cancel
 */
function confirmDelete(name) {
    return window.confirm(
        "⚠️ Are you sure you want to DELETE \"" + name + "\"?\n\n" +
        "This will permanently remove the employee from the database.\n" +
        "This action CANNOT be undone!"
    );
}

/**
 * Auto-hide flash messages (success/error alerts) after 4 seconds.
 */
document.addEventListener("DOMContentLoaded", function () {

    // Auto-dismiss alert messages
    var alerts = document.querySelectorAll(".alert");
    alerts.forEach(function (alert) {
        setTimeout(function () {
            alert.style.transition = "opacity 0.5s";
            alert.style.opacity = "0";
            setTimeout(function () {
                alert.remove();
            }, 500);
        }, 4000);
    });

    // Highlight active nav link based on current URL
    var currentPath = window.location.pathname;
    var navLinks = document.querySelectorAll(".nav-link");
    navLinks.forEach(function (link) {
        if (link.getAttribute("href") === currentPath) {
            link.classList.add("active");
        }
    });
});
