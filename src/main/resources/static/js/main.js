// ===== Scroll to top button =====
document.addEventListener('DOMContentLoaded', () => {
    const scrollTopBtn = document.querySelector('.scroll-top');

    if (scrollTopBtn) {
        window.addEventListener('scroll', () => {
            if (window.scrollY > 400) {
                scrollTopBtn.classList.add('visible');
            } else {
                scrollTopBtn.classList.remove('visible');
            }
        });

        scrollTopBtn.addEventListener('click', () => {
            window.scrollTo({top: 0, behavior: 'smooth'});
        });
    }

    // ===== Fade-in animations on scroll =====
    const fadeElements = document.querySelectorAll('.fade-in');

    const observer = new IntersectionObserver((entries) => {
        entries.forEach((entry, index) => {
            if (entry.isIntersecting) {
                setTimeout(() => {
                    entry.target.classList.add('visible');
                }, index * 100);
                observer.unobserve(entry.target);
            }
        });
    }, {threshold: 0.1, rootMargin: '0px 0px -50px 0px'});

    fadeElements.forEach(el => observer.observe(el));

    // ===== Mobile menu toggle =====
    const menuBtn = document.querySelector('.menu-btn');
    const nav = document.querySelector('.nav');

    if (menuBtn && nav) {
        menuBtn.addEventListener('click', () => {
            nav.classList.toggle('nav-open');
            menuBtn.classList.toggle('menu-open');
        });
    }

    // ===== Search functionality =====
    const searchInput = document.querySelector('.search-bar input');
    if (searchInput) {
        searchInput.addEventListener('keypress', (e) => {
            if (e.key === 'Enter') {
                const query = searchInput.value.trim();
                if (query) {
                    alert('Поиск: ' + query);
                }
            }
        });
    }

    // ===== Favorite buttons =====
    document.querySelectorAll('.product-favorite').forEach(btn => {
        btn.addEventListener('click', (e) => {
            e.preventDefault();
            e.stopPropagation();
            btn.classList.toggle('favorited');
            if (btn.classList.contains('favorited')) {
                btn.innerHTML = '❤️';
                btn.style.color = '#E53935';
            } else {
                btn.innerHTML = '🤍';
                btn.style.color = '';
            }
        });
    });

    // ===== Filter chips =====
    document.querySelectorAll('.filter-chip').forEach(chip => {
        chip.addEventListener('click', () => {
            chip.classList.toggle('active');
        });
    });

    // ===== Smooth scroll for nav links =====
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', (e) => {
            const targetId = anchor.getAttribute('href');
            if (targetId && targetId !== '#') {
                const target = document.querySelector(targetId);
                if (target) {
                    e.preventDefault();
                    target.scrollIntoView({behavior: 'smooth', block: 'start'});
                }
            }
        });
    });

    // ===== Cart counter animation =====
    const addToCartButtons = document.querySelectorAll('.btn-add-cart');
    const cartBadge = document.querySelector('.cart-badge');
    let cartCount = 0;

    addToCartButtons.forEach(btn => {
        btn.addEventListener('click', (e) => {
            e.preventDefault();
            cartCount++;
            if (cartBadge) {
                cartBadge.textContent = cartCount;
                cartBadge.style.display = 'flex';
                cartBadge.classList.add('pulse');
                setTimeout(() => cartBadge.classList.remove('pulse'), 300);
            }
            btn.textContent = '✓ Добавлено';
            btn.style.background = '#4CAF50';
            setTimeout(() => {
                btn.textContent = 'В корзину';
                btn.style.background = '';
            }, 1500);
        });
    });

    // ===== Image lazy loading fallback =====
    document.querySelectorAll('img[data-src]').forEach(img => {
        img.src = img.dataset.src;
    });

    console.log('🏠 МебКух — сайт загружен!');
});

