 import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080/api/approvals",
});

export const fetchApprovals = () => API.get("/");
export const createApproval = (data) => API.post("/", data);

export const managerReview = (id) =>
  API.put(`/${id}/review?approver=manager1&role=ROLE_MANAGER`);

export const adminApprove = (id) =>
  API.put(`/${id}/approve?approver=admin1&role=ROLE_ADMIN`);

export const adminReject = (id) =>
  API.put(`/${id}/reject?approver=admin1&role=ROLE_ADMIN`);
