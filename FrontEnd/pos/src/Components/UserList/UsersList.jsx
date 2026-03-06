import React, { useState } from "react";
import toast from "react-hot-toast";
import { deleteUser } from "../../Service/UserService";

export default function Userlist({ users, setUsers }) {
  const [searchterm, setSearchterm] = useState("");

  const filteredUsers = users.filter(user =>
    user.name.toLowerCase().includes(searchterm.toLowerCase())
  );

  const deleteByUserId = async (id) => {
    try {
      await deleteUser(id);
      setUsers(prevUsers => prevUsers.filter(user => user.userId !== id));
      toast.success("User Deleted");
    } catch (error) {
      console.log(error);
      toast.error("Unable to delete the user");
    }
  };

  return (
    <div className="-list-container" style={{ height: '100vh', overflowY: 'auto', overflowX: "hidden" }}>
      <div className="row pe-2">
        <div className="input-group mb-3">
          <input
            type="text"
            name="keyword"
            id="keyword"
            placeholder="Search by keyword"
            className="form-control"
            onChange={(e) => setSearchterm(e.target.value)}
            value={searchterm}
          />
          <span className="input-group-text bg-warning">
            <i className="bi bi-search"></i>
          </span>
        </div>
      </div>

      <div className="row g-3 pe-2">
        {filteredUsers.map((user, idx) => (
          <div key={idx} className="col-12">
            <div className="card p-3 bg-white">
              <div className="d-flex align-items-center">
                <div className="flex-grow-1">
                  <h5 className="mb-1 text-dark">{user.name}</h5>
                  <p className="mb-0 text-dark">{user.email}</p>
                </div>
                <button className="btn btn-danger btn-sm" onClick={() => deleteByUserId(user.userId)}>
                  <i className="bi bi-trash"></i>
                </button>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
