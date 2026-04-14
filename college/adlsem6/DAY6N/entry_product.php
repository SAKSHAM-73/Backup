<?php
$servername = "localhost";
$username = "root";
$password = "";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $username, $password, $dbname);

if (!$conn) {
    die("Connection failed: " . mysqli_connect_error());
}

echo "Connected Successfully.....";

$type = $_POST['type'];
$name = $_POST['name'];
$color = $_POST['color'];
$material = $_POST['material'];

$sql = "INSERT INTO product (type, name, color, material, is_deleted)
        VALUES ('$type', '$name', '$color', '$material', 0)";

$result = mysqli_query($conn, $sql);

if (!$result) {
    die(mysqli_error($conn));
}

echo " Data inserted successfully";



?>