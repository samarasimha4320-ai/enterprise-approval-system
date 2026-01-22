
import { useState } from "react";
import { createApproval } from "../services/approvalApi";

function CreateRequest({ onSuccess }) {
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();

    await createApproval({
      title,
      description,
      requestedBy: "user1",
    });

    setTitle("");
    setDescription("");
    onSuccess();
  };

  return (
    <div>
      <h2>Create Approval Request</h2>
      <form onSubmit={handleSubmit}>
        <input
          placeholder="Title"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
        />
        <br />
        <textarea
          placeholder="Description"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          required
        />
        <br />
        <button type="submit">Submit</button>
      </form>
    </div>
  );
}

export default CreateRequest;
