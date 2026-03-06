import { assests } from "../../assets/assets";
import ExploreCategory from "../ExploreCategory/ExploreCategory";
import "./DisplayCategory.css";
export default function DisplayCategory({selectedCategory, setSelectedCategory,categories}){
    return (

      
        <div className="row g-3"style={{width:'100%',margin:0}}>
           <div key="all" className="col-md-3 col-sm-6" style={{padding:'0 10px'}}>
          <ExploreCategory 
                 categoryName = "All Items"
                 imgUrl = {assests.AllCategory}
                 numberOfItems = {categories.reduce((acc,cat)=>acc+cat.items,0)}
                 isSelected = {selectedCategory === ""}
                 onClick = {() => setSelectedCategory("")}

                />
                </div>
          {categories.map(category => (
            <div key={category.categoryId} className="col-md-3 col-sm-6" style={{padding:'0 10px'}}>
                <ExploreCategory 
                 categoryName = {category.name}
                 imgUrl = {category.imgUrl}
                 numberOfItems = {category.items}
                 isSelected = {selectedCategory === category.categoryId}
                 onClick = {() => setSelectedCategory(category.categoryId)}

                />

            </div>
          ))}
        </div>
    );
}