<?php
$servername = "127.0.0.1";
$username = "root";
$password = "root";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $username, $password, $dbname);
if (!$conn) die(mysqli_connect_error());

$name     = $_POST['name'];
$category = $_POST['category'];
$material = $_POST['material'];

$result = mysqli_query($conn, "INSERT INTO product (name, category, material, isdeleted) VALUES ('$name','$category','$material',0)");

if ($result) {
    echo json_encode(['status' => 1, 'message' => 'Product added successfully']);
} else {
    echo json_encode(['status' => 0, 'message' => mysqli_error($conn)]);
}
?>