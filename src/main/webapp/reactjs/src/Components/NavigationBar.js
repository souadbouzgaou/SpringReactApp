import React from 'react';
import { Link } from 'react-router-dom';


import { Navbar, Nav, Container } from 'react-bootstrap';

class NavigationBar extends React.Component {
  render() {
    return (
      <Navbar bg="dark" variant="dark" expand="lg">
        <Container>
          <Link  to="/" className="navbar-brand d-flex align-items-center">
             <img
                 src="https://cdn-icons-png.flaticon.com/512/744/744465.png"
                 width="25"
                 height="25"
                 alt="Logo"
                 className="d-inline-block align-top me-2"
            />
            
          </Link>
  

         <Nav className="me-auto">
            <Link to="/add" className="nav-link">
              Ajouter Voiture
            </Link>
            <Link to="/list" className="nav-link">
              Liste Voitures
            </Link>
          </Nav>
        </Container>
      </Navbar>
    );
  }
}

export default NavigationBar;
