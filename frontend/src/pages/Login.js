import { useState } from "react";
import { loginUser } from "../services/api";

function Login() {

  const [phone, setPhone] = useState("");
  const [password, setPassword] = useState("");

  const handleLogin = async () => {
    const token = await loginUser({ phone, password });

    console.log("JWT:", token);

    // Store token
    localStorage.setItem("token", token);

    alert("Login Successful");
  };

  return (
    <div>
      <h2>Login</h2>

      <input placeholder="Phone" onChange={(e) => setPhone(e.target.value)} />
      <input placeholder="Password" type="password" onChange={(e) => setPassword(e.target.value)} />

      <button onClick={handleLogin}>Login</button>
    </div>
  );
}

export default Login;
