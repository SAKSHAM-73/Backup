<?php
session_start();
include 'db.php';

$action = $_POST['action'];
$u = $_POST['username'];
$p = $_POST['password'];

if ($action == 'signup') {
    $check = mysqli_query($conn, "SELECT * FROM users WHERE username='$u'");
    if (mysqli_num_rows($check) > 0) {
        die("Username taken. <a href='signup.php'>Try again</a>");
    }
    
    $sql = "INSERT INTO users (username, password) VALUES ('$u', '$p')";
    if (mysqli_query($conn, $sql)) {
        header("Location: index.php");
    } else {
        echo "Error: " . mysqli_error($conn);
    }
} 

elseif ($action == 'login') {
    $sql = "SELECT * FROM users WHERE username='$u' AND password='$p'";
    $result = mysqli_query($conn, $sql);
    
    if (mysqli_num_rows($result) == 1) {
        $_SESSION['user'] = $u;
        header("Location: dashboard.php");
    } else {
        die("Invalid login. <a href='index.php'>Try again</a>");
    }
}
?>