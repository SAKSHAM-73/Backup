<?php
$servername = "127.0.0.1";
$username = "root";
$password = "root";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $username, $password, $dbname);
if (!$conn) die(mysqli_connect_error());

$id     = $_POST['id'];
$name   = $_POST['name'];
$rollno = $_POST['rollno'];
$email  = $_POST['email'];

$result = mysqli_query($conn, "UPDATE student SET name='$name', rollno='$rollno', email='$email' WHERE id=$id");

if ($result) {
    echo json_encode(['status' => 1, 'message' => 'Student updated']);
} else {
    echo json_encode(['status' => 0, 'message' => mysqli_error($conn)]);
}
?>