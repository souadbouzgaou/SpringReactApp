import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';


import { Container, Row, Col } from 'react-bootstrap';
import './App.css';


import NavigationBar from './Components/NavigationBar';
import Bienvenue from './Components/Bienvenue';
import Footer from './Components/Footer';
import Voiture from './Components/Voiture';
import VoitureList from './Components/VoitureList';


function App() {
  

  return (
    <Router>

    
      <NavigationBar />

      <Container>
        <Row>
          <Col lg={12}>
            
            <Routes>
                <Route path="/" element={<Bienvenue />} />
                <Route path="/add" element={<Voiture />} />
                <Route path="/list" element={<VoitureList />} />
            </Routes>

          </Col>
        </Row>
      </Container>

      <Footer />
    
    </Router>
  );
}

export default App;
