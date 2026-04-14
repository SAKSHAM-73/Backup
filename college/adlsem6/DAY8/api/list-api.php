<?php
$servername = "127.0.0.1";
$username = "root";
$password = "root";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $username, $password, $dbname);
if (!$conn) die(mysqli_connect_error());

$filter = $_GET['filter'];
$condition = ($filter === 'past') ? "isenrolled=0" : "isenrolled=1";

$res = mysqli_query($conn, "SELECT * FROM student WHERE $condition ORDER BY id");

$data = [];
while ($row = mysqli_fetch_assoc($res)) {
    $data[] = $row;
}

echo json_encode($data);
?>