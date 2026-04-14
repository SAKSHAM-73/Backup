<?php
$servername = "127.0.0.1";
$username = "root";
$password = "root";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $username, $password, $dbname);
if (!$conn) die(mysqli_connect_error());

if (isset($_GET['delete'])) {
    $id = $_GET['delete'];
    mysqli_query($conn, "UPDATE student SET isenrolled = 0 WHERE id = $id");
}
?>

<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
</head>
<body>

<h2>Student List</h2>

<table >
    <thead>
        <tr>
            <th>Sl no</th>
            <th>Name</th>
            <th>RollNo</th>
            <th>Email</th>
            <th>Actions</th>
        </tr>
    </thead>
    <tbody>
        <?php
        $i = 1;
        $res = mysqli_query($conn, "SELECT * FROM student WHERE isenrolled=1 ORDER BY id");
        while ($row = mysqli_fetch_assoc($res)) {
            echo "<tr>
                <td>".$i++."</td>
                <td>{$row['name']}</td>
                <td>{$row['rollno']}</td>
                <td>{$row['email']}</td>
                <td>
                    <a href='edit.php?id={$row['id']}'>Edit</a>
                    <a href='?delete={$row['id']}'
                        onclick='return confirm(\"Delete?\")'>Delete</a>
                </td>
            </tr>";
        }
        ?>
    </tbody>
</table>
<div>
        <form action="index.php" method="GET">
            <button type="submit">
                Home
            </button>
        </form>
</div>

</body>
</html>
