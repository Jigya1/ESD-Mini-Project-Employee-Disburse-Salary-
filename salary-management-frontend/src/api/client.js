const API_BASE_URL = "http://localhost:8080";

export async function apiFetch(url, options = {}) {
  const method = (options.method || "GET").toUpperCase();

  const headers = {
    "Content-Type": "application/json",
    ...options.headers,
  };

  // Fetch CSRF token for requests that modify data
  if (["POST", "PUT", "DELETE", "PATCH"].includes(method)) {
    const csrfResponse = await fetch(`${API_BASE_URL}/api/csrf`, {
      credentials: "include",
    });

    if (!csrfResponse.ok) {
      throw new Error("Unable to obtain CSRF token");
    }

    const csrfData = await csrfResponse.json();
    headers["X-XSRF-TOKEN"] = csrfData.token;
  }

  const response = await fetch(`${API_BASE_URL}${url}`, {
    ...options,
    method,
    credentials: "include",
    headers,
  });

  if (!response.ok) {
    const errorData = await response.json().catch(() => ({}));

    const errorMessage =
      errorData.error ||
      errorData.message ||
      Object.entries(errorData)
        .map(([field, message]) => `${field}: ${message}`)
        .join(", ") ||
      "Something went wrong";

    throw new Error(errorMessage);
  }

  if (response.status === 204) {
    return null;
  }

  return response.json();
}
