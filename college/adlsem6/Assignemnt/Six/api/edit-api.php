<?php
$servername = "127.0.0.1";
$username = "root";
$password = "root";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $username, $password, $dbname);
if (!$conn) die(mysqli_connect_error());

$id       = $_POST['id'];
$name     = $_POST['name'];
$category = $_POST['category'];
$material = $_POST['material'];

$result = mysqli_query($conn, "UPDATE product SET name='$name', category='$category', material='$material' WHERE id=$id");

if ($result) {
    echo json_encode(['status' => 1, 'message' => 'Product updated']);
} else {
    echo json_encode(['status' => 0, 'message' => mysqli_error($conn)]);
}
?>