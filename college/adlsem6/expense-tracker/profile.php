<?php
session_start();
include 'db.php';
if (!isset($_SESSION['user'])) { header("Location: index.php"); exit(); }
$user = $_SESSION['user'];

$sql = "SELECT * FROM users WHERE username='$user'";
$result = mysqli_query($conn, $sql);
$data = mysqli_fetch_assoc($result);
?>

<!DOCTYPE html>
<html lang="en">
<head>
    <title>Profile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex">
    <?php include 'sidebar.php'; ?>
    <div class="container-fluid p-4">
        <h2>User Profile</h2>
        <div class="card p-4" style="max-width: 500px;">
            <div class="mb-3">
                <label class="form-label">Username</label>
                <input type="text" class="form-control" value="<?php echo $data['username']; ?>" disabled>
            </div>
            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" class="form-control" value="<?php echo $data['password']; ?>" disabled>
            </div>
            <div class="mb-3">
                <label class="form-label">User ID</label>
                <input type="text" class="form-control" value="<?php echo $data['id']; ?>" disabled>
            </div>
        </div>
    </div>
</body>
</html>