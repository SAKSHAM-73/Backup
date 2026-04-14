<?php
$conn = mysqli_connect("127.0.0.1", "root", "root", "adl_lab");

if (!$conn) {
    die("Connection failed: " . mysqli_connect_error());
}

if ($_SERVER["REQUEST_METHOD"] == "POST" && isset($_POST['text'])) {

    $text = $_POST['text'];
    $font = $_POST['font'];
    $size = $_POST['size'];

    $sql = "INSERT INTO form_data (text, font, size)
            VALUES ('$text', '$font', '$size')";

    mysqli_query($conn, $sql);
}
header("Location:print.php");
?>