<?php
session_start();
include 'db.php';
if (!isset($_SESSION['user'])) { header("Location: index.php"); exit(); }
$user = $_SESSION['user'];

$m = isset($_GET['month']) ? $_GET['month'] : date('m');
$y = isset($_GET['year']) ? $_GET['year'] : date('Y');

$sql = "SELECT transaction_dt, type, category, amount FROM transactions 
        WHERE username='$user' AND MONTH(transaction_dt)='$m' AND YEAR(transaction_dt)='$y' 
        ORDER BY transaction_dt ASC";
$result = mysqli_query($conn, $sql);

$raw_dates = [];
$raw_expenses = []; 
$raw_incomes = []; 
$pie_data = [];    

while($row = mysqli_fetch_assoc($result)) {
    $date = $row['transaction_dt'];
    $amt = (float)$row['amount']; 
    $cat = $row['category'];
    $type = $row['type'];

    if(!in_array($date, $raw_dates)) {
        $raw_dates[] = $date;
    }

    if($type == 'expense') {
        if(!isset($raw_expenses[$date])) $raw_expenses[$date] = 0;
        $raw_expenses[$date] += $amt;

        if(!isset($pie_data[$cat])) $pie_data[$cat] = 0;
        $pie_data[$cat] += $amt;

    } else {
        if(!isset($raw_incomes[$date])) $raw_incomes[$date] = 0;
        $raw_incomes[$date] += $amt;
    }
}

sort($raw_dates); 

$final_dates = [];
$final_exp_data = [];
$final_inc_data = [];

foreach($raw_dates as $d) {
    $final_dates[] = $d;
    $final_exp_data[] = isset($raw_expenses[$d]) ? $raw_expenses[$d] : 0;
    $final_inc_data[] = isset($raw_incomes[$d]) ? $raw_incomes[$d] : 0;
}

$pie_labels = array_keys($pie_data);
$pie_values = array_values($pie_data);
?>

<!DOCTYPE html>
<html lang="en">
<head>
    <title>Analytics</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body class="d-flex">
    
    <?php include 'sidebar.php'; ?>
    
    <div class="container-fluid p-4" style="width: 100%;">
        <h2>Analytics</h2>
        
        <form class="row g-3 mb-4">
            <div class="col-auto">
                <select name="month" class="form-select">
                    <?php 
                    for($i=1;$i<=12;$i++) { 
                        $mm=str_pad($i,2,"0",STR_PAD_LEFT); 
                        $selected = ($m==$mm) ? 'selected' : '';
                        echo "<option value='$mm' $selected>".date("F", mktime(0, 0, 0, $i, 10))."</option>"; 
                    } 
                    ?>
                </select>
            </div>
            <div class="col-auto">
                <select name="year" class="form-select">
                    <?php 
                    for($i=2023;$i<=2030;$i++) { 
                        $selected = ($y==$i) ? 'selected' : '';
                        echo "<option value='$i' $selected>$i</option>"; 
                    } 
                    ?>
                </select>
            </div>
            <div class="col-auto"><button class="btn btn-primary">Update Graphs</button></div>
        </form>

        <?php if(empty($final_dates) && empty($pie_data)) { ?>
            <div class="alert alert-warning">
                No transactions found for <strong><?php echo date("F", mktime(0, 0, 0, $m, 10)); ?> <?php echo $y; ?></strong>. 
                <br>Try adding some transactions or selecting a different month.
            </div>
        <?php } ?>

        <div class="row">
            <div class="col-md-6 mb-4">
                <div class="card p-3 shadow-sm" style="height: 400px;">
                    <h5 class="text-center">Expense Trend</h5>
                    <div class="h-100 d-flex align-items-center justify-content-center">
                        <canvas id="expChart"></canvas>
                    </div>
                </div>
            </div>

            <div class="col-md-6 mb-4">
                <div class="card p-3 shadow-sm" style="height: 400px;">
                    <h5 class="text-center">Income Trend</h5>
                    <div class="h-100 d-flex align-items-center justify-content-center">
                        <canvas id="incChart"></canvas>
                    </div>
                </div>
            </div>

            <div class="col-md-6 mx-auto mb-4">
                <div class="card p-3 shadow-sm" style="height: 400px;">
                    <h5 class="text-center">Expense by Category</h5>
                    <div class="h-100 d-flex align-items-center justify-content-center">
                        <canvas id="pieChart"></canvas>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script>
        const dates = <?php echo json_encode($final_dates); ?>;
        const expData = <?php echo json_encode($final_exp_data); ?>;
        const incData = <?php echo json_encode($final_inc_data); ?>;
        
        const pieLabels = <?php echo json_encode($pie_labels); ?>;
        const pieValues = <?php echo json_encode($pie_values); ?>;

        console.log("Dates:", dates);
        console.log("Expense Data:", expData);

        if (document.getElementById('expChart')) {
            new Chart(document.getElementById('expChart'), {
                type: 'line',
                data: {
                    labels: dates,
                    datasets: [{
                        label: 'Expenses (₹)',
                        data: expData,
                        borderColor: '#ff6384',
                        backgroundColor: 'rgba(255, 99, 132, 0.2)',
                        borderWidth: 2,
                        tension: 0.3,
                        fill: true
                    }]
                },
                options: { responsive: true, maintainAspectRatio: false }
            });
        }

        if (document.getElementById('incChart')) {
            new Chart(document.getElementById('incChart'), {
                type: 'line',
                data: {
                    labels: dates,
                    datasets: [{
                        label: 'Income (₹)',
                        data: incData,
                        borderColor: '#36a2eb',
                        backgroundColor: 'rgba(54, 162, 235, 0.2)',
                        borderWidth: 2,
                        tension: 0.3,
                        fill: true
                    }]
                },
                options: { responsive: true, maintainAspectRatio: false }
            });
        }

        if (document.getElementById('pieChart') && pieValues.length > 0) {
            new Chart(document.getElementById('pieChart'), {
                type: 'doughnut',
                data: {
                    labels: pieLabels,
                    datasets: [{
                        data: pieValues,
                        backgroundColor: [
                            '#FF6384', '#36A2EB', '#FFCE56', '#4BC0C0', '#9966FF', '#FF9F40'
                        ],
                        hoverOffset: 4
                    }]
                },
                options: { responsive: true, maintainAspectRatio: false }
            });
        }
    </script>
</body>
</html>