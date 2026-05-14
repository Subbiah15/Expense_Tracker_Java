let barChartInstance = null;
let doughnutChartInstance = null;

Chart.defaults.color = '#8b949e';
Chart.defaults.font.family = "'Outfit', sans-serif";

function renderCharts(income, expense, categoryData) {
    const barCtx = document.getElementById('barChart').getContext('2d');
    const doughCtx = document.getElementById('doughnutChart').getContext('2d');

    if (barChartInstance) barChartInstance.destroy();
    if (doughnutChartInstance) doughnutChartInstance.destroy();

    // Bar Chart
    barChartInstance = new Chart(barCtx, {
        type: 'bar',
        data: {
            labels: ['Income', 'Expense'],
            datasets: [{
                label: 'Amount (₹)',
                data: [income, expense],
                backgroundColor: ['rgba(63, 185, 80, 0.8)', 'rgba(248, 81, 73, 0.8)'],
                borderRadius: 6
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: { legend: { display: false } },
            scales: {
                y: { beginAtZero: true, grid: { color: 'rgba(255,255,255,0.05)' } },
                x: { grid: { display: false } }
            }
        }
    });

    // Doughnut Chart
    const catLabels = Object.keys(categoryData);
    const catValues = Object.values(categoryData);
    const colors = ['#58a6ff', '#a371f7', '#3fb950', '#f85149', '#d29922', '#e34c26', '#e0287d', '#00b09b'];

    doughnutChartInstance = new Chart(doughCtx, {
        type: 'doughnut',
        data: {
            labels: catLabels.length ? catLabels : ['No Expenses'],
            datasets: [{
                data: catValues.length ? catValues : [1],
                backgroundColor: catLabels.length ? colors : ['rgba(255,255,255,0.1)'],
                borderWidth: 0,
                hoverOffset: 4
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: { position: 'right' }
            }
        }
    });
}
