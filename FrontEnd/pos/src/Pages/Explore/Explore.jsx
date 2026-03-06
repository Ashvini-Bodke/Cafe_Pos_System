import { useContext, useState } from "react";
import "./Explore.css"
import { AppContext } from "../../Context/AppContext";
import DisplayCategory from "../../Components/DisplayCategory/DisplayCategory";
import DisplayItems from "../../Components/DisplayItems/DisplayItems";
import CustomerForm from './../../Components/CustomerForm/CustomerForm';
import CartItems from "../../Components/CartItems/CartItems";
import CartSummary from './../../Components/CartSummary/CartSummary';
export default function Explore(){
   const{categories} = useContext(AppContext);
    const[selectedCategory,setSelectedCategory] = useState("");
    const[customerName,setCustomerName] = useState("");
    const[mobileNumber,setMobileNumber] = useState("");


    return (
       <div className="explore-container text-dark" >
          <div className="left-column">
             <div className="first-row" style={{overflowY:'auto'}}>
             <DisplayCategory 
             selectedCategory={selectedCategory}
             setSelectedCategory={setSelectedCategory}
             categories = {categories}
             
             />
             </div>
             <hr className="horizontal-line "/>
              <div className="second-row"style={{overflowY:'auto'}}>
                <DisplayItems selectedCategory={selectedCategory}/>
            </div>

          </div>


          <div className="right-column d-flex flex-column">
            <div className="customer-form-container" >
            <CustomerForm  
            customerName = {customerName}
            mobileNumber = {mobileNumber}
            setMobileNumber ={setMobileNumber}
            setCustomerName={setCustomerName}
            />
            </div>
 
      <hr className="my-0 text-dark" />
      <div className="cart-items-container" style={{height:'65%',overflowY:'auto'}}>
       <CartItems/>
      </div>

      <div className="cart-summary-conatiner" >
      <CartSummary  
            customerName = {customerName}
            mobileNumber = {mobileNumber}
            setMobileNumber ={setMobileNumber}
            setCustomerName={setCustomerName}
      />
      </div>
          </div>


       </div>
    );
}


