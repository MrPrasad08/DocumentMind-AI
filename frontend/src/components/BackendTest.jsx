import { useState } from "react";
import API from "../services/api";

function BackendTest() {

    const [message, setMessage] = useState("");
    const [loading, setLoading] = useState(false);

    const checkBackend = async () => {

        try {
            setLoading(true);

            const response = await API.get("/test");

            setMessage(response.data);

        } catch (error) {

            console.error("Backend Error:", error);

            setMessage("Backend connection failed!");

        } finally {
            setLoading(false);
        }
    };

    return (
        <div>
            <h2>DocuMind AI</h2>

            <button onClick={checkBackend}>
                {loading ? "Connecting..." : "Check Backend"}
            </button>

            <p>{message}</p>
        </div>
    );
}

export default BackendTest;