import { useState } from "react";
import { registerUser } from "../services/api";

function Register() {

  const [form, setForm] = useState({
    phone: "",
    email: "",
    passwordHash: ""
  });

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = async () => {
    const res = await registerUser(form);
    console.log(res);
    alert("User Registered");
  };

  return (
    <div>
      <h2>Register</h2>

      <input name="phone" placeholder="Phone" onChange={handleChange} />
      <input name="email" placeholder="Email" onChange={handleChange} />
      <input name="passwordHash" placeholder="Password" type="password" onChange={handleChange} />

      <button onClick={handleSubmit}>Register</button>
    </div>
  );
}

export default Register;
