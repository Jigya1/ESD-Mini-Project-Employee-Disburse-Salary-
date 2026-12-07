import { useAuth } from "./hooks/useAuth";
import { useEmployees } from "./hooks/useEmployees";
import { useSalary } from "./hooks/useSalary";

import { LoginView } from "./views/LoginView";
import { AdminView } from "./views/AdminView";
import { AccountsView } from "./views/AccountsView";

function App() {
  const {
    user,
    loading: authLoading,
    error: authError,
    login,
    logout,
  } = useAuth();

  const role = user?.roleName;

  const {
    employees,
    loading: employeesLoading,
    error: employeesError,
    updateRole,
  } = useEmployees(role);

  const salary = useSalary();

  if (authLoading) {
    return <LoginView loading={true} />;
  }

  if (!user) {
    return <LoginView loading={false} error={authError} onLogin={login} />;
  }

  if (role === "ADMIN") {
    return (
      <AdminView
        employees={employees}
        currentEmployeeId={user.employeeId}
        loading={employeesLoading}
        error={employeesError}
        onRoleChange={updateRole}
        onLogout={logout}
      />
    );
  }

  if (role === "NORMAL_USER" && user.departmentName === "Accounts") {
    return (
      <AccountsView
        employees={employees.filter(
          (employee) =>
            employee.roleName === "NORMAL_USER" &&
            employee.employeeId !== user.employeeId,
        )}
        {...salary}
        loading={employeesLoading || salary.loading}
        error={employeesError || salary.error}
        onEmployeeSelect={salary.handleEmployeeSelect}
        onSalaryFieldChange={salary.handleSalaryFieldChange}
        onPaymentMonthChange={salary.setPaymentMonth}
        onSaveSalary={salary.saveSalary}
        onDisburse={salary.disburseSalary}
        onBulkDisburse={salary.disburseBulkSalary}
        onLoadHistory={salary.loadPaymentHistory}
        onLogout={logout}
        selectedBulkEmployeeIds={salary.selectedBulkEmployeeIds}
        onBulkEmployeeSelection={salary.handleBulkEmployeeSelection}
      />
    );
  }

  return (
    <div>
      <h1>Salary Management System</h1>
      <p>You are logged in successfully.</p>
      <p>Salary operations are available only to Accounts employees.</p>
      <button onClick={logout}>Logout</button>
    </div>
  );
}

export default App;
