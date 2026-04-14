<?php
    $servername = "localhost";
    $username = "root";
    $password = "";
    $dbname = "adl_lab";

    $conn = mysqli_connect($servername, $username, $password, $dbname);
    if(!$conn){
        die("Connection failed: " . mysqli_connect_error());
    }

    echo "Connection established!!";

    $sql_query = "SELECT * FROM user_details";
    $result = mysqli_query($conn,$sql_query);

    echo"<pre>";

    while($row = mysqli_fetch_assoc($result)){
        print_r($row);

    }

    // $data = mysqli_fetch_assoc($result);
    // $data2 = mysqli_fetch_array($result);
    

    // print_r($data);
    // print_r($data2);


?>