import { useContext, useState } from "react";
import { AppContext } from "../../Context/AppContext";
import "./CategoryList.css";
import { deleteCategory } from "../../Service/CategoryService";
import toast from 'react-hot-toast';


export default function CategoryList(){

    const{categories,setCategories} = useContext(AppContext);
    const[searchterm,setSearchterm] = useState("");
   
    const filteredCategories = categories.filter(category=>
      category.name.toLowerCase().includes(searchterm.toLowerCase())
    );


   const  deleteByCategoryId = async (categoryId) =>{
    try{
     const response =  await   deleteCategory(categoryId);

     if(response.status === 204){
       const updatedCategories =  categories.filter(category => category.categoryId !== categoryId)
       setCategories(updatedCategories);

       // dispalay a toast message
       toast.success("category deleted");
     }else{
      // display error toast msg
      toast.error("Unable to delete the category");

     }
    }catch(error){
      console.log(error)
      // display error toast message
       toast.error("Unable to delete the category");

    }
   }
    return(
        <div className="category-list-container" style={{height:'100vh',overflowY:'auto',overflowX:"hidden"}}>
            

            <div className="row pe-2">
              <div className="input-group mb-3">
                <input type="text" 
                name="keyword" 
                id="keyword" 
                placeholder="search by keyword" 
                className="form-control" onChange={(e)=>setSearchterm(e.target.value)}
                value={searchterm}/>

                <span className="input-group-text bg-warning">
                  <i className="bi bi-search"></i>
                </span>
                 
              </div>
            </div>

            <div className="row g-3 pe-2">
              {filteredCategories.map((category,idx)=>(
                <div key= {idx} className="col-12">
              <div  className="card p-3" style={{backgroundColor:'white'}}>
                                  <div className="d-flex align-items-center">
                                    <div style={{marginRight:'15px'}}>
                         <img src={category.imgUrl} alt={category.name} className="category-img"/>
                                    </div>
                               <div className="flex-grow-1" >
                                <h5 className="mb-1 text-dark">{category.name}</h5>
                                <p className="mb-0 text-dark">{category.items} Items</p>
                               </div>
                                  </div>
                 <button className="btn btn-danger btn-sm" 
                 onClick={()=>deleteByCategoryId(category.categoryId)}><i className="bi bi-trash"></i></button>
              </div>
              </div>

              ))}
            </div>

          
        </div>
    );
}