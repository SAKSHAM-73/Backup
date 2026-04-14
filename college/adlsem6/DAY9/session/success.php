<?php
session_start();

if (!isset($_SESSION['username'])) {
    header("Location: login.php");
    exit();
}
?>

<!DOCTYPE html>
<html>
<head>
    <title>Student Page</title>
</head>

<body>

<h4>
    Welcome <?php echo $_SESSION['username']; ?>
    Welcome <?php echo $_SESSION['user_id']; ?>

</h4>

<br>

<button onclick="window.location.href='login.php'">
    Back To Login
</button>

</body>
</html>