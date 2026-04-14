<?php
$servername = "localhost";
$db_username = "root";
$db_password = "";
$dbname = "adl_lab";
$error = false;
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $un = $_POST['username'];
    $pw = $_POST['password'];
    $conn = mysqli_connect($servername, $db_username, $db_password, $dbname);
    if (!$conn) {
        die("Connection failed: " . mysqli_connect_error());
    }
    $sql = "SELECT * FROM user_details WHERE user_name = '$un' AND password = '$pw'";
    $result = mysqli_query($conn, $sql);
    if (mysqli_num_rows($result) == 1) {
        header("Location: dashboard.php");
        exit();
    } else {
        $error = true;
    }
    mysqli_close($conn);
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Login | Minimalist Glass</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            min-height: 100vh;
            background: linear-gradient(135deg, #134e4a, #0d9488);
            font-family: 'Inter', sans-serif;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0;
        }
        .login-card {
            width: 100%;
            max-width: 380px;
            padding: 2.5rem;
            background: rgba(255, 255, 255, 0.1);
            backdrop-filter: blur(12px);
            border: 1px solid rgba(255, 255, 255, 0.2);
            border-radius: 24px;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
            color: #ffffff;
        }
        .form-control {
            background: rgba(255, 255, 255, 0.1);
            border: 1px solid rgba(255, 255, 255, 0.2);
            color: #fff;
            border-radius: 12px;
            padding: 0.75rem;
        }
        .form-control:focus {
            background: rgba(255, 255, 255, 0.15);
            border-color: #5eead4;
            color: #fff;
            box-shadow: none;
        }
        .btn-teal {
            background: #2dd4bf;
            color: #134e4a;
            font-weight: 600;
            border: none;
            border-radius: 12px;
            padding: 0.75rem;
            margin-top: 1rem;
        }
        .btn-teal:hover { background: #5eead4; }
        .alert-custom {
            background: rgba(220, 53, 69, 0.2);
            border: 1px solid rgba(220, 53, 69, 0.4);
            color: #ffcfcf;
            font-size: 0.85rem;
            border-radius: 10px;
        }
    </style>
</head>
<body>
    <div class="login-card">
        <h3 class="text-center mb-4 fw-bold">User Login</h3>
        <?php if ($error): ?>
            <div class="alert alert-custom text-center py-2 mb-4">
                Invalid username or password
            </div>
        <?php endif; ?>
        <form method="POST" action="login.php">
            <div class="mb-3">
                <label class="form-label small ">Username</label>
                <input type="text" name="username" class="form-control" placeholder="Enter username" required>
            </div>
            <div class="mb-4">
                <label class="form-label small ">Password</label>
                <input type="password" name="password" class="form-control" placeholder="Enter password" required>
            </div>
            <button type="submit" class="btn btn-teal w-100">Sign In</button>
        </form>
    </div>
</body>
</html>