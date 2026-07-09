import { useNavigate } from "react-router-dom";

export default function Navbar() {

    const navigate = useNavigate();

    const username = localStorage.getItem("username");
    const role = localStorage.getItem("role");


    const logout = () => {

        localStorage.removeItem("token");
        localStorage.removeItem("role");
        localStorage.removeItem("providerId");
        localStorage.removeItem("username");

        navigate("/");
    };


    return (
        <nav
            style={{
                display: "flex",
                justifyContent: "space-between",
                alignItems: "center",
                padding: "15px",
                background: "#333",
                color: "white"
            }}
        >

            <div>
                <h3>
                    AI Clinical Scribe
                </h3>
            </div>


            <div>

                <span style={{ marginRight: "20px" }}>
                    {username} ({role})
                </span>


                <button onClick={logout}>
                    Logout
                </button>

            </div>

        </nav>
    );
}