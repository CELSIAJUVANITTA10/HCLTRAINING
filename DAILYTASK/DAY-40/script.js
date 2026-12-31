const form = document.querySelector('#form');
const date = document.querySelector('#date');
const now = new Date();
date.min = `${now.getFullYear()}-${String(now.getMonth()+1).padStart(2,'0')}-${String(now.getDate()).padStart(2,'0')}`;
const modal = new bootstrap.Modal(document.querySelector('#confirmation'));
form.addEventListener('submit', event => {
  event.preventDefault();
  form.classList.add('was-validated');
  if (!form.checkValidity()) {
    const invalid = form.querySelector(':invalid');
    if (invalid) invalid.focus();
    return;
  }
  const data = new FormData(form);
  document.querySelector('#summary').textContent = `Session: ${data.get('session')} · ${data.get('date')} · ${data.get('mode')}`;
  modal.show();
});
