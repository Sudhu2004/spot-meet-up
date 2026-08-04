// SpotMeetup app.js

// Global copy-to-clipboard
function copyText(text) {
  navigator.clipboard.writeText(text).then(() => {
    const btn = event?.target?.closest('button');
    if (btn) {
      const icon = btn.querySelector('i');
      if (icon) {
        const orig = icon.className;
        icon.className = 'bi bi-check text-success';
        setTimeout(() => icon.className = orig, 2000);
      }
    }
  }).catch(() => {
    // Fallback for older browsers
    const el = document.createElement('textarea');
    el.value = text;
    document.body.appendChild(el);
    el.select();
    document.execCommand('copy');
    document.body.removeChild(el);
  });
}

// Auto-dismiss flash alerts after 5 seconds
document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.alert.fade.show').forEach(alert => {
    setTimeout(() => {
      const bsAlert = new bootstrap.Alert(alert);
      bsAlert.close();
    }, 5000);
  });
});
