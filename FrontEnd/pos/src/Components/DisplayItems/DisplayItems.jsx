import { useContext, useState } from "react";
import "./DisplayItems.css";
import { AppContext } from './../../Context/AppContext';
import ExploreItem from "../ExploreItem/ExploreItem";
import SearchBox from "../SearchBox/SearchBox";

export default function DisplayItems({ selectedCategory }) {

  const { itemsData } = useContext(AppContext);
  const [searchText, setSearchText] = useState("");

  const filteredItems = itemsData
    .filter(item =>
      !selectedCategory || item.categoryId === selectedCategory
    )
    .filter(item =>
      item.name.toLowerCase().includes(searchText.toLowerCase())
    );

  return (
    <div className="p-2">
      <div className="d-flex justify-content-between align-items-center">
        <div></div>
        <div>
          <SearchBox onSearch={setSearchText} />
        </div>
      </div>

      <div className="row g-3">
        {filteredItems.map((item, idx) => (
          <div key={idx} className="col-md-4 col-sm-6">
            <ExploreItem
              itemName={item.name}
              itemPrice={item.price}
              itemImage={item.imgUrl}
              itemId={item.itemId}
            />
          </div>
        ))}
      </div>
    </div>
  );
}
