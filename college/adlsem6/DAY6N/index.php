<?php
$servername = "localhost";
$username = "root";
$password = "";
$dbname = "adl_lab";

$conn = mysqli_connect($servername, $username, $password, $dbname);

if (!$conn) {
    die("Connection failed: " . mysqli_connect_error());
}
?>

<!DOCTYPE html>
<html>
<head>
    <title>Product Display</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="p-5 bg-primary text-white text-center">
    <h1>Product Display</h1>
</div>

<div class="container mt-5">

    <div class="row mb-3">
        <div class="col-md-12 text-center">
            <a href="entry.php" class="btn btn-success">Enter Product Details</a>
        </div>
    </div>

    <div class="row border fw-bold text-center">
        <div class="col-md-1 border">#</div>
        <div class="col-md-2 border">Type</div>
        <div class="col-md-3 border">Name</div>
        <div class="col-md-2 border">Color</div>
        <div class="col-md-2 border">Material</div>
        <div class="col-md-2 border">Action</div>
    </div>

    <?php
    $sql = "SELECT * FROM product WHERE is_deleted = 0";
    $result = mysqli_query($conn, $sql);

    $i = 1;
    while ($row = mysqli_fetch_assoc($result)) {
    ?>
        <div class="row border text-center">
            <div class="col-md-1 border"><?php echo $i++; ?></div>
            <div class="col-md-2 border"><?php echo $row['type']; ?></div>
            <div class="col-md-3 border"><?php echo $row['name']; ?></div>
            <div class="col-md-2 border"><?php echo $row['color']; ?></div>
            <div class="col-md-2 border"><?php echo $row['material']; ?></div>
            <div class="col-md-2 border pt-1 pb-1">
                <a href="#" class="btn btn-success btn-sm">Edit</a>
                <a href="#" class="btn btn-danger btn-sm">Delete</a>
            </div>
        </div>
    <?php } ?>

</div>

</body>
</html>