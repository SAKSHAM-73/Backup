<div class="d-flex flex-column flex-shrink-0 p-3 text-white bg-dark" style="width: 250px; min-height: 100vh;">
    <a href="dashboard.php" class="d-flex align-items-center mb-3 mb-md-0 me-md-auto text-white text-decoration-none">
        <span class="fs-4">ExpenseTracker</span>
    </a>
    <hr>
    <ul class="nav nav-pills flex-column mb-auto">
        <li class="nav-item">
            <a href="dashboard.php" class="nav-link text-white <?php echo basename($_SERVER['PHP_SELF'])=='dashboard.php'?'active':''; ?>">
                Wallet
            </a>
        </li>
        <li>
            <a href="#" class="nav-link text-white <?php echo basename($_SERVER['PHP_SELF'])=='history.php'?'active':''; ?>">
                History
            </a>
        </li>
        <li>
            <a href="#" class="nav-link text-white <?php echo basename($_SERVER['PHP_SELF'])=='analytics.php'?'active':''; ?>">
                Analytics
            </a>
        </li>
        <li>
            <a href="#" class="nav-link text-white <?php echo basename($_SERVER['PHP_SELF'])=='profile.php'?'active':''; ?>">
                Profile
            </a>
        </li>
    </ul>
    <hr>
    <div class="dropdown">
        <a href="index.php" class="d-flex align-items-center text-white text-decoration-none">
            <strong>Sign out</strong>
        </a>
    </div>
</div>