import React, {useEffect, useState} from 'react';
import axios from 'axios';

function App(){
  const [products, setProducts] = useState([]);
  useEffect(()=>{
    axios.get('/api/products').then(r=>setProducts(r.data)).catch(e=>console.error(e));
  },[]);
  return (
    <div style={{fontFamily:'Arial',padding:20}}>
      <h1>E-Shop — Products</h1>
      <ul>
        {products.map(p=> <li key={p.id}>{p.name} — ₹{p.price}</li>)}
      </ul>
    </div>
  );
}

export default App;
