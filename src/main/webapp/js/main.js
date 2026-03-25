document.querySelectorAll('[data-confirm]').forEach(el => {
    el.addEventListener('click', e => {
        if (!confirm(el.dataset.confirm)) e.preventDefault();
    });
});

const orderForm = document.getElementById('orderForm');
if (orderForm) {
    orderForm.addEventListener('submit', e => {
        const qty = parseInt(document.getElementById('orderQty').value);
        const max = parseInt(document.getElementById('orderQty').max);
        if (isNaN(qty) || qty < 1) {
            e.preventDefault();
            alert('Введите корректное количество');
        } else if (qty > max) {
            e.preventDefault();
            alert('Недостаточно товара на складе (всего: ' + max + ')');
        }
    });
}
