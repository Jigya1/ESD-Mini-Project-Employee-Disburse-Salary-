import { useState, useEffect } from "react";
import { apiFetch } from "../api/client";

export function useSalary() {
  const [selectedEmployeeId, setSelectedEmployeeId] = useState("");
  const [salaryDetails, setSalaryDetails] = useState(null);
  const [paymentHistory, setPaymentHistory] = useState([]);
  const [paymentMonth, setPaymentMonth] = useState(() => {
    const now = new Date();
    return `${now.getFullYear()}-${String(now.getMonth() + 1).padStart(2, "0")}`;
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [salarySuccess, setSalarySuccess] = useState("");
  const [disbursementSuccess, setDisbursementSuccess] = useState("");
  const [selectedBulkEmployeeIds, setSelectedBulkEmployeeIds] = useState([]);

  useEffect(() => {
    if (!selectedEmployeeId) {
      setSalaryDetails(null);
      setPaymentHistory([]);
      return;
    }

    async function loadSalaryDetails() {
      setLoading(true);
      setError("");

      try {
        const data = await apiFetch(`/api/salaries/${selectedEmployeeId}`);
        setSalaryDetails(data);
      } catch (err) {
        setSalaryDetails(null);
        setError(err.message);
      } finally {
        setLoading(false);
      }
    }

    loadSalaryDetails();
  }, [selectedEmployeeId]);

  function handleEmployeeSelect(employeeId) {
    setSelectedEmployeeId(employeeId);
    setPaymentHistory([]);
  }

  function handleSalaryFieldChange(field, value) {
    setSalaryDetails((previous) => ({
      ...previous,
      [field]: value,
    }));
  }

  function handleBulkEmployeeSelection(employeeId) {
    setSelectedBulkEmployeeIds((previousIds) => {
      if (previousIds.includes(employeeId)) {
        return previousIds.filter((id) => id !== employeeId);
      }

      return [...previousIds, employeeId];
    });
  }

  async function saveSalary() {
    if (!selectedEmployeeId || !salaryDetails) return;

    setLoading(true);
    setError("");
    setSalarySuccess("");

    try {
      const updated = await apiFetch(`/api/salaries/${selectedEmployeeId}`, {
        method: "PUT",
        body: JSON.stringify({
          basicSalary: Number(salaryDetails.basicSalary),
          allowances: Number(salaryDetails.allowances),
          deductions: Number(salaryDetails.deductions),
        }),
      });

      setSalaryDetails(updated);
      setSalarySuccess("Salary details saved successfully!");
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  async function disburseSalary() {
    if (!selectedEmployeeId) return;

    setLoading(true);
    setError("");
    setDisbursementSuccess("");

    try {
      await apiFetch("/api/payments/disburse", {
        method: "POST",
        body: JSON.stringify({
          employeeId: Number(selectedEmployeeId),
          paymentMonth: `${paymentMonth}-01`,
        }),
      });

      await loadPaymentHistory();
      setDisbursementSuccess("Salary disbursed successfully!");
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  async function disburseBulkSalary(selectedEmployeeIds) {
    if (!selectedEmployeeIds || selectedEmployeeIds.length === 0) {
      setError("Please select at least one employee.");
      return;
    }

    setLoading(true);
    setError("");
    setDisbursementSuccess("");

    try {
      await apiFetch(
        `/api/payments/disburse/bulk?paymentMonth=${paymentMonth}-01`,
        {
          method: "POST",
          body: JSON.stringify(selectedEmployeeIds),
        },
      );

      setDisbursementSuccess(
        "Selected employees' salaries disbursed successfully!",
      );
      setSelectedBulkEmployeeIds([]);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  async function loadPaymentHistory() {
    if (!selectedEmployeeId) return;

    try {
      const data = await apiFetch(
        `/api/payments/history/${selectedEmployeeId}`,
      );
      setPaymentHistory(data);
    } catch (err) {
      setError(err.message);
    }
  }

  return {
    selectedEmployeeId,
    salaryDetails,
    paymentHistory,
    paymentMonth,
    loading,
    error,
    salarySuccess,
    disbursementSuccess,
    handleEmployeeSelect,
    handleSalaryFieldChange,
    setPaymentMonth,
    saveSalary,
    disburseSalary,
    disburseBulkSalary,
    loadPaymentHistory,
    selectedBulkEmployeeIds,
    handleBulkEmployeeSelection,
  };
}
