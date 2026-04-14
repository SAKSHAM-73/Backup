<?php
session_start();
include 'db.php';

$user = $_SESSION['user'];
$action = $_REQUEST['action']; 

if ($action == 'add') {
    $amount = $_POST['amount'];
    $type = $_POST['type'];
    $cat = $_POST['category'];
    $date = $_POST['date'];

    $sql = "INSERT INTO transactions (username, type, category, amount, transaction_dt) 
            VALUES ('$user', '$type', '$cat', '$amount', '$date')";
    if (!mysqli_query($conn, $sql)) {
        echo "Error: " . mysqli_error($conn);
    }
} 

elseif ($action == 'delete') {
    $id = $_GET['id'];
    $sql = "DELETE FROM transactions WHERE id='$id' AND username='$user'";
    mysqli_query($conn, $sql);
}

header("Location: dashboard.php");
?>