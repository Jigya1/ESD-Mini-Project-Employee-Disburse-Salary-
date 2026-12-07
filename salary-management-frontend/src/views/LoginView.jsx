export function LoginView({ loading, error, onLogin }) {
  if (loading) {
    return <h2>Checking login...</h2>;
  }

  return (
    <div>
      <h1>Salary Management System</h1>
      <p>Sign in using your registered Google account.</p>

      {error && <p>{error}</p>}

      <button onClick={onLogin}>Sign in with Google</button>
    </div>
  );
}
