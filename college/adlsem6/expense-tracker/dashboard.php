<?php
session_start();
include 'db.php';
if (!isset($_SESSION['user'])) { header("Location: index.php"); exit(); }
$user = $_SESSION['user'];

$m = isset($_GET['month']) ? $_GET['month'] : date('m');
$y = isset($_GET['year']) ? $_GET['year'] : date('Y');

$sql_bal = "SELECT 
    SUM(CASE WHEN type = 'income' THEN amount ELSE 0 END) - 
    SUM(CASE WHEN type = 'expense' THEN amount ELSE 0 END) as balance 
    FROM transactions WHERE username='$user'";
$res_bal = mysqli_query($conn, $sql_bal);
$balance = mysqli_fetch_assoc($res_bal)['balance'] ?? 0;

$sql_month = "SELECT 
    SUM(CASE WHEN type = 'income' THEN amount ELSE 0 END) as inc,
    SUM(CASE WHEN type = 'expense' THEN amount ELSE 0 END) as exp
    FROM transactions 
    WHERE username='$user' AND MONTH(transaction_dt)='$m' AND YEAR(transaction_dt)='$y'";
$res_month = mysqli_query($conn, $sql_month);
$month_stats = mysqli_fetch_assoc($res_month);
?>

<!DOCTYPE html>
<html lang="en">
<head>
    <title>Wallet</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex">
    <?php include 'sidebar.php'; ?>
    
    <div class="container-fluid p-4">
        <h2>Wallet</h2>
        
        <div class="card bg-primary text-white mb-4 shadow">
            <div class="card-body text-center">
                <h3>Total Balance</h3>
                <h1 class="display-4">₹<?php echo number_format($balance, 2); ?></h1>
            </div>
        </div>

        <form class="row g-3 mb-4">
            <div class="col-auto">
                <select name="month" class="form-select">
                    <?php for($i=1;$i<=12;$i++) { $mm=str_pad($i,2,"0",STR_PAD_LEFT); echo "<option value='$mm' ".($m==$mm?'selected':'').">".date("F", mktime(0, 0, 0, $i, 10))."</option>"; } ?>
                </select>
            </div>
            <div class="col-auto">
                <select name="year" class="form-select">
                    <?php for($i=2023;$i<=2030;$i++) { echo "<option value='$i' ".($y==$i?'selected':'').">$i</option>"; } ?>
                </select>
            </div>
            <div class="col-auto"><button class="btn btn-dark">Filter</button></div>
        </form>

        <div class="row">
            <div class="col-md-6">
                <div class="card text-success border-success mb-3">
                    <div class="card-header">Income (Selected Month)</div>
                    <div class="card-body"><h3>+₹<?php echo number_format($month_stats['inc']??0, 2); ?></h3></div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="card text-danger border-danger mb-3">
                    <div class="card-header">Expense (Selected Month)</div>
                    <div class="card-body"><h3>-₹<?php echo number_format($month_stats['exp']??0, 2); ?></h3></div>
                </div>
            </div>
        </div>

        <div class="card p-3 mt-4">
            <h5>Quick Add</h5>
            <form action="transaction_ops.php" method="POST" class="row g-3">
                <input type="hidden" name="action" value="add">
                <div class="col-md-2"><input type="number" name="amount" class="form-control" placeholder="Amount" required></div>
                <div class="col-md-2">
                    <select name="type" class="form-select">
                        <option value="expense">Expense</option>
                        <option value="income">Income</option>
                    </select>
                </div>
                <div class="col-md-3">
                    <select name="category" class="form-select">
                        <option>Food</option><option>Rent</option><option>Transport</option>
                        <option>Salary</option><option>Freelance</option><option>Gift</option>
                    </select>
                </div>
                <div class="col-md-3"><input type="date" name="date" class="form-control" required value="<?php echo date('Y-m-d'); ?>"></div>
                <div class="col-md-2"><button class="btn btn-success w-100">Add</button></div>
            </form>
        </div>
    </div>
</body>
</html>