 import axios from "axios";

const BASE_URL = "http://localhost:8080/api/approvals";

export const fetchApprovals = async () => {
  const res = await axios.get(BASE_URL);
  return res.data;
};

export const createApproval = async (data) => {
  const res = await axios.post(BASE_URL, data);
  return res.data;
};

export const managerApprove = async (id) => {
  const res = await axios.put(
    `${BASE_URL}/${id}/review?approver=manager1&role=ROLE_MANAGER`
  );
  return res.data;
};

export const adminApprove = async (id) => {
  const res = await axios.put(
    `${BASE_URL}/${id}/approve?approver=admin1&role=ROLE_ADMIN`
  );
  return res.data;
};

export const adminReject = async (id) => {
  const res = await axios.put(
    `${BASE_URL}/${id}/reject?approver=admin1&role=ROLE_ADMIN`
  );
  return res.data;
};
