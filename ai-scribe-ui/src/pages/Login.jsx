import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";

export default function Login() {

    const navigate = useNavigate();

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");

    const login = async () => {

        try {

            const response = await api.post(
                "/auth/login",
                {
                    username,
                    password
                }
            );

            localStorage.setItem(
                "token",
                response.data.token
            );

            localStorage.setItem(
                "role",
                response.data.role
            );

            localStorage.setItem(
               "providerId",
               response.data.providerId
            );

            localStorage.setItem(
               "username",
               response.data.username
            );

            if (response.data.role === "ADMIN") {
                navigate("/admin");
            } else {
                navigate("/provider");
            }

        } catch (error) {

            alert("Invalid username or password");

            console.log(error);
        }
    };

    return (

        <div
            style={{
                width: "350px",
                margin: "100px auto"
            }}
        >

            <h2>AI Clinical Scribe</h2>

            <input
                placeholder="Username"
                value={username}
                onChange={(e) =>
                    setUsername(e.target.value)
                }
            />

            <br /><br />

            <input
                type="password"
                placeholder="Password"
                value={password}
                onChange={(e) =>
                    setPassword(e.target.value)
                }
            />

            <br /><br />

            <button onClick={login}>
                Login
            </button>

        </div>
    );
}