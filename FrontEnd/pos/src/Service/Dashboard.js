import axios from "axios";

export const fetchDashBoardData = async () =>{

   return await  axios.get("http://localhost:8081/dashboard",
        {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
        }
    )
}