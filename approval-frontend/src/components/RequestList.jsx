function RequestList({ requests, children }) {
  return (
    <div>
      <h2>Approval Requests</h2>
      {requests.map((r) => (
        <div key={r.id} style={{ border: "1px solid #ccc", margin: 10, padding: 10 }}>
          <p><b>Title:</b> {r.title}</p>
          <p><b>Description:</b> {r.description}</p>
          <p><b>Status:</b> {r.status}</p>
          {children && children(r)}
        </div>
      ))}
    </div>
  );
}

export default RequestList;
