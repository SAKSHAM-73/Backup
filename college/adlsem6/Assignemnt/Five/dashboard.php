<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard | Core</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8fafc; color: #1e293b; }
        .sidebar {
            height: 100vh;
            width: 250px;
            position: fixed;
            background: #0f172a;
            color: white;
            padding: 2rem 1rem;
        }
        .main-content { margin-left: 250px; padding: 3rem; }
        .nav-link { color: #94a3b8; border-radius: 8px; margin-bottom: 5px; }
        .nav-link:hover, .nav-link.active {
            color: #fff;
            background: rgba(59, 130, 246, 0.1);
            border-left: 4px solid #3b82f6;
        }
        .stat-card {
            background: white;
            border: 1px solid #e2e8f0;
            border-radius: 16px;
            padding: 2rem;
        }
    </style>
</head>
<body>
<div class="sidebar">
    <h4 class="fw-bold mb-5 px-3"><span style="color: #3b82f6;">CORE</span> DASH</h4>
    <nav class="nav flex-column">
        <a class="nav-link active" href="dashboard.html">Overview</a>
        <a class="nav-link" href="#">Profile</a>
        <a class="nav-link" href="#">Analytics</a>
        <a class="nav-link" href="#">Settings</a>
        <a class="nav-link text-danger" href="login.php">Logout</a>
    </nav>
</div>
<div class="main-content text-center">
    <div class="container">
        <h2 class="fw-bold">Welcome to the Dashboard</h2>
        <p class="text-muted">You have successfully authenticated via MySQL.</p>
        <div class="row mt-5 justify-content-center">
            <div class="col-md-6">
                <div class="stat-card shadow-sm">
                    <img src="img.webp" class="rounded-circle mb-4 shadow-sm" width="100" height="100" style="object-fit: cover; border: 3px solid #f8fafc;">
                    <h3>User</h3>
                    <h5>Authentication Status: <span class="text-success">Verified</span></h5>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>