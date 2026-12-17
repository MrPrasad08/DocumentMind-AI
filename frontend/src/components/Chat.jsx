import { useState } from "react";
import API from "../services/api";
import "./Chat.css";

function Chat() {

    const [message, setMessage] = useState("");
    const [chats, setChats] = useState([]);
    const [loading, setLoading] = useState(false);

    const sendMessage = async () => {

        if (!message.trim() || loading) return;

        const userMessage = message;

        setChats(prev => [
            ...prev,
            { role: "user", content: userMessage }
        ]);

        setMessage("");
        setLoading(true);

        try {

            const response = await API.post("/ai/chat", {
                message: userMessage
            });

            setChats(prev => [
                ...prev,
                {
                    role: "assistant",
                    content: response.data
                }
            ]);

        } catch (error) {

            console.error(error);

            setChats(prev => [
                ...prev,
                {
                    role: "assistant",
                    content: "Something went wrong. Please try again."
                }
            ]);

        } finally {

            setLoading(false);

        }
    };

    return (

        <div className="chat-container">

            <h1>DocuMind AI</h1>

            <p className="subtitle">
                Your Intelligent AI Assistant
            </p>

            <div className="chat-box">

                {chats.length === 0 && (
                    <div className="welcome">
                        <h2>Hello! Welcome to DocuMind AI</h2>
                        <p>Ask me anything.</p>
                    </div>
                )}

                {chats.map((chat, index) => (

                    <div
                        key={index}
                        className={`message ${chat.role}`}
                    >
                        <strong>
                            {chat.role === "user" ? "You" : "AI"}
                        </strong>

                        <p>{chat.content}</p>

                    </div>

                ))}

                {loading && (
                    <div className="message assistant">
                        AI is thinking...
                    </div>
                )}

            </div>

            <div className="input-area">

                <input
                    type="text"
                    placeholder="Ask anything..."
                    value={message}
                    onChange={(e) => setMessage(e.target.value)}
                    onKeyDown={(e) => {
                        if (e.key === "Enter") sendMessage();
                    }}
                />

                <button
                    onClick={sendMessage}
                    disabled={loading}
                >
                    Send
                </button>

            </div>

        </div>

    );

}

export default Chat;