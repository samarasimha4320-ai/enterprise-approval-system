 import { approveApproval } from "../services/approvalApi";

function AdminPanel({ request, onAction }) {
  const handleApprove = async () => {
    await approveApproval(request.id, "admin1", "ROLE_ADMIN");
    onAction();
  };

  return (
    <>
      {request.status === "REVIEWED" && (
        <button onClick={handleApprove}>Admin Final Approve</button>
      )}
    </>
  );
}

export default AdminPanel;
