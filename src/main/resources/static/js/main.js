// // ===== Scroll to top button =====
// document.addEventListener('DOMContentLoaded', () => {
//     const scrollTopBtn = document.querySelector('.scroll-top');
//
//     if (scrollTopBtn) {
//         window.addEventListener('scroll', () => {
//             if (window.scrollY > 400) {
//                 scrollTopBtn.classList.add('visible');
//             } else {
//                 scrollTopBtn.classList.remove('visible');
//             }
//         });
//
//         scrollTopBtn.addEventListener('click', () => {
//             window.scrollTo({top: 0, behavior: 'smooth'});
//         });
//     }
//
//     // ===== Fade-in animations on scroll =====
//     const fadeElements = document.querySelectorAll('.fade-in');
//
//     const observer = new IntersectionObserver((entries) => {
//         entries.forEach((entry, index) => {
//             if (entry.isIntersecting) {
//                 setTimeout(() => {
//                     entry.target.classList.add('visible');
//                 }, index * 100);
//                 observer.unobserve(entry.target);
//             }
//         });
//     }, {threshold: 0.1, rootMargin: '0px 0px -50px 0px'});
//
//     fadeElements.forEach(el => observer.observe(el));
//
//     // ===== Mobile menu toggle =====
//     const menuBtn = document.querySelector('.menu-btn');
//     const nav = document.querySelector('.nav');
//
//     if (menuBtn && nav) {
//         menuBtn.addEventListener('click', () => {
//             nav.classList.toggle('nav-open');
//             menuBtn.classList.toggle('menu-open');
//         });
//     }
//
//     // ===== Search functionality =====
//     const searchInput = document.querySelector('.search-bar input');
//     if (searchInput) {
//         searchInput.addEventListener('keypress', (e) => {
//             if (e.key === 'Enter') {
//                 const query = searchInput.value.trim();
//                 if (query) {
//                     alert('Поиск: ' + query);
//                 }
//             }
//         });
//     }
//
//     // ===== Favorite buttons =====
//     document.querySelectorAll('.product-favorite').forEach(btn => {
//         btn.addEventListener('click', (e) => {
//             e.preventDefault();
//             e.stopPropagation();
//             btn.classList.toggle('favorited');
//             if (btn.classList.contains('favorited')) {
//                 btn.innerHTML = '❤️';
//                 btn.style.color = '#E53935';
//             } else {
//                 btn.innerHTML = '🤍';
//                 btn.style.color = '';
//             }
//         });
//     });
//
//     // ===== Filter chips =====
//     document.querySelectorAll('.filter-chip').forEach(chip => {
//         chip.addEventListener('click', () => {
//             chip.classList.toggle('active');
//         });
//     });
//
//     // ===== Smooth scroll for nav links =====
//     document.querySelectorAll('a[href^="#"]').forEach(anchor => {
//         anchor.addEventListener('click', (e) => {
//             const targetId = anchor.getAttribute('href');
//             if (targetId && targetId !== '#') {
//                 const target = document.querySelector(targetId);
//                 if (target) {
//                     e.preventDefault();
//                     target.scrollIntoView({behavior: 'smooth', block: 'start'});
//                 }
//             }
//         });
//     });
//
//     // ===== Cart counter animation =====
//     const addToCartButtons = document.querySelectorAll('.btn-add-cart');
//     const cartBadge = document.querySelector('.cart-badge');
//     let cartCount = 0;
//
//     addToCartButtons.forEach(btn => {
//         btn.addEventListener('click', (e) => {
//             e.preventDefault();
//             cartCount++;
//             if (cartBadge) {
//                 cartBadge.textContent = cartCount;
//                 cartBadge.style.display = 'flex';
//                 cartBadge.classList.add('pulse');
//                 setTimeout(() => cartBadge.classList.remove('pulse'), 300);
//             }
//             btn.textContent = '✓ Добавлено';
//             btn.style.background = '#4CAF50';
//             setTimeout(() => {
//                 btn.textContent = 'В корзину';
//                 btn.style.background = '';
//             }, 1500);
//         });
//     });
//
//     // ===== Image lazy loading fallback =====
//     document.querySelectorAll('img[data-src]').forEach(img => {
//         img.src = img.dataset.src;
//     });
//
//     // ===== Auth modal (centered): sign-in / sign-up / google oauth =====
//     function initAuthForm(authForm) {
//         if (!authForm || authForm.dataset._authInitialized) return;
//         authForm.dataset._authInitialized = '1';
//
//         // Кнопки переключения режима находятся рядом с формой (в модалке/карточке), а не внутри формы
//         const modeToggleBtns = (authForm.closest('#auth-modal, .auth-card') || document).querySelectorAll('.auth-mode-btn');
//         const fullnameRow = authForm.querySelector('.form-row-fullname');
//         const scope = authForm.closest('#auth-modal, .auth-card') || document;
//         const submitBtn = scope.querySelector('#auth-submit') || authForm.querySelector('button[type="submit"]');
//         const errorEl = authForm.querySelector('[data-auth-error]');
//         const successEl = authForm.querySelector('[data-auth-success]');
//         const titleEl = scope.querySelector('#auth-title, h2#auth-title');
//         const googleBtn = scope.querySelector('#google-oauth');
//
//         function setMode(mode) {
//             const isSignup = mode === 'signup';
//             if (fullnameRow) {
//                 fullnameRow.style.display = isSignup ? '' : 'none';
//                 const inp = fullnameRow.querySelector('input');
//                 if (inp) inp.required = isSignup;
//             }
//             if (submitBtn) submitBtn.textContent = isSignup ? 'Регистрация по паролю' : 'Войти';
//             if (titleEl) titleEl.textContent = isSignup ? 'Регистрация' : 'Войти';
//             if (googleBtn) googleBtn.textContent = isSignup ? 'Регистрация через Google' : 'Вход через Google';
//             authForm.dataset.mode = mode;
//             const scope = authForm.closest('#auth-modal, .auth-card') || document;
//             scope.querySelectorAll('.auth-mode-btn').forEach(b => b.classList.toggle('active', b.dataset.mode === mode));
//             if (errorEl) errorEl.style.display = 'none';
//             if (successEl) successEl.style.display = 'none';
//         }
//
//         setMode(authForm.dataset.mode || 'signin');
//
//         modeToggleBtns.forEach(btn => {
//             btn.addEventListener('click', (e) => {
//                 e.preventDefault();
//                 setMode(btn.dataset.mode);
//             });
//         });
//
//         authForm.addEventListener('submit', async (e) => {
//             e.preventDefault();
//             if (errorEl) errorEl.style.display = 'none';
//             if (successEl) successEl.style.display = 'none';
//
//             const mode = authForm.dataset.mode || 'signin';
//             const fullname = authForm.querySelector('[name="fullname"]')?.value?.trim() || '';
//             const email = authForm.querySelector('[name="email"]')?.value?.trim() || '';
//             const telephoneNumber = authForm.querySelector('[name="telephoneNumber"]')?.value?.trim() || '';
//             const password = authForm.querySelector('[name="password"]')?.value || '';
//
//             // OpenAPI: UserDto { fullname, password, email, telephoneNumber }
//             // Требование: регистрация через email+password+telephone_number (+ fullname оставляем как обязательное для UX)
//             if (mode === 'signin') {
//                 // login endpoint нет в OpenAPI, поэтому парольный вход не делаем
//                 if (errorEl) {
//                     errorEl.textContent = 'Вход по паролю пока не доступен: на backend нет endpoint для login. Используйте Google OAuth или переключитесь на регистрацию.';
//                     errorEl.style.display = 'block';
//                 }
//                 return;
//             }
//
//             // signup: регистрация по паролю
//             if (!fullname || !email || !password || !telephoneNumber) {
//                 if (errorEl) {
//                     errorEl.textContent = 'Для регистрации по паролю заполните: ФИО, Email, Телефон и Пароль.';
//                     errorEl.style.display = 'block';
//                 }
//                 return;
//             }
//
//             const payload = { fullname, email, telephoneNumber, password };
//
//             try {
//                 const resp = await fetch('/api/registration/register-with-password', {
//                     method: 'POST',
//                     headers: { 'Content-Type': 'application/json' },
//                     body: JSON.stringify(payload)
//                 });
//
//                 if (!resp.ok) {
//                     let msg = `Ошибка ${resp.status}`;
//                     try {
//                         const t = await resp.text();
//                         const j = JSON.parse(t);
//                         msg = j.message || j.error || t || msg;
//                     } catch (_) {}
//                     if (errorEl) {
//                         errorEl.textContent = msg;
//                         errorEl.style.display = 'block';
//                     }
//                     return;
//                 }
//
//                 const data = await resp.json();
//                 if (data?.jwt) {
//                     try { localStorage.setItem('jwt', data.jwt); } catch (_) {}
//                 }
//
//                 if (successEl) {
//                     successEl.textContent = 'Регистрация успешна.';
//                     successEl.style.display = 'block';
//                 }
//                 setTimeout(() => { window.location.href = '/'; }, 700);
//             } catch (_) {
//                 if (errorEl) {
//                     errorEl.textContent = 'Сервер недоступен. Попробуйте позже.';
//                     errorEl.style.display = 'block';
//                 }
//             }
//         });
//     }
//
//     function initAuthModal() {
//         const modal = document.getElementById('auth-modal');
//         if (!modal) return;
//
//         const openers = document.querySelectorAll('[data-auth-open]');
//         const closers = modal.querySelectorAll('[data-auth-close]');
//         const form = modal.querySelector('.auth-form');
//
//         if (form) initAuthForm(form);
//
//         const openModal = (mode) => {
//             if (form && mode) {
//                 const btn = modal.querySelector(`.auth-mode-btn[data-mode="${mode}"]`);
//                 if (btn) btn.click();
//             }
//             modal.style.display = 'block';
//             document.body.style.overflow = 'hidden';
//         };
//
//         const closeModal = () => {
//             modal.style.display = 'none';
//             document.body.style.overflow = '';
//         };
//
//         openers.forEach(opener => {
//             opener.addEventListener('click', (e) => {
//                 if (!modal) return;
//                 e.preventDefault();
//                 openModal(opener.dataset.authMode || 'signin');
//             });
//         });
//
//         closers.forEach(c => c.addEventListener('click', closeModal));
//
//         document.addEventListener('keydown', (e) => {
//             if (e.key === 'Escape' && modal.style.display !== 'none') {
//                 closeModal();
//             }
//         });
//     }
//
//     function initStandaloneAuthForms() {
//         // login.html / registration.html
//         const forms = document.querySelectorAll('form#auth-form, form#registration-form');
//         forms.forEach(f => {
//             // Переназначаем контейнеры сообщений, если они заданы через id
//             const errorEl = f.querySelector('[data-auth-error]') || document.getElementById('auth-error') || document.getElementById('reg-error');
//             const successEl = f.querySelector('[data-auth-success]') || document.getElementById('auth-success') || document.getElementById('reg-success');
//
//             if (errorEl && !errorEl.hasAttribute('data-auth-error')) errorEl.setAttribute('data-auth-error', '');
//             if (successEl && !successEl.hasAttribute('data-auth-success')) successEl.setAttribute('data-auth-success', '');
//
//             // Кнопки переключения режима находятся рядом (в родителе)
//             const modeBtns = f.parentElement ? f.parentElement.querySelectorAll('.auth-mode-btn') : [];
//             modeBtns.forEach(b => {
//                 if (!b.dataset.mode && b.getAttribute('data-mode')) b.dataset.mode = b.getAttribute('data-mode');
//             });
//
//             // Если это registration-form — фиксируем signup
//             if (f.id === 'registration-form') {
//                 f.dataset.mode = 'signup';
//             }
//
//             // Если это auth-form на странице login — оставляем возможность переключения
//             initAuthForm(f);
//         });
//     }
//
//     initAuthModal();
//     initStandaloneAuthForms();
//
//     console.log('🏠 МебКух — сайт загружен!');
// });
