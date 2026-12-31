const form = document.querySelector('#registration');
const date = document.querySelector('#date');
const today = new Date();
const localDate = [today.getFullYear(), String(today.getMonth()+1).padStart(2,'0'), String(today.getDate()).padStart(2,'0')].join('-');
date.min = localDate;
form.addEventListener('submit', event => {
  event.preventDefault();
  document.querySelector('#status').textContent = 'Registration validated successfully. Demo only — no data was sent.';
});
form.addEventListener('input', () => { document.querySelector('#status').textContent = ''; });
