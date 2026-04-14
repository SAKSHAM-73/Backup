<?php
$conn = mysqli_connect("127.0.0.1", "root", "root", "adl_lab");

$result = mysqli_query($conn, "SELECT * FROM form_data LIMIT 1");
$row = mysqli_fetch_assoc($result);
?>

<!DOCTYPE html>
<html>
<head>
    <title>Print Page</title>
</head>

<body>

<?php if ($row) { ?>


<form method="post">
    <input type="hidden" name="show" value="1">
    <button type="submit">Print on Screen</button>
</form>

<?php 
if (isset($_POST['show'])) {
    echo "<hr>";
    echo "<p style='font-family: {$row['font']}; font-size: {$row['size']};'>";
    echo $row['text'];
    echo "</p>";
}
?>

<?php } ?>

</body>
</html>