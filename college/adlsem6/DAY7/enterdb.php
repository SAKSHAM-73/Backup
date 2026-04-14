<?php
    $servername = "127.0.0.1";
    $username = "root";
    $password = "root";
    $dbname = "adl_lab";

    $conn = mysqli_connect($servername, $username, $password, $dbname);


    $name= $_POST['Name'];
    $rollno= $_POST['Roll-No'];
    $email= $_POST['Email'];

    $sql = "INSERT INTO student (name, rollno, email, isenrolled)
        VALUES ('$name', '$rollno', '$email', 1)";


    
$result = mysqli_query($conn, $sql);

if (!$result) {
    die(mysqli_error($conn));
}

header("Location:index.php");
?>
