const menuToggle = document.querySelector(".menu-toggle");
const siteNav = document.querySelector(".site-nav");
const navLinks = document.querySelectorAll(".site-nav a");
const sections = document.querySelectorAll("main section[id]");
const revealItems = document.querySelectorAll(".reveal");
const yearEl = document.getElementById("year");

if (yearEl) {
    yearEl.textContent = new Date().getFullYear();
}

if (menuToggle && siteNav) {
    menuToggle.addEventListener("click", () => {
        const isOpen = siteNav.classList.toggle("open");
        menuToggle.setAttribute("aria-expanded", String(isOpen));
    });
}

navLinks.forEach((link) => {
    link.addEventListener("click", () => {
        if (siteNav && siteNav.classList.contains("open")) {
            siteNav.classList.remove("open");
            menuToggle.setAttribute("aria-expanded", "false");
        }
    });
});

const sectionObserver = new IntersectionObserver(
    (entries) => {
        entries.forEach((entry) => {
            if (!entry.isIntersecting) {
                return;
            }

            revealItems.forEach((item) => {
                const rect = item.getBoundingClientRect();
                if (rect.top < window.innerHeight - 60) {
                    item.classList.add("visible");
                }
            });
        });
    },
    {
        threshold: 0.2
    }
);

sections.forEach((section) => sectionObserver.observe(section));

const activeNavObserver = new IntersectionObserver(
    (entries) => {
        entries.forEach((entry) => {
            if (!entry.isIntersecting) {
                return;
            }

            const id = entry.target.getAttribute("id");
            navLinks.forEach((link) => {
                const isMatch = link.getAttribute("href") === `#${id}`;
                link.classList.toggle("active", isMatch);
            });
        });
    },
    {
        rootMargin: "-35% 0px -55% 0px"
    }
);

sections.forEach((section) => activeNavObserver.observe(section));

window.addEventListener("load", () => {
    revealItems.forEach((item, index) => {
        setTimeout(() => {
            item.classList.add("visible");
        }, 80 * index);
    });
});
