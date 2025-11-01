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

    const closeMessage = document.querySelectorAll('.close-message');
    const containerMessage = document.querySelector('.message');

    closeMessage.forEach((button) => {
        button.addEventListener('click', () => {
            containerMessage.classList.add('opacity');
        })
    })

     const productsGrid = document.querySelector('.products-grid');
        const cartItemsElement = document.getElementById('cart-items');
        const totalPriceElement = document.getElementById('total-price');

        let cart = [];

        productsGrid.addEventListener('click', function (e) {
            if (e.target.closest('.add-to-cart-btn')) {
                const productCard = e.target.closest('.product-card');
                const id = productCard.dataset.id;
                const name = productCard.dataset.name;
                const image = productCard.dataset.image;
                const price = parseFloat(productCard.dataset.price);

                const existingProduct = cart.find(item => item.id === id);

                if (existingProduct) {
                    existingProduct.quantity++;
                } else {
                    cart.push({
                        id,
                        name,
                        image,
                        price,
                        quantity: 1
                    });
                }

                renderCart();
            }
        });

        function renderCart() {
            cartItemsElement.innerHTML = ''; // Limpia el contenido actual del carrito

            let total = 0; // Inicializa el total del carrito

            if (cart.length === 0) {
                // Mostrar un mensaje si el carrito está vacío
                cartItemsElement.innerHTML = '<li class="empty-cart-message">Tu carrito está vacío. ¡Añade algunos juguetes!</li>';
                totalPriceElement.textContent = '0.00';
                return;
            }

            cart.forEach(product => {
                total += product.price * product.quantity;

                const li = document.createElement('li');
                li.classList.add('cart-item');

                li.innerHTML = `
                <img src="${product.image}" alt="${product.name}" class="cart-item-image">
                <div class="cart-item-details">
                    <span class="cart-item-name">${product.name}</span>
                    <span class="cart-item-price">S/ ${product.price.toFixed(2)}</span>
                </div>
                <div class="cart-item-actions">
                    <button class="quantity-btn decrease-quantity-btn" data-id="${product.id}">-</button>
                    <span class="cart-item-quantity" name="cantidadProducto">${product.quantity}</span>
                    <button class="quantity-btn increase-quantity-btn" data-id="${product.id}">+</button>
                    <button class="delete-item-btn" data-id="${product.id}"><i class="fa-solid fa-trash"></i></button>
                    <input type="hidden" name="idProducto" value="${product.id}">
                    <input type="hidden" name="cantidadProducto" value="${product.quantity}">
                </div>
            `;
                cartItemsElement.appendChild(li);
            });

            totalPriceElement.textContent = total.toFixed(2);
        }

        // Event Listener para aumentar, disminuir o eliminar productos del carrito
        cartItemsElement.addEventListener('click', function (e) {
            const target = e.target;
            const productId = target.dataset.id || target.closest('button')?.dataset.id; // Obtener el ID del producto

            if (!productId) return; // Si no hay un ID, salir

            // Aumentar cantidad
            if (target.classList.contains('increase-quantity-btn')) {
                const product = cart.find(item => item.id === productId);
                if (product) {
                    product.quantity++;
                    renderCart();
                }
            }
            // Disminuir cantidad
            else if (target.classList.contains('decrease-quantity-btn')) {
                const product = cart.find(item => item.id === productId);
                if (product && product.quantity > 1) {
                    product.quantity--;
                    renderCart();
                } else if (product && product.quantity === 1) {
                    // Si la cantidad es 1 y se disminuye, eliminar el producto
                    cart = cart.filter(item => item.id !== productId);
                    renderCart();
                }
            }
            // Eliminar producto
            else if (target.classList.contains('delete-item-btn') || target.closest('.delete-item-btn')) {
                // Asegurarse de que el click sea en el botón o en su icono
                cart = cart.filter(item => item.id !== productId);
                renderCart();
            }
        });


});