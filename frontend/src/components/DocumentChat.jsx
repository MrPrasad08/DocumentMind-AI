import React, { useState, useRef, useEffect } from "react";
import API from "../services/api";
import "./DocumentChat.css";

const SUGGESTIONS = [
    "Summarize the main points",
    "What are the key takeaways?",
    "List important dates and numbers",
];

const formatSize = (bytes = 0) =>
    bytes > 1048576
        ? `${(bytes / 1048576).toFixed(1)} MB`
        : `${Math.max(1, Math.round(bytes / 1024))} KB`;

/* Small inline icons */
const Icon = ({ d, size = 20 }) => (
    <svg width={size} height={size} viewBox="0 0 24 24" fill="none" stroke="currentColor"
        strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" aria-hidden="true">
        {d}
    </svg>
);
const IconUpload = <Icon d={<><path d="M12 16V4" /><path d="m7 9 5-5 5 5" /><path d="M5 20h14" /></>} />;
const IconFile = <Icon d={<><path d="M14 3H7a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V8z" /><path d="M14 3v5h5" /></>} />;
const IconSend = <Icon size={18} d={<><path d="m22 2-7 20-4-9-9-4z" /><path d="M22 2 11 13" /></>} />;
const IconClose = <Icon size={16} d={<><path d="M18 6 6 18" /><path d="m6 6 12 12" /></>} />;
const IconSpark = <Icon size={18} d={<><path d="M12 3l1.8 5.2L19 10l-5.2 1.8L12 17l-1.8-5.2L5 10l5.2-1.8z" /></>} />;
const IconCopy = <Icon size={14} d={<><rect x="9" y="9" width="11" height="11" rx="2" /><path d="M5 15V6a2 2 0 0 1 2-2h9" /></>} />;

function DocumentChat() {

    const [file, setFile] = useState(null);
    const [uploaded, setUploaded] = useState(false);
    const [documentId, setDocumentId] = useState("");

    const [loading, setLoading] = useState(false);
    const [action, setAction] = useState("");       // upload | summary | ask
    const [dragging, setDragging] = useState(false);
    const [toast, setToast] = useState(null);
    const [copiedIndex, setCopiedIndex] = useState(null);

    const [summary, setSummary] = useState("");
    const [question, setQuestion] = useState("");
    const [messages, setMessages] = useState([]);

    const fileInput = useRef(null);
    const messagesRef = useRef(null);

    // Toast helper (replaces alert popups)
    const notify = (text, type = "info") => setToast({ text, type, id: Date.now() });

    useEffect(() => {
        if (!toast) return;
        const timer = setTimeout(() => setToast(null), 3500);
        return () => clearTimeout(timer);
    }, [toast]);

    // Auto-scroll chat to newest message
    useEffect(() => {
        const box = messagesRef.current;
        if (box) box.scrollTo({ top: box.scrollHeight, behavior: "smooth" });
    }, [messages, loading]);

    // PDF Upload
    const handleUpload = async () => {

        if (!file) {
            notify("Please select a PDF first", "error");
            return;
        }

        const formData = new FormData();
        formData.append("file", file);

        try {

            setLoading(true);
            setAction("upload");

            const response = await API.post("api/documents/upload", formData);

            setDocumentId(response.data.documentId);
            setUploaded(true);

            setSummary("");
            setMessages([]);

            notify(response.data.message || "PDF uploaded successfully", "success");

        } catch (error) {

            console.error(error);
            notify(error.response?.data?.error || "PDF upload failed", "error");

        } finally {

            setLoading(false);
            setAction("");

        }
    };


    // Generate PDF Summary
    const handleSummary = async () => {

        if (!file || !uploaded) {
            notify("Please upload your PDF first", "error");
            return;
        }

        const formData = new FormData();
        formData.append("file", file);

        try {

            setLoading(true);
            setAction("summary");
            setSummary("");

            const response = await API.post("api/documents/summary", formData);

            setSummary(response.data.summary);

        } catch (error) {

            console.error(error);
            notify(error.response?.data?.error || "Summary generation failed", "error");

        } finally {

            setLoading(false);
            setAction("");

        }
    };


    // Ask Question About Selected PDF
    const handleAsk = async (text) => {

        const userQuestion = (typeof text === "string" ? text : question).trim();

        if (!userQuestion) {
            return;
        }

        if (!documentId) {
            notify("Please upload a PDF first", "error");
            return;
        }

        setMessages(previous => [...previous, { role: "user", text: userQuestion }]);
        setQuestion("");

        try {

            setLoading(true);
            setAction("ask");

            const response = await API.post("api/documents/chat", {
                question: userQuestion,
                documentId: documentId
            });

            setMessages(previous => [
                ...previous,
                { role: "assistant", text: response.data.answer }
            ]);

        } catch (error) {

            console.error(error);

            setMessages(previous => [
                ...previous,
                {
                    role: "assistant",
                    text:
                        error.response?.data?.error ||
                        "Something went wrong. Please try again."
                }
            ]);

        } finally {

            setLoading(false);
            setAction("");

        }
    };


    // Select / replace a PDF (from browse or drag & drop)
    const selectFile = (selectedFile) => {

        if (selectedFile && selectedFile.type !== "application/pdf" &&
            !selectedFile.name.toLowerCase().endsWith(".pdf")) {
            notify("Only PDF files are supported", "error");
            return;
        }

        setFile(selectedFile || null);

        // Reset previous document information
        setUploaded(false);
        setDocumentId("");
        setSummary("");
        setMessages([]);
    };

    const handleFileChange = (event) => {
        selectFile(event.target.files[0]);
        event.target.value = "";
    };

    const handleDrop = (event) => {
        event.preventDefault();
        setDragging(false);
        selectFile(event.dataTransfer.files[0]);
    };

    const copyText = async (text, index) => {
        try {
            await navigator.clipboard.writeText(text);
            setCopiedIndex(index);
            setTimeout(() => setCopiedIndex(null), 1500);
        } catch {
            notify("Could not copy text", "error");
        }
    };

    const step = !file ? 1 : !uploaded ? 2 : 3;
    const steps = ["Choose PDF", "Upload", "Ask questions"];


    return (

        <div className="dm-app">

            {/* Header */}
            <header className="dm-header">
                <div className="dm-logo">{IconFile}</div>
                <div>
                    <h1>DocuMind AI</h1>
                    <p>Upload a PDF, get a quick summary, and ask it anything.</p>
                </div>
            </header>

            <main className="dm-grid">

                {/* LEFT: Document panel */}
                <section className="dm-panel dm-doc">

                    <ol className="dm-steps">
                        {steps.map((label, i) => (
                            <li key={label}
                                className={step > i + 1 ? "done" : step === i + 1 ? "active" : ""}>
                                <span>{step > i + 1 ? "✓" : i + 1}</span>
                                {label}
                            </li>
                        ))}
                    </ol>

                    {!file ? (
                        <div
                            className={`dm-drop ${dragging ? "dragging" : ""}`}
                            onClick={() => fileInput.current?.click()}
                            onDragOver={(e) => { e.preventDefault(); setDragging(true); }}
                            onDragLeave={() => setDragging(false)}
                            onDrop={handleDrop}
                            role="button"
                            tabIndex={0}
                            onKeyDown={(e) => e.key === "Enter" && fileInput.current?.click()}
                        >
                            <div className="dm-drop-icon">{IconUpload}</div>
                            <strong>Drop your PDF here</strong>
                            <span>or click to browse your files</span>
                        </div>
                    ) : (
                        <div className="dm-file">
                            <div className="dm-file-icon">{IconFile}</div>
                            <div className="dm-file-info">
                                <strong title={file.name}>{file.name}</strong>
                                <span>{formatSize(file.size)}{uploaded && " · Ready"}</span>
                            </div>
                            <button className="dm-icon-btn" onClick={() => selectFile(null)}
                                disabled={loading} aria-label="Remove file">
                                {IconClose}
                            </button>
                        </div>
                    )}

                    <input
                        ref={fileInput}
                        type="file"
                        accept=".pdf,application/pdf"
                        onChange={handleFileChange}
                        hidden
                    />

                    <div className="dm-actions">
                        <button className="dm-btn primary" onClick={handleUpload}
                            disabled={loading || !file || uploaded}>
                            {action === "upload" && <span className="dm-spinner" />}
                            {action === "upload" ? "Uploading..." : uploaded ? "Uploaded" : "Upload PDF"}
                        </button>

                        <button className="dm-btn soft" onClick={handleSummary}
                            disabled={loading || !uploaded}>
                            {action === "summary" ? <span className="dm-spinner dark" /> : IconSpark}
                            {action === "summary" ? "Summarizing..." : "Generate Summary"}
                        </button>
                    </div>

                    {uploaded && (
                        <div className="dm-success">
                            <strong>PDF uploaded successfully!</strong>
                            <span>Document ID: {documentId}</span>
                        </div>
                    )}

                    {action === "summary" && (
                        <div className="dm-skeleton">
                            <i /><i /><i style={{ width: "70%" }} />
                        </div>
                    )}

                    {summary && (
                        <div className="dm-summary">
                            <h2>{IconSpark} AI Generated Summary</h2>
                            <div className="dm-summary-text">{summary}</div>
                        </div>
                    )}

                </section>


                {/* RIGHT: Chat panel */}
                <section className="dm-panel dm-chat">

                    <div className="dm-chat-head">
                        <div>
                            <h2>Chat with your PDF</h2>
                            <span>{uploaded ? file?.name : "No document yet"}</span>
                        </div>
                        <em className={uploaded ? "online" : ""}>
                            {uploaded ? "Ready" : "Waiting for PDF"}
                        </em>
                    </div>

                    <div className="dm-messages" ref={messagesRef}>

                        {messages.length === 0 && (
                            <div className="dm-empty">
                                <div className="dm-empty-icon">{IconSpark}</div>
                                <h3>{uploaded ? "Ask your first question" : "Upload a PDF to begin"}</h3>
                                <p>
                                    {uploaded
                                        ? "Try one of these, or type your own below."
                                        : "Add a document on the left and your chat will open up here."}
                                </p>
                                {uploaded && (
                                    <div className="dm-chips">
                                        {SUGGESTIONS.map((s) => (
                                            <button key={s} onClick={() => handleAsk(s)} disabled={loading}>
                                                {s}
                                            </button>
                                        ))}
                                    </div>
                                )}
                            </div>
                        )}

                        {messages.map((message, index) => (
                            <div key={index} className={`dm-msg ${message.role}`}>
                                <div className="dm-avatar">
                                    {message.role === "user" ? "You" : "AI"}
                                </div>
                                <div className="dm-bubble">
                                    <p>{message.text}</p>
                                    {message.role === "assistant" && (
                                        <button className="dm-copy" onClick={() => copyText(message.text, index)}>
                                            {IconCopy} {copiedIndex === index ? "Copied" : "Copy"}
                                        </button>
                                    )}
                                </div>
                            </div>
                        ))}

                        {action === "ask" && (
                            <div className="dm-msg assistant">
                                <div className="dm-avatar">AI</div>
                                <div className="dm-bubble typing"><i /><i /><i /></div>
                            </div>
                        )}

                    </div>

                    {/* Question Input */}
                    <div className="dm-input">
                        <input
                            type="text"
                            placeholder={uploaded ? "Ask something about your PDF..." : "Upload a PDF to start chatting"}
                            value={question}
                            onChange={(e) => setQuestion(e.target.value)}
                            onKeyDown={(e) => {
                                if (e.key === "Enter" && !loading) {
                                    handleAsk();
                                }
                            }}
                            disabled={!uploaded || loading}
                        />
                        <button onClick={() => handleAsk()}
                            disabled={loading || !uploaded || !question.trim()}
                            aria-label="Send question">
                            {IconSend}
                            <span>Ask</span>
                        </button>
                    </div>

                </section>

            </main>

            {/* Toast message */}
            {toast && (
                <div key={toast.id} className={`dm-toast ${toast.type}`} role="status">
                    {toast.text}
                </div>
            )}

        </div>

    );

}

export default DocumentChat;
