 import { reviewApproval } from "../services/approvalApi";

function ManagerPanel({ request, onAction }) {
  const handleReview = async () => {
    await reviewApproval(request.id, "manager1", "ROLE_MANAGER");
    onAction();
  };

  return (
    <>
      {request.status === "CREATED" && (
        <button onClick={handleReview}>Manager Approve</button>
      )}
    </>
  );
}

export default ManagerPanel;
