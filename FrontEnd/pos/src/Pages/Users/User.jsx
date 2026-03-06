import { useContext, useEffect, useState } from "react";
import UserForm from "../../Components/UserForm/UserForm";
import Userlist from "../../Components/UserList/UsersList";
import "./User.css";
import toast from "react-hot-toast";
import { fetchUser } from "../../Service/UserService";


export default function User(){
 const [users,setUsers] = useState([]);
const [loading,setLoading] = useState(false);


 const role = localStorage.getItem("role");

  useEffect(()=>{
 async function loadUsers(){
  try{

     setLoading(true);
     const response = await fetchUser();
     // Admin exclude karaycha
//       const loggedInUserId = localStorage.getItem("userId"); // login response madhe set kar
// const onlyUsers = response.data.filter(
//   user => user.role !== "ROLE_ADMIN" || user.userId === loggedInUserId
// );
// setUsers(onlyUsers);

     setUsers(response.data);
  }catch(error){
 console.error(error);
 toast.error("Unable to fetch Users");
  }finally{
    setLoading(false);
  }
 }
 loadUsers();
  },[]);

    return (
        <div className="user-container text-dark">
      <div className="left-column">
       <UserForm setUsers={setUsers}/>
      </div>

      <div className="right-column">
       <Userlist users={users} setUsers={setUsers}/>
      </div>
      </div>
    );
}