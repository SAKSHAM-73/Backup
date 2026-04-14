<?php
$servername = "127.0.0.1";
$username = "root";
$password = "root";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $username, $password, $dbname);
if (!$conn) die(mysqli_connect_error());

$id = $_GET['id'];

$result = mysqli_query($conn, "SELECT * FROM student WHERE id=$id");
$row = mysqli_fetch_assoc($result);
?>

<!DOCTYPE html>
<html>
<head>
<title>Edit Student</title>
</head>
<body>

<h2>Edit Student</h2>

<form action="editdb.php" method="POST">
    <input type="text" name="name" value="<?= $row['name'] ?>" required><br><br>
    <input type="text" name="rollno" value="<?= $row['rollno'] ?>" required><br><br>
    <input type="text" name="email" value="<?= $row['email'] ?>" required><br><br>
    <input type="hidden" name="id" value="<?= $row['id'] ?>">
    <button type="submit" name="Update">Update Student</button>

</form>

</body>
</html>
