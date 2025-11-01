document.addEventListener('DOMContentLoaded', () => {
    const profileTrigger = document.getElementById('profile-trigger');
    const profileDropdown = document.getElementById('profile-dropdown');
    const hamburgerMenu = document.querySelector('.hamburger-menu');
    const navList = document.querySelector('.nav-list');

    if (profileTrigger && profileDropdown) {
        profileTrigger.addEventListener('click', (e) => {
            e.preventDefault();
            profileDropdown.classList.toggle('show');
            const hideDropdown = (event) => {
                if (!profileDropdown.contains(event.target) && !profileTrigger.contains(event.target)) {
                    profileDropdown.classList.remove('show');
                    document.removeEventListener('click', hideDropdown);
                }
            };
            document.addEventListener('click', hideDropdown);
        });
    }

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

    const createProductModal = document.getElementById('createModal');
            const openProductModalBtn = document.getElementById('active-form'); // Necesitas un botón en tu dashboard con este ID
            const closeProductModalBtns = createProductModal.querySelectorAll('.close-modal-btn');

            function openModal(modal) {
                modal.classList.add('show');
                // Para que se pueda cerrar con la tecla 'Esc'
                document.addEventListener('keydown', handleEscapeKey);
            }

            function closeModal(modal) {
                modal.classList.remove('show');
                document.removeEventListener('keydown', handleEscapeKey);
            }

            // Manejar la tecla 'Escape'
            function handleEscapeKey(event) {
                if (event.key === 'Escape') {
                    closeModal(createProductModal); // Cierra el modal de producto
                    // closeModal(createClientModal); // Si tienes más, cierra otros también
                }
            }

            if (openProductModalBtn) {
                openProductModalBtn.addEventListener('click', () => {
                    openModal(createProductModal);
                });
            }

            closeProductModalBtns.forEach(btn => {
                btn.addEventListener('click', () => {
                    closeModal(createProductModal);
                });
            });

            // Cerrar el modal de producto haciendo clic fuera del contenido
            createProductModal.addEventListener('click', (event) => {
                if (event.target === createProductModal) {
                    closeModal(createProductModal);
                }
            });
});