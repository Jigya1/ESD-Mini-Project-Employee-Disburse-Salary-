export function AccountsView({
  employees,
  selectedEmployeeId,
  salaryDetails,
  paymentHistory,
  paymentMonth,
  loading,
  error,
  salarySuccess,
  disbursementSuccess,
  onEmployeeSelect,
  onSalaryFieldChange,
  onPaymentMonthChange,
  onSaveSalary,
  onDisburse,
  onBulkDisburse,
  onLoadHistory,
  onLogout,
  selectedBulkEmployeeIds,
  onBulkEmployeeSelection,
}) {
  const sectionStyle = {
    padding: "20px",
    borderBottom: "1px solid #ddd",
    textAlign: "center",
  };

  const inputStyle = {
    padding: "8px",
    margin: "8px",
    width: "180px",
  };

  const buttonStyle = {
    padding: "8px 14px",
    margin: "6px",
    cursor: "pointer",
  };

  return (
    <div
      style={{
        width: "90%",
        maxWidth: "1500px",
        margin: "20px auto",
        border: "1px solid #ddd",
        borderRadius: "8px",
        fontFamily: "Arial, sans-serif",
      }}
    >
      <div style={{ ...sectionStyle, backgroundColor: "#f5f5f5" }}>
        <h1 style={{ margin: "10px", fontSize: "32px" }}>Accounts Dashboard</h1>
        <button style={buttonStyle} onClick={onLogout}>
          Logout
        </button>
      </div>

      <div style={sectionStyle}>
        <h2>Select Employee</h2>

        <select
          style={inputStyle}
          value={selectedEmployeeId}
          onChange={(event) => onEmployeeSelect(event.target.value)}
        >
          <option value="">Select an employee</option>
          {employees.map((employee) => (
            <option key={employee.employeeId} value={employee.employeeId}>
              {employee.firstName} {employee.lastName}
            </option>
          ))}
        </select>
      </div>

      <div style={sectionStyle}>
        <h2>Salary Details</h2>

        {salaryDetails ? (
          <div>
            <p>
              Basic Salary:
              <input
                style={inputStyle}
                type="number"
                value={salaryDetails.basicSalary}
                onChange={(event) =>
                  onSalaryFieldChange("basicSalary", event.target.value)
                }
              />
            </p>

            <p>
              Allowances:
              <input
                style={inputStyle}
                type="number"
                value={salaryDetails.allowances}
                onChange={(event) =>
                  onSalaryFieldChange("allowances", event.target.value)
                }
              />
            </p>

            <p>
              Deductions:
              <input
                style={inputStyle}
                type="number"
                value={salaryDetails.deductions}
                onChange={(event) =>
                  onSalaryFieldChange("deductions", event.target.value)
                }
              />
            </p>

            <h3>Net Salary: ₹{salaryDetails.netSalary}</h3>

            <button style={buttonStyle} onClick={onSaveSalary}>
              Save Salary Details
            </button>

            {error && <p style={{ color: "red" }}>{error}</p>}

            {salarySuccess && <p style={{ color: "green" }}>{salarySuccess}</p>}
          </div>
        ) : (
          <p style={{ color: "#666" }}>
            Select an employee to view salary details.
          </p>
        )}
      </div>

      <div style={sectionStyle}>
        <h2>Salary Disbursement</h2>

        <p>
          Payment Month:
          <input
            style={inputStyle}
            type="month"
            value={paymentMonth}
            onChange={(event) => onPaymentMonthChange(event.target.value)}
          />
        </p>

        <h3>Select Employees for Bulk Disbursement</h3>

        {employees.map((employee) => (
          <div key={employee.employeeId}>
            <label>
              <input
                type="checkbox"
                checked={selectedBulkEmployeeIds.includes(employee.employeeId)}
                onChange={() => onBulkEmployeeSelection(employee.employeeId)}
              />{" "}
              {employee.firstName} {employee.lastName}
            </label>
          </div>
        ))}

        <button
          style={buttonStyle}
          onClick={onDisburse}
          disabled={!selectedEmployeeId}
        >
          Disburse Selected Employee
        </button>

        <button
          style={buttonStyle}
          onClick={() => onBulkDisburse(selectedBulkEmployeeIds)}
          disabled={selectedBulkEmployeeIds.length === 0}
        >
          Disburse Selected Employees
        </button>

        {error && <p style={{ color: "red" }}>{error}</p>}

        {disbursementSuccess && (
          <p style={{ color: "green" }}>{disbursementSuccess}</p>
        )}
      </div>

      <div style={sectionStyle}>
        <h2>Payment History</h2>

        <button
          style={buttonStyle}
          onClick={onLoadHistory}
          disabled={!selectedEmployeeId}
        >
          Load Payment History
        </button>

        {paymentHistory.length > 0 ? (
          <div>
            {paymentHistory.map((payment) => (
              <div
                key={payment.employeeSalaryId}
                style={{
                  border: "1px solid #ddd",
                  borderRadius: "6px",
                  padding: "12px",
                  margin: "10px auto",
                  maxWidth: "400px",
                  textAlign: "left",
                }}
              >
                <p>
                  Month:{" "}
                  {new Date(
                    payment.paymentMonth + "T00:00:00",
                  ).toLocaleDateString("en-IN", {
                    month: "long",
                    year: "numeric",
                  })}
                </p>
                <p>Amount: ₹{payment.amount}</p>
                <p>Status: {payment.status}</p>
                <p>Date: {payment.paymentDate}</p>
              </div>
            ))}
          </div>
        ) : (
          <p style={{ color: "#666" }}>
            {selectedEmployeeId
              ? "No payment history available. Click Load Payment History."
              : "Select an employee to view payment history."}
          </p>
        )}
      </div>

      {loading && <p style={{ textAlign: "center" }}>Loading...</p>}
    </div>
  );
}
