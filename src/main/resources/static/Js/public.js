document.addEventListener('DOMContentLoaded', () => {
    // --- Navegación del Encabezado y Menú Desplegable de Perfil ---
    const navLinks = document.querySelectorAll('.nav-link');
    const profileTrigger = document.getElementById('profile-trigger');
    const profileDropdown = document.getElementById('profile-dropdown');
    const hamburgerMenu = document.querySelector('.hamburger-menu');
    const navList = document.querySelector('.nav-list');

    // Función para remover la clase 'active' de todos los enlaces de navegación
    const removeActiveNavLink = () => {
        navLinks.forEach(link => link.classList.remove('active'));
    };

    // Añadir la clase 'active' al hacer clic y desplazar a la sección
    navLinks.forEach(link => {
        link.addEventListener('click', (e) => {
            e.preventDefault(); // Prevenir el salto predeterminado del ancla para un desplazamiento suave
            removeActiveNavLink();
            link.classList.add('active');

            // Desplazarse a la sección
            const targetId = link.getAttribute('href').substring(1);
            const targetSection = document.getElementById(targetId);
            if (targetSection) {
                // Ajustar la posición de desplazamiento para tener en cuenta la altura del encabezado fijo
                const headerHeight = document.querySelector('.main-header').offsetHeight;
                window.scrollTo({
                    top: targetSection.offsetTop - headerHeight - 20, // -20 para un pequeño padding extra
                    behavior: 'smooth'
                });
            }

            // Ocultar el menú móvil si está abierto
            if (navList.classList.contains('show')) {
                navList.classList.remove('show');
                hamburgerMenu.querySelector('i').classList.replace('fa-times', 'fa-bars');
            }
        });
    });

    // Manejar el desplazamiento para actualizar el enlace de navegación activo
    window.addEventListener('scroll', () => {
        let currentSection = '';
        const headerHeight = document.querySelector('.main-header').offsetHeight;
        document.querySelectorAll('section').forEach(section => {
            const sectionTop = section.offsetTop - headerHeight - 50; // Desplazamiento para el encabezado fijo y un buffer
            const sectionHeight = section.clientHeight;
            if (pageYOffset >= sectionTop && pageYOffset < sectionTop + sectionHeight) {
                currentSection = section.getAttribute('id');
            }
        });

        navLinks.forEach(link => {
            link.classList.remove('active');
            if (link.getAttribute('href').includes(currentSection)) {
                link.classList.add('active');
            }
        });
    });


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

    const auths = document.querySelectorAll('.auth-panel');
    const btnLogin = document.getElementById('switchToRegisterBtn');
    const btnRegister = document.getElementById('switchToLoginBtn');


    btnLogin.addEventListener("click", () => {
        auths.forEach((panel) => {
            if(panel.classList.contains('left')){
                panel.classList.remove('left');
            }else{
                panel.classList.add('left');
            }
        })
    })

    btnRegister.addEventListener("click", () => {
        auths.forEach((panel) => {
            if(panel.classList.contains('left')){
                panel.classList.remove('left');
            }else{
                panel.classList.add('left');
            }
        })
    })

    const closeMessage = document.querySelectorAll('.close-message');
    const containerMessage = document.querySelector('.message');

    closeMessage.forEach((button) => {
        button.addEventListener('click', () => {
            containerMessage.classList.add('opacity');
        })
    })

});