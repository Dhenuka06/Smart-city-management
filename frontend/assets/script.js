/* frontend/assets/script.js */

/**
 * Handles application logout:
 * 1. Clears local storage (session data/token).
 * 2. Redirects explicitly to the login page (index.html).
 */
function logout() {
    // 1. Clear user session data (token, role, etc.)
    localStorage.clear();

    // 2. FIX: Redirect to the index page for re-authentication
    window.location.href = 'index.html';
}

/**
 * Handles navigation from detail pages back to the dashboard.
 */
function goBack() {
    // FIX: Navigates the browser directly to the dashboard.html file
    window.location.href = 'dashboard.html';
}

/**
 * Fetches and displays demo data for a given section.
 * This function is intended to be called from the dedicated detail pages.
 * @param {string} section The name of the section (e.g., 'traffic').
 * @param {string} elementId The ID of the container element (e.g., 'trafficData').
 * @param {string[]} demoArray Array of data strings.
 * @param {string} icon Emoji icon for list items.
 */
function fetchDemoData (section, elementId, demoArray, icon) {
    const el = document.getElementById(elementId);
    if (!el) return;

    // Add a loading indicator immediately
    el.innerHTML = '<em style="color: var(--text-secondary); ">Fetching latest data...</em>';

    // Simulate API delay
    setTimeout( () => {
        if (demoArray.length === 0) {
            el.innerHTML = `<p style="color: var(--text-secondary);">No ${section} data records found.</p>`;
            return;
        }

        // Populate the content with enhanced styling (Updated for Shibuya theme)
        el.innerHTML = demoArray.map(item =>
            `<div style="margin:10px 0; padding: 12px 18px; background:rgba(0, 0, 0, 0.4); /* Dark background for data item */ border-radius:10px; border-left: 3px solid var(--neon-pink); /* Neon stripe accent */ box-shadow: 0 1px 8px 0 rgba(0, 255, 255, 0.15); color: var(--text-primary); /* Light text color for contrast */ ">
                ${icon ? `<span style="font-size:1.12em; vertical-align:middle;margin-right: 8px; color: var(--neon-blue);"> ${icon} </span>` : ""} ${item}
            </div>`
        ).join('');
    }, 600 + Math.random()*400);
}

// Data Arrays are now defined here to be accessible by all detail pages.

const trafficDemoData = [
    "Signal at Main St: Green | 62 vehicles | Congestion: Low",
    "Signal at Central Ave: Red | 110 vehicles | Congestion: High",
    "Signal at Oak Blvd: Yellow | 40 vehicles | Congestion: Medium"
];

const wasteDemoData = [
    "Garbage truck dispatched to Sector 3 | Status: Open",
    "Complaint: Missed pickup at River Rd | Status: Pending",
    "All bins in Downtown | Status: Collected"
];

const utilityDemoData = [
    "Electricity: 312 kWh used | 280 billed | Paid: Yes",
    "Water: 8k L used | 120 billed | Paid: No",
    "Next bill generation: 31 Oct 2025"
];

const citizenDemoData = [
    "Complaint: Streetlight not working at Park Ave | Status: Open",
    "Helpdesk: Query about online bill payment | Status: Responded",
    "E-Service: New water connection request | Status: Pending"
];

const adminDemoData = [
    "Traffic logs today: 174",
    "Waste complaints this week: 12",
    "New utility bills generated: 95",
    "Open citizen service requests: 7",
    "System running smoothly. No critical alerts."
];

// Removed section-specific data fetching calls from this file.