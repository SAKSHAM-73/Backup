<?php
session_start();
include 'db.php';
if (!isset($_SESSION['user'])) { header("Location: index.php"); exit(); }
$user = $_SESSION['user'];
$m = isset($_GET['month']) ? $_GET['month'] : date('m');
$y = isset($_GET['year']) ? $_GET['year'] : date('Y');

$sql = "SELECT * FROM transactions WHERE username='$user' AND MONTH(transaction_dt)='$m' AND YEAR(transaction_dt)='$y' ORDER BY transaction_dt DESC";
$result = mysqli_query($conn, $sql);
?>

<!DOCTYPE html>
<html lang="en">
<head>
    <title>History</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex">
    <?php include 'sidebar.php'; ?>
    <div class="container-fluid p-4">
        <h2>History</h2>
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
            <div class="col-auto"><button class="btn btn-secondary">Search</button></div>
        </form>

        <table class="table table-hover shadow-sm bg-white rounded">
            <thead class="table-light"><tr><th>Date</th><th>Category</th><th>Type</th><th>Amount</th><th>Action</th></tr></thead>
            <tbody>
                <?php while($row = mysqli_fetch_assoc($result)) { ?>
                <tr>
                    <td><?php echo $row['transaction_dt']; ?></td>
                    <td><?php echo $row['category']; ?></td>
                    <td><span class="badge <?php echo $row['type']=='income'?'bg-success':'bg-danger'; ?>"><?php echo $row['type']; ?></span></td>
                    <td>₹<?php echo $row['amount']; ?></td>
                    <td><a href="transaction_ops.php?action=delete&id=<?php echo $row['id']; ?>" class="text-danger text-decoration-none">&times; Remove</a></td>
                </tr>
                <?php } ?>
            </tbody>
        </table>
    </div>
</body>
</html>