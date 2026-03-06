import ItemForm from "../../Components/ItemForm/ItemForm";
import ItemList from "../../Components/ItemList/ItemList";
import "./Items.css";
export default function Items(){
    return (
        <div className="item-container text-light">
      <div className="left-column">
    <ItemForm/>
      </div>

      <div className="right-column">
      <ItemList/>
      </div>
      </div>
    );
}