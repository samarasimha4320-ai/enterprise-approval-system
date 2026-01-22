 import ApprovalCard from "./ApprovalCard";
import { useRole } from "../context/RoleContext";

function ApprovalList({ approvals, setApprovals }) {
  const { role } = useRole();

  const visible = approvals.filter(a => {
    if (role === "MANAGER") return a.status === "CREATED";
    if (role === "ADMIN") return a.status === "UNDER_REVIEW";
    return true;
  });

  return (
    <>
      <h2>Approval Requests</h2>

      {visible.length === 0 && <p>No requests found</p>}

      {visible.map(a => (
        <ApprovalCard
          key={a.id}
          approval={a}
          setApprovals={setApprovals}
        />
      ))}
    </>
  );
}

export default ApprovalList;
