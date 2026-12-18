import { BrowserRouter, Routes ,Route } from "react-router-dom";
import React from "react";
import HOME from "./components/home";
import 'bootstrap/dist/css/bootstrap.min.css';
import Create from "./components/Create";
import Read from "./components/Read";
import Update from "./components/Update";
function App() {
  return (
   <BrowserRouter>
      <Routes>
          <Route path="/" element={<HOME/>}></Route>
          <Route path="/create" element={<Create/>}></Route>
          <Route path="/read/:id" element={<Read/>}></Route>
          <Route path="/edit/:id" element={<Update/>}></Route>
      </Routes>
   </BrowserRouter>       
  );
}

export default App;
