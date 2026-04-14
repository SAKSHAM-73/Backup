<?php
$servername = "127.0.0.1";
$username = "root";
$password = "root";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $username, $password, $dbname);
if (!$conn) die(mysqli_connect_error());

$id = $_GET['id'];

$res = mysqli_query($conn, "SELECT * FROM student WHERE id=$id");
$row = mysqli_fetch_assoc($res);

if ($row) {
    echo json_encode(['status' => 1, 'data' => $row]);
} else {
    echo json_encode(['status' => 0, 'message' => 'Student not found']);
}
?>