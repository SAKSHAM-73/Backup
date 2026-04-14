<?php
    $validUser = "admin";
    $validPass = "admin123";
    $page = "login";
    if ($_SERVER["REQUEST_METHOD"] == "POST") {
        $username = $_POST["username"];
        $password = $_POST["password"];
        if ($username === $validUser && $password === $validPass) {
            header("Location: login.php?page=success");
            exit();
        } else {
            header("Location: login.php?page=error");
            exit();
        }
    }
    if (isset($_GET["page"])) {
        $page = $_GET["page"];
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Teal Glass Login</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
    body{
        min-height:100vh;
        background: linear-gradient(135deg,#0f766e,#14b8a6,#5eead4);
        font-family: 'Segoe UI', sans-serif;
        color:#fff;
    }
    .center{
        min-height:100vh;
        display:flex;
        align-items:center;
        justify-content:center;
    }
    .glass-card{
        width:440px;
        padding:35px;
        border-radius:26px;
        background:rgba(255,255,255,0.12);
        backdrop-filter: blur(16px);
        box-shadow:0 30px 50px rgba(0,0,0,0.3);
        border:1px solid rgba(255,255,255,0.25);
    }
    .glass-card h3{
        text-align:center;
        font-weight:700;
        margin-bottom:25px;
    }
    label{
        font-size:0.85rem;
        margin-bottom:6px;
        color:#eaffff;
    }
    .form-control{
        background:rgba(255,255,255,0.18);
        border:1px solid rgba(255,255,255,0.3);
        border-radius:14px;
        color:#ffffff;
    }
    .form-control::placeholder{
        color:#e0f2f1;
    }
    .form-control:focus{
        background:rgba(255,255,255,0.25);
        box-shadow:none;
        border-color:#99f6e4;
        color:#ffffff;
    }
    .btn-art{
        background:#0f766e;
        border:none;
        border-radius:16px;
        font-weight:600;
        color:#ffffff;
    }
    .btn-art:hover{
        background:#115e59;
    }
    .captcha{
        display:flex;
        align-items:center;
        gap:12px;
        margin-top:15px;
    }
    .captcha input{
        display:none;
    }
    .captcha label{
        position:relative;
        padding-left:32px;
        cursor:pointer;
        user-select:none;
    }
    .captcha label::before{
        content:"";
        position:absolute;
        left:0;
        top:2px;

        width:20px;
        height:20px;
        border-radius:6px;
        border:2px solid #99f6e4;
        background:rgba(255,255,255,0.2);
    }
    .captcha input:checked + label::after{
        content:"✔";
        position:absolute;
        left:3px;
        top:-1px;
        font-size:18px;
        color:#0f766e;
        font-weight:bold;
    }
    .message{
        text-align:center;
    }
</style>
</head>
    <body>
        <div class="center">
        <?php if ($page == "login") { ?>
<div class="glass-card">
<h3>User Login</h3>
<form method="POST">
<div class="mb-3">
<label>Full Name</label>
<input type="text" class="form-control" placeholder="Enter full name" required>
</div>
<div class="mb-3">
<label>Email Address</label>
<input type="email" class="form-control" placeholder="Enter email" required>
</div>
<div class="mb-3">
<label>Username</label>
<input type="text" name="username" class="form-control" placeholder="Enter username" required>
</div>
<div class="mb-3">
<label>Password</label>
<input type="password" name="password" class="form-control" placeholder="Enter password" required>
</div>
<div class="captcha">
<input type="checkbox" id="captcha" required>
<label for="captcha">I am not a robot</label>
</div>
<button class="btn btn-art w-100 mt-4">Login</button>
</form>
</div>
<?php } elseif ($page == "success") { ?>
<div class="glass-card message">
<h2 class="text-success fw-bold">Login Successful</h2>
<p class="mt-3">Access granted. Welcome!</p>

<a href="login.php" class="btn btn-art mt-3">Logout</a>
</div>
<?php } else { ?>
<div class="glass-card message">
<h2 class="text-danger fw-bold">Login Failed</h2>
<p class="mt-3">Invalid username or password.</p>
<a href="login.php" class="btn btn-art mt-3">Try Again</a>
</div>
<?php } ?>
</div>
</body>
</html>