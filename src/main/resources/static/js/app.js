const modal = document.getElementById('txnModal');
const addBtn = document.getElementById('addTxnBtn');
const closeBtn = document.getElementById('closeModalBtn');
const form = document.getElementById('txnForm');
const categorySelect = document.getElementById('category');

const incomeCategories = ['Salary', 'Freelance', 'Investments', 'Other Income'];
const expenseCategories = ['Food & Dining', 'Rent', 'Utilities', 'Transportation', 'Entertainment', 'Shopping', 'Other Expense'];

// Open Modal
addBtn.addEventListener('click', () => {
    form.reset();
    document.getElementById('txnId').value = '';
    document.getElementById('modalTitle').innerText = 'New Transaction';
    document.getElementById('date').valueAsDate = new Date();
    updateCategoryOptions();
    modal.classList.add('active');
});

// Close Modal
closeBtn.addEventListener('click', () => modal.classList.remove('active'));

// Handle Type Toggle
document.querySelectorAll('input[name="type"]').forEach(radio => {
    radio.addEventListener('change', updateCategoryOptions);
});

function updateCategoryOptions() {
    const type = document.querySelector('input[name="type"]:checked').value;
    const cats = type === 'income' ? incomeCategories : expenseCategories;
    categorySelect.innerHTML = cats.map(c => `<option value="${c}">${c}</option>`).join('');
}

// Fetch and render dashboard
async function fetchDashboard() {
    try {
        const res = await fetch('/api/dashboard/summary');
        const data = await res.json();
        
        document.getElementById('totalIncome').innerText = `₹${data.totalIncome.toFixed(2)}`;
        document.getElementById('totalExpense').innerText = `₹${data.totalExpense.toFixed(2)}`;
        document.getElementById('totalBalance').innerText = `₹${data.totalBalance.toFixed(2)}`;
        
        renderCharts(data.totalIncome, data.totalExpense, data.expenseByCategory);
    } catch (e) { console.error("Error fetching dashboard", e); }
}

// Fetch and render transactions
let currentFilter = 'all';

async function fetchTransactions() {
    try {
        const res = await fetch('/api/transactions');
        let txns = await res.json();
        
        if (currentFilter !== 'all') {
            txns = txns.filter(t => t.type === currentFilter);
        }

        const tbody = document.getElementById('transactionList');
        const emptyState = document.getElementById('emptyState');
        
        tbody.innerHTML = '';
        if(txns.length === 0) {
            emptyState.classList.remove('hidden');
        } else {
            emptyState.classList.add('hidden');
            txns.forEach(txn => {
                const isIncome = txn.type === 'income';
                const sign = isIncome ? '+' : '-';
                const amountClass = isIncome ? 'txn-income' : 'txn-expense';
                
                tbody.innerHTML += `
                    <tr>
                        <td><strong>${txn.title}</strong></td>
                        <td><span class="category-badge">${txn.category || '-'}</span></td>
                        <td>${txn.date}</td>
                        <td class="${amountClass}">${sign}₹${txn.amount.toFixed(2)}</td>
                        <td style="display: flex; gap: 5px;">
                            <button class="icon-btn" onclick="editTxn(${txn.id})"><i class="ph ph-pencil-simple"></i></button>
                            <button class="icon-btn" onclick="deleteTxn(${txn.id})"><i class="ph ph-trash"></i></button>
                        </td>
                    </tr>
                `;
            });
        }
    } catch (e) { console.error("Error fetching transactions", e); }
}

// Form Submit
form.addEventListener('submit', async (e) => {
    e.preventDefault();
    const id = document.getElementById('txnId').value;
    const txn = {
        type: document.querySelector('input[name="type"]:checked').value,
        title: document.getElementById('title').value,
        amount: parseFloat(document.getElementById('amount').value),
        date: document.getElementById('date').value,
        category: document.getElementById('category').value
    };

    const method = id ? 'PUT' : 'POST';
    const url = id ? `/api/transactions/${id}` : '/api/transactions';

    await fetch(url, {
        method: method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(txn)
    });

    modal.classList.remove('active');
    fetchDashboard();
    fetchTransactions();
});

// Delete
window.deleteTxn = async (id) => {
    if(confirm('Delete this transaction?')) {
        await fetch(`/api/transactions/${id}`, { method: 'DELETE' });
        fetchDashboard();
        fetchTransactions();
    }
};

// Edit
window.editTxn = async (id) => {
    try {
        const res = await fetch('/api/transactions');
        const txns = await res.json();
        const txn = txns.find(t => t.id === id);
        
        if (txn) {
            document.getElementById('txnId').value = txn.id;
            document.getElementById('modalTitle').innerText = 'Edit Transaction';
            
            if (txn.type === 'income') {
                document.getElementById('typeIncome').checked = true;
            } else {
                document.getElementById('typeExpense').checked = true;
            }
            updateCategoryOptions();
            
            document.getElementById('title').value = txn.title;
            document.getElementById('amount').value = txn.amount;
            document.getElementById('date').value = txn.date;
            document.getElementById('category').value = txn.category;
            
            modal.classList.add('active');
        }
    } catch (e) { console.error("Error fetching transaction for edit", e); }
};

// Filtering
document.querySelectorAll('.filter-btn').forEach(btn => {
    btn.addEventListener('click', (e) => {
        document.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
        e.target.classList.add('active');
        currentFilter = e.target.getAttribute('data-filter');
        fetchTransactions();
    });
});

// Init
document.addEventListener('DOMContentLoaded', () => {
    fetchDashboard();
    fetchTransactions();
});
