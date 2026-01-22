 import {
  managerApprove,
  adminApprove,
  adminReject,
  fetchApprovals
} from "../api/approvalApi";
import { useRole } from "../context/RoleContext";

function ApprovalCard({ approval, setApprovals }) {
  const { role } = useRole();

  const refresh = async () => {
    setApprovals(await fetchApprovals());
  };

  return (
    <div className="card">
      <h3>{approval.title}</h3>
      <p>{approval.description}</p>

      <span className={`badge ${approval.status}`}>
        {approval.status}
      </span>

      <div style={{ marginTop: "12px" }}>
        {role === "MANAGER" && approval.status === "CREATED" && (
          <button
            className="btn-manager"
            onClick={async () => {
              await managerApprove(approval.id);
              refresh();
            }}
          >
            Manager Approve
          </button>
        )}

        {role === "ADMIN" && approval.status === "UNDER_REVIEW" && (
          <>
            <button
              className="btn-approve"
              onClick={async () => {
                await adminApprove(approval.id);
                refresh();
              }}
            >
              Admin Approve
            </button>

            <button
              className="btn-reject"
              onClick={async () => {
                await adminReject(approval.id);
                refresh();
              }}
            >
              Admin Reject
            </button>
          </>
        )}
      </div>
    </div>
  );
}

export default ApprovalCard;
