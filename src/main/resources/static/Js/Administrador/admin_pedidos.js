document.addEventListener('DOMContentLoaded', () => {
    // --- Navegación del Encabezado y Menú Desplegable de Perfil ---
    const navLinks = document.querySelectorAll('.nav-link');
    const profileTrigger = document.getElementById('profile-trigger');
    const profileDropdown = document.getElementById('profile-dropdown');
    const hamburgerMenu = document.querySelector('.hamburger-menu');
    const navList = document.querySelector('.nav-list');

    // Alternar el Menú Desplegable de Perfil
    if (profileTrigger && profileDropdown) {
        profileTrigger.addEventListener('click', (e) => {
            e.preventDefault(); // Prevenir el comportamiento predeterminado del enlace
            profileDropdown.classList.toggle('show');
            // Cerrar el menú desplegable si se hace clic fuera
            const hideDropdown = (event) => {
                if (!profileDropdown.contains(event.target) && !profileTrigger.contains(event.target)) {
                    profileDropdown.classList.remove('show');
                    document.removeEventListener('click', hideDropdown);
                }
            };
            document.addEventListener('click', hideDropdown);
        });
    }

    // Alternar el Menú Hamburguesa para Móviles
    if (hamburgerMenu && navList) {
        hamburgerMenu.addEventListener('click', () => {
            navList.classList.toggle('show');
            const icon = hamburgerMenu.querySelector('i');
            if (navList.classList.contains('show')) {
                icon.classList.replace('fa-bars', 'fa-times');
            } else {
                icon.classList.replace('fa-times', 'fa-bars');
            }
        });
    }

    const closeMessage = document.querySelectorAll('.close-message');
    const containerMessage = document.querySelector('.message');

    closeMessage.forEach((button) => {
        button.addEventListener('click', () => {
            containerMessage.classList.add('opacity');
        })
    })

});