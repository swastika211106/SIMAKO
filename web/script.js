// Fungsi dasar untuk UI interaction

document.addEventListener('DOMContentLoaded', () => {
    // Menu Sidebar Active State
    const menuItems = document.querySelectorAll('.menu-item');
    
    menuItems.forEach(item => {
        item.addEventListener('click', (e) => {
            // Remove active from all
            menuItems.forEach(i => i.classList.remove('active'));
            // Add to clicked
            item.classList.add('active');
        });
    });

    // Notifikasi Icon click
    const btnIcons = document.querySelectorAll('.btn-icon');
    btnIcons.forEach(btn => {
        btn.addEventListener('click', () => {
            const iconType = btn.querySelector('i').classList.contains('bx-bell') ? 'Notifikasi' : 'Pencarian';
            console.log(iconType + ' diklik');
            // Dalam implementasi asli bisa memunculkan dropdown
        });
    });
});
