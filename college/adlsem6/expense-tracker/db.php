<?php
$conn = mysqli_connect("127.0.0.1", "root", "root", "expense_tracker");
if (!$conn) { die("Connection failed: " . mysqli_connect_error()); }
?>