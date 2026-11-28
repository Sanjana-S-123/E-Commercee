document.addEventListener("DOMContentLoaded", function () {
    const confirmForms = document.querySelectorAll("form[data-confirm]");
    confirmForms.forEach(function (form) {
        form.addEventListener("submit", function (event) {
            const msg = form.getAttribute("data-confirm") || "Are you sure?";
            if (!window.confirm(msg)) {
                event.preventDefault();
            }
        });
    });
});