import { useContext, useState } from "react";
import "./Login.css";
import { toast } from 'react-hot-toast';
import { login } from "../../Service/AuthService";

import {useNavigate} from "react-router-dom";
import { AppContext } from "../../Context/AppContext";


export default function Login(){
    const { auth } = useContext(AppContext);
    const {setAuthData} =  useContext(AppContext);
    const navigate = useNavigate();
    const [loading,setLoading]=useState(false);
    const[data,setData] = useState({
        email:"",
        password:"",
    });

   const onchangeHandler = (e) => {
    const name = e.target.name;   // ✅ correct
    const value = e.target.value;

    setData((prevData) => ({
        ...prevData,
        [name]: value
    }));
}



    const onSubmitHandler= async (e)=>{

        e.preventDefault();
        setLoading(true);

        try{
            const response = await login(data);
            if(response.status === 200){
              toast.success("login successful");
              localStorage.setItem("token",response.data.token);
              localStorage.setItem("role",response.data.role);
              setAuthData(response.data.token,response.data.role);
              
              navigate("/home");
            
            }
        }catch(err){
            console.error(err);
            toast.error("Invalid email or password");
        }finally{
            setLoading(false);
        }
    }
   
    return(
        <div className="bg-light d-flex align-items-center  justify-content-center vh-100 login-background">
            <div className="card shadow-lg w-100" style={{maxWidth:'480px'}}>
                 
                 <div className="card-body">
                    <div className="text-center">
                      <h1 className="card-title ">Sign in</h1>
                      <p className="card-text text-muted">
                        Sign in below to access your account
                      </p>
                    </div>

                    <div className="mt-4">
                        <form onSubmit={onSubmitHandler}>
                           <div className="mb-4">
                            <label  htmlFor="email" className="form-label text-muted">Email Address</label>
                            <input type="text" name="email" id="email" placeholder="ash@gmail.com" className="form-control" onChange={onchangeHandler} value={data.email} />
                             </div> 


                             <div className="mb-4">
                            <label  htmlFor="password" className="form-label text-muted">Password</label>
                            <input type="password" name="password" id="password" placeholder="ash123" className="form-control"onChange={onchangeHandler} value={data.password} />
                             </div>

                             <div className="d-grid">
                              <button type="submit"className="btn btn-dark btn-lg" disabled={loading}>
                                {loading ? "Loading..." :"Sign in"}
                              </button>
                             </div>
                        </form>
                        
                        <div className="text-center mt-3">
                        <p className="mb-0 text-muted">
                           Don’t have an account?{" "}
                           {(!auth.token || auth.role === "ROLE_ADMIN") && (
  <span 
     onClick={() => navigate("/register")} 
     className="fw-semibold text-decoration-none"
     style={{cursor:"pointer"}}
  >
     Sign Up
  </span>
)}

                        </p>
                        </div>

                    </div>
                 </div>
               
            </div>
        </div>
    );
}