 import React from "react";
import ReactDOM from "react-dom/client";
import App from "./App";
import "./index.css";
import { RoleProvider } from "./context/RoleContext";
import { ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";

ReactDOM.createRoot(document.getElementById("root")).render(
  <React.StrictMode>
    <RoleProvider>
      <App />
      <ToastContainer position="top-right" autoClose={2500} />
    </RoleProvider>
  </React.StrictMode>
);
