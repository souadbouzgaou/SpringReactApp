import React from 'react';
import { Container } from 'react-bootstrap';

class Bienvenue extends React.Component {
  render() {
    return (
      <div
        className="d-flex align-items-center "
        style={{ minHeight: '75vh' }}
      >
        <Container className= "bienvenue-block p-5  text-white  text-center ">
          <h1 className="display-5 fw-bold">
            Bienvenue dans votre magasin de voitures 
          </h1>
          <blockquote className="blockquote mb-0">
            <p>
              Le meilleur de nos voitures est exposé près de chez vous.
            </p>
            <footer className="blockquote-footer text-white-50">
              Master MIOLA
            </footer>
          </blockquote>
        </Container>
      </div>
    );
  }
}

export default Bienvenue;
