import React from 'react';
import HOME from './components/home';
import LOGIN from './components/login';
import SIGNUP from './components/signup';
import { BrowserRouter, Routes ,Route } from "react-router-dom";
import 'bootstrap/dist/css/bootstrap.min.css';

function App() {
  return (
      <BrowserRouter>
        <Routes>
          <Route path="/" element={<LOGIN/>}></Route>
          <Route path="/signup" element={<SIGNUP/>}></Route>
          <Route path="/home" element={<HOME/>}></Route>
        </Routes>
      </BrowserRouter>      
  );
}

export default App;
