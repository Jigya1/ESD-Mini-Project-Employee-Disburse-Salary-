export function AdminView({
  employees,
  currentEmployeeId,
  loading,
  error,
  onRoleChange,
  onLogout,
}) {
  const sectionStyle = {
    padding: "20px",
    borderBottom: "1px solid #ddd",
  };

  const buttonStyle = {
    padding: "8px 14px",
    margin: "6px",
    cursor: "pointer",
  };

  const selectStyle = {
    padding: "8px",
    marginTop: "8px",
    minWidth: "180px",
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
      {/* Header */}
      <div
        style={{
          ...sectionStyle,
          backgroundColor: "#f5f5f5",
          textAlign: "center",
        }}
      >
        <h1 style={{ margin: "10px", fontSize: "32px" }}>Admin Dashboard</h1>

        <button style={buttonStyle} onClick={onLogout}>
          Logout
        </button>
      </div>

      {/* Employee Management */}
      <div style={sectionStyle}>
        <h2 style={{ textAlign: "center" }}>Employee Management</h2>

        {loading && <p style={{ textAlign: "center" }}>Loading employees...</p>}

        {error && <p style={{ color: "red", textAlign: "center" }}>{error}</p>}

        {!loading && employees.length === 0 && (
          <p style={{ textAlign: "center", color: "#666" }}>
            No employees found.
          </p>
        )}

        <div
          style={{
            display: "grid",
            gridTemplateColumns: "repeat(auto-fit, minmax(260px, 1fr))",
            gap: "16px",
          }}
        >
          {employees.map((employee) => (
            <div
              key={employee.employeeId}
              style={{
                border: "1px solid #ddd",
                borderRadius: "6px",
                padding: "18px",
              }}
            >
              <h3>
                {employee.firstName} {employee.lastName}
              </h3>

              <p>Email: {employee.email}</p>
              <p>Department: {employee.departmentName}</p>
              <p style={{ margin: "12px 0" }}>
                <strong>Role:</strong>{" "}
                <span
                  style={{
                    display: "inline-block",
                    padding: "5px 12px",
                    borderRadius: "15px",
                    fontSize: "13px",
                    fontWeight: "bold",
                    color: "white",
                    backgroundColor:
                      employee.roleName === "ADMIN" ? "#7e57c2" : "#1976d2",
                  }}
                >
                  {employee.roleName}
                </span>
              </p>

              <label>
                Change Role:
                <br />
                <select
                  style={selectStyle}
                  value={employee.roleName}
                  disabled={employee.employeeId === currentEmployeeId}
                  onChange={(event) =>
                    onRoleChange(employee.employeeId, event.target.value)
                  }
                >
                  <option value="ADMIN">ADMIN</option>
                  <option value="NORMAL_USER">NORMAL_USER</option>
                </select>
              </label>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}
