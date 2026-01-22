 import { useState } from "react";
import { createApproval, fetchApprovals } from "../api/approvalApi";

function CreateApproval({ setApprovals }) {
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");

  const submit = async () => {
    if (!title || !description) return;

    await createApproval({ title, description });

    const updated = await fetchApprovals();
    setApprovals(updated);

    setTitle("");
    setDescription("");
  };

  return (
    <div className="card form">
      <h2>Create Approval Request</h2>

      <input
        placeholder="Title"
        value={title}
        onChange={(e) => setTitle(e.target.value)}
      />

      <textarea
        placeholder="Description"
        value={description}
        onChange={(e) => setDescription(e.target.value)}
      />

      <button className="btn-submit" onClick={submit}>
        Submit
      </button>
    </div>
  );
}

export default CreateApproval;
