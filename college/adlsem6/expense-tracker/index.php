<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Login - ExpenseTracker</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body, html { height: 100%; }
    .auth-card { max-width: 900px; margin: auto; }
    .left-col { padding: 2.5rem; }
    .right-col { background: linear-gradient(180deg,#f8fafc,#eef2ff); display:flex;align-items:center;justify-content:center; }
    @media (max-width: 767px) { .right-col { padding: 2rem; } }
  </style>
</head>
<body class="d-flex align-items-center bg-light" style="min-height:100vh;">
  <main class="container auth-card">
    <div class="card shadow-sm">
      <div class="row g-0">
        <div class="col-md-7 left-col">
          <h3 class="mb-3">Welcome back</h3>
          <p class="text-muted mb-4">Sign in to your account</p>

          <div id="alertPlaceholder"></div>

          <form id="signinForm" action="auth.php" method="POST" novalidate>
            <input type="hidden" name="action" value="login">
            
            <div class="mb-3">
              <label for="username" class="form-label">Username</label>
              <input type="text" class="form-control" id="username" name="username" placeholder="Enter username" required>
            </div>
            <div class="mb-3">
              <label for="password" class="form-label">Password</label>
              <input type="password" class="form-control" id="password" name="password" placeholder="Enter password" required>
            </div>
            
            <div class="d-flex align-items-center justify-content-between">
              <button type="submit" id="loginBtn" class="btn btn-primary">Login</button>
            </div>
          </form>
        </div>

        <div class="col-md-5 right-col">
          <div class="text-center p-4">
            <h5 class="mb-3">New here?</h5>
            <p class="text-muted mb-4">Create an account to get started with all features.</p>
            <a href="signup.php" class="btn btn-outline-primary">Sign Up</a>
          </div>
        </div>
      </div>
    </div>
  </main>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
  <script>
    const form = document.getElementById('signinForm');
    const alertPlaceholder = document.getElementById('alertPlaceholder');

    function showAlert(message, type = 'danger') {
      alertPlaceholder.innerHTML = `
        <div class="alert alert-${type} alert-dismissible" role="alert">
          ${message}
          <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>`;
    }

    form.addEventListener('submit', (e) => {
      const username = document.getElementById('username').value.trim();
      const password = document.getElementById('password').value.trim();

      if (!username || !password) {
        e.preventDefault(); 
        showAlert('Please enter both username and password.', 'warning');
      }
    });
  </script>
</body>
</html>