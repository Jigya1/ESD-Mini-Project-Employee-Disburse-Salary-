import { useState, useEffect } from "react";
import { apiFetch } from "../api/client";

export function useEmployees(role) {
  const [employees, setEmployees] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  useEffect(() => {
    if (!role) return;

    async function loadEmployees() {
      setLoading(true);
      setError("");

      try {
        const endpoint =
          role === "ADMIN" ? "/api/admin/employees" : "/api/employees";

        const data = await apiFetch(endpoint);
        setEmployees(data);
      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    }

    loadEmployees();
  }, [role]);

  async function updateRole(employeeId, roleName) {
    try {
      const updatedEmployee = await apiFetch(
        `/api/admin/employees/${employeeId}/role`,
        {
          method: "PUT",
          body: JSON.stringify({ roleName }),
        },
      );

      setEmployees((previous) =>
        previous.map((employee) =>
          employee.employeeId === employeeId ? updatedEmployee : employee,
        ),
      );
    } catch (err) {
      setError(err.message);
    }
  }

  return { employees, loading, error, updateRole };
}
