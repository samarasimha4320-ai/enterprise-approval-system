 import { useEffect, useState } from "react";
import { fetchApprovals } from "./api/approvalApi";
import CreateApproval from "./components/CreateApproval";
import ApprovalList from "./components/ApprovalList";
import { RoleProvider, useRole } from "./context/RoleContext";

function MainApp() {
  const [approvals, setApprovals] = useState([]);
  const { role, setRole } = useRole();

  useEffect(() => {
    fetchApprovals().then(setApprovals);
  }, []);

  return (
    <div className="app">
      <div className="header">
        <h1>Enterprise Approval System</h1>

        <div className="role-switch">
          Role:&nbsp;
          <select value={role} onChange={(e) => setRole(e.target.value)}>
            <option value="USER">USER</option>
            <option value="MANAGER">MANAGER</option>
            <option value="ADMIN">ADMIN</option>
          </select>
        </div>
      </div>

      {role === "USER" && (
        <CreateApproval setApprovals={setApprovals} />
      )}

      <ApprovalList
        approvals={approvals}
        setApprovals={setApprovals}
      />
    </div>
  );
}

export default function App() {
  return (
    <RoleProvider>
      <MainApp />
    </RoleProvider>
  );
}
