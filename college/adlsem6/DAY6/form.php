<?php
$conn = new mysqli("localhost", "root", "", "adl_lab");
if ($conn->connect_error) die("DB Error");

if (isset($_POST['add'])) {
    $type = $_POST['type'];
    $name = $_POST['name'];
    $color = $_POST['color'];
    $material = $_POST['material'];

    $conn->query("INSERT INTO product (type, name, color, material, is_deleted)
                  VALUES ('$type', '$name', '$color', '$material', 0)");
}

if (isset($_GET['delete'])) {
    $id = $_GET['delete'];
    $conn->query("UPDATE product SET is_deleted = 1 WHERE id = $id");
}

$editData = null;
if (isset($_GET['edit'])) {
    $id = $_GET['edit'];
    $editData = $conn->query("SELECT * FROM product WHERE id=$id")->fetch_assoc();
}

if (isset($_POST['update'])) {
    $id = $_POST['id'];
    $type = $_POST['type'];
    $name = $_POST['name'];
    $color = $_POST['color'];
    $material = $_POST['material'];

    $conn->query("UPDATE product SET
                  type='$type', name='$name', color='$color', material='$material'
                  WHERE id=$id");
}
?>

<!DOCTYPE html>
<html>
<head>
    <title>Product Inventory</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-4">

<h3>Product Entry</h3>

<form method="post" class="row g-3">
    <input type="hidden" name="id" value="<?= $editData['id'] ?? '' ?>">

    <div class="col-md-3">
        <label>Product Type</label>
        <select name="type" class="form-control" required>
            <?php
            $types = ["Display","Laptop","Desktop","Peripherals"];
            foreach ($types as $t)
                echo "<option ".(($editData['type'] ?? '')==$t?'selected':'').">$t</option>";
            ?>
        </select>
    </div>

    <div class="col-md-3">
        <label>Color</label>
        <select name="color" class="form-control" required>
            <?php
            $colors = ["Red","Black","White","Blue"];
            foreach ($colors as $c)
                echo "<option ".(($editData['color'] ?? '')==$c?'selected':'').">$c</option>";
            ?>
        </select>
    </div>

    <div class="col-md-3">
        <label>Name</label>
        <input type="text" name="name" class="form-control"
               value="<?= $editData['name'] ?? '' ?>" required>
    </div>

    <div class="col-md-3">
        <label>Material</label>
        <input type="text" name="material" class="form-control"
               value="<?= $editData['material'] ?? '' ?>" required>
    </div>

    <div class="col-12">
        <?php if ($editData) { ?>
            <button name="update" class="btn btn-warning">Update</button>
            <a href="product.php" class="btn btn-secondary">Cancel</a>
        <?php } else { ?>
            <button name="add" class="btn btn-primary">Add Product</button>
        <?php } ?>
    </div>
</form>

<hr>

<h3>Inventory List</h3>

<table class="table table-bordered">
    <thead>
        <tr>
            <th>#</th>
            <th>Type</th>
            <th>Name</th>
            <th>Color</th>
            <th>Material</th>
            <th>Actions</th>
        </tr>
    </thead>
    <tbody>
    <?php
    $i = 1;
    $res = $conn->query("SELECT * FROM product WHERE is_deleted=0 ORDER BY id");
    while ($row = $res->fetch_assoc()) {
        echo "<tr>
            <td>".$i++."</td>
            <td>{$row['type']}</td>
            <td>{$row['name']}</td>
            <td>{$row['color']}</td>
            <td>{$row['material']}</td>
            <td>
                <a href='?edit={$row['id']}' class='btn btn-sm btn-info'>Edit</a>
                <a href='?delete={$row['id']}' class='btn btn-sm btn-danger'
                   onclick='return confirm(\"Delete?\")'>Delete</a>
            </td>
        </tr>";
    }
    ?>
    </tbody>
</table>

</body>
</html>
