import { useState, useEffect } from "react";

export function useAuth() {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    async function checkLogin() {
      try {
        const response = await fetch("http://localhost:8080/api/auth/me", {
          credentials: "include",
        });

        if (response.ok) {
          const data = await response.json();
          setUser(data);
        } else {
          setUser(null);
        }
      } catch (err) {
        setError("Unable to connect to server");
      } finally {
        setLoading(false);
      }
    }

    checkLogin();
  }, []);

  function login() {
    window.location.href = "http://localhost:8080/oauth2/authorization/google";
  }

  function logout() {
    window.location.href = "http://localhost:8080/logout";
  }

  return { user, loading, error, login, logout };
}
