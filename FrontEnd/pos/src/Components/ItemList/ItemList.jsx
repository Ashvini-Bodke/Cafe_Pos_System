import { useContext, useState } from "react";
import { AppContext } from './../../Context/AppContext';
import { deleteItem } from "../../Service/ItemService";
import { toast } from 'react-hot-toast';
import "./ItemList.css";

export default function ItemList() {
  const { itemsData, setItemsData, categories } = useContext(AppContext);
  const [searchTerm, setSearchTerm] = useState("");

  const filteredItems = itemsData.filter(item =>
    item.name.toLowerCase().includes(searchTerm.toLowerCase())
  );

  const removeItem = async (itemId) => {
    try {
      const response = await deleteItem(itemId);

      if (response.status === 204) {
        const updatedItems = itemsData.filter(item => item.itemId !== itemId);
        setItemsData(updatedItems);
        toast.success("Item deleted...");
      } else {
        toast.error("Unable to delete item");
      }
    } catch (error) {
      console.error(error);
      toast.error("Unable to delete the item");
    }
  };

  return (
    <div className="item-list-container" style={{ height: '100vh', overflowY: 'auto', overflowX: "hidden" }}>
      <div className="row pe-2">
        <div className="input-group mb-3">
          <input
            type="text"
            name="keyword"
            id="keyword"
            placeholder="Search by keyword"
            className="form-control"
            onChange={(e) => setSearchTerm(e.target.value)}
            value={searchTerm}
          />
          <span className="input-group-text bg-warning">
            <i className="bi bi-search"></i>
          </span>
        </div>
      </div>

      <div className="row g-3 pe-2">
        {filteredItems.length === 0 && (
          <p className="text-center text-muted">No items found</p>
        )}

        {filteredItems.map((item, idx) => {
          // categoryId match karun name ghyaycha
          const categoryName = categories.find(c => c.categoryId === item.categoryId)?.name || "Unknown";

          return (
            <div key={idx} className="col-12">
              <div className="card p-3" style={{ backgroundColor: 'white' }}>
                <div className="d-flex align-items-center">
                  <div style={{ marginRight: '15px' }}>
                    <img src={item.imgUrl} alt={item.name} className="item-image" />
                  </div>
                  <div className="flex-grow-1">
                    <h6 className="mb-1 text-dark">{item.name}</h6>
                    <p className="mb-0 text-dark">Category: {categoryName}</p>
                    <span className="mb-0 text-block badge rounded-pill test-bg-warning">
                      &#8377;{item.price}
                    </span>
                  </div>
                </div>
                <button
                  className="btn btn-danger btn-sm mt-2"
                  onClick={() => removeItem(item.itemId)}
                >
                  <i className="bi bi-trash"></i>
                </button>
              </div>
            </div>
          )
        })}
      </div>
    </div>
  );
}
