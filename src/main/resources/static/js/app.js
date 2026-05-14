const modal = document.getElementById('txnModal');
const addBtn = document.getElementById('addTxnBtn');
const closeBtn = document.getElementById('closeModalBtn');
const form = document.getElementById('txnForm');
const categorySelect = document.getElementById('category');

const incomeCategories = ['Salary', 'Freelance', 'Investments', 'Other Income'];
const expenseCategories = ['Food & Dining', 'Rent', 'Utilities', 'Transportation', 'Entertainment', 'Shopping', 'Other Expense'];

// Open Modal for Add
addBtn.addEventListener('click', () => {
    form.reset();
    document.getElementById('txnId').value = '';
    document.getElementById('modalTitle').innerText = 'New Transaction';
    document.getElementById('date').valueAsDate = new Date();
    document.getElementById('typeExpense').checked = true; // default
    updateCategoryOptions();
    modal.classList.add('active');
});

// Close Modal
closeBtn.addEventListener('click', () => modal.classList.remove('active'));

// Handle Type Toggle
document.querySelectorAll('input[name="type"]').forEach(radio => {
    radio.addEventListener('change', updateCategoryOptions);
});

function updateCategoryOptions(selectedValue) {
    const typeObj = document.querySelector('input[name="type"]:checked');
    const type = typeObj ? typeObj.value : 'expense';
    const cats = type === 'income' ? incomeCategories : expenseCategories;
    categorySelect.innerHTML = cats.map(c => `<option value="${c}" ${c === selectedValue ? 'selected' : ''}>${c}</option>`).join('');
}

// Edit Modal
document.querySelectorAll('.edit-txn-btn').forEach(btn => {
    btn.addEventListener('click', (e) => {
        const btnElem = e.currentTarget;
        document.getElementById('txnId').value = btnElem.dataset.id;
        document.getElementById('modalTitle').innerText = 'Edit Transaction';
        
        if (btnElem.dataset.type === 'income') {
            document.getElementById('typeIncome').checked = true;
        } else {
            document.getElementById('typeExpense').checked = true;
        }
        
        document.getElementById('title').value = btnElem.dataset.title;
        document.getElementById('amount').value = btnElem.dataset.amount;
        document.getElementById('date').value = btnElem.dataset.date;
        
        updateCategoryOptions(btnElem.dataset.category);
        modal.classList.add('active');
    });
});

// Filtering
document.querySelectorAll('.filter-btn').forEach(btn => {
    btn.addEventListener('click', (e) => {
        document.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
        e.target.classList.add('active');
        const filter = e.target.getAttribute('data-filter');
        
        document.querySelectorAll('.txn-row').forEach(row => {
            if (filter === 'all' || row.classList.contains(`filter-${filter}`)) {
                row.style.display = '';
            } else {
                row.style.display = 'none';
            }
        });
    });
});

// Init
document.addEventListener('DOMContentLoaded', () => {
    // Initial category population just in case
    if (!document.getElementById('txnId').value) {
        updateCategoryOptions();
    }
    
    // Init Charts
    if (window.chartData) {
        renderCharts(window.chartData.totalIncome, window.chartData.totalExpense, window.chartData.expenseByCategory);
    }
});
