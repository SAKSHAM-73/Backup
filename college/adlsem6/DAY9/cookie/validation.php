<?php
session_start();

$servername = "127.0.0.1";
$db_username = "root";
$db_password = "root";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $db_username, $db_password, $dbname);

if (!$conn) {
    die("Connection failed: " . mysqli_connect_error());
}

$un = $_POST['username'];
$pw = $_POST['password'];

$sql = "SELECT * FROM student WHERE email='$un' AND rollno='$pw'";
$result = mysqli_query($conn, $sql);

if ($result && mysqli_num_rows($result) == 1) {

    $row = mysqli_fetch_assoc($result);
    
    setcookie("user_id", $un, time() + (60*60*60*24*7), "/");
    setcookie("username", $un, time() + (60*60*60*24*7), "/");

    header("Location: success.php");
    exit();

} else {

    header("Location: login.php");
    exit();
}

mysqli_close($conn);
?>


