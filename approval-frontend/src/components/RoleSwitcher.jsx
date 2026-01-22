import { useRole } from "../context/RoleContext";

function RoleSwitcher() {
  const { role, setRole } = useRole();

  return (
    <div style={{ marginBottom: "20px", textAlign: "center" }}>
      <span style={{ marginRight: "10px", fontWeight: "bold" }}>
        Current Role:
      </span>

      <select
        value={role}
        onChange={(e) => setRole(e.target.value)}
        style={{
          padding: "6px",
          borderRadius: "6px",
          background: "#334155",
          color: "white",
          border: "none"
        }}
      >
        <option value="USER">USER</option>
        <option value="MANAGER">MANAGER</option>
        <option value="ADMIN">ADMIN</option>
      </select>
    </div>
  );
}

export default RoleSwitcher;
