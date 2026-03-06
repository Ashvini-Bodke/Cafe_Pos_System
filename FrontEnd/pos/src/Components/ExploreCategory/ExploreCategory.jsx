// import "./ExploreCategory.css";

// export default function ExploreCategory({categoryName ,imgUrl,numberOfitems,isSelected,onClick}){
//     return (
//         <div className="d-flex bg-dark align-items-center p-3 rounded app-1 position-relative category-hover" 
//         style={{cursor:"pointer"}}
//         onClick={onClick}
//         >

//             <div  style={{position:"relative", marginRight:"15px"}}>
//                 <img src={imgUrl} alt={categoryName} className="category-image" />
//             </div>
                
//                 <div >
//                  <h6 className="text-white mb-0">{categoryName}</h6>
//                  <p className="text-white mb-0">{numberOfitems} Items</p>
//                 </div>
//                 {isSelected && <div className="active-category"></div>}
//         </div>
//     );
// }


import "./ExploreCategory.css";

export default function ExploreCategory({ categoryName, imgUrl, isSelected, onClick }) {
    return (
        <div 
            className={`category-card ${isSelected ? 'selected' : ''}`}
            onClick={onClick}
        >
            <img src={imgUrl} alt={categoryName} className="category-image" />
            <span className="category-title">{categoryName}</span>
        </div>
    );
}
