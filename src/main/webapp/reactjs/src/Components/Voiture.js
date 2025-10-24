import React, { Component } from 'react';
import { Card, Form, Button, Col, Row } from 'react-bootstrap';
import '../App.css';

import axios from 'axios';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';
import { faPlusSquare, faSave, faUndo } from '@fortawesome/free-solid-svg-icons';

import MyToast from './myToast';


class Voiture extends Component {
  constructor(props) {
    super(props);
    this.state = this.initialState;
    this.voitureChange = this.voitureChange.bind(this);
    this.submitVoiture = this.submitVoiture.bind(this);
    this.resetVoiture = this.resetVoiture.bind(this);
  }

  initialState = {
    marque: '',
    modele: '',
    couleur: '',
    immatricule: '',
    prix: '',
    annee: '',
    show: false
  };

  resetVoiture() {
    this.setState(this.initialState);
  }

  submitVoiture(event) {
    event.preventDefault();
    const voiture = {
      marque: this.state.marque,
      modele: this.state.modele,
      couleur: this.state.couleur,
      immatricule: this.state.immatricule,
      prix: this.state.prix,
      annee: this.state.annee
    };
    
    axios.post("http://localhost:8080/voitures", voiture)
    .then(response => {
        if (response.data != null) {
  this.setState({ show: true });
  setTimeout(() => this.setState({ show: false }), 3000);
  this.setState(this.initialState);
} else {
  this.setState({ show: false });
}

    })
  }

  voitureChange(event) {
    this.setState({
      [event.target.name]: event.target.value
    });
  }

  render() {
    return (
        <div>
      <div style={{ display: this.state.show ? "block" : "none" }}>
        <MyToast
          children={{
            show: this.state.show,
            message: "Voiture enregistrée avec succès.",
            type: "success"
          }}
        />
      </div>
    
        

      <Card className="border border-dark bg-dark text-white mt-5">
        <Card.Header>
          <FontAwesomeIcon icon={faPlusSquare} /> Ajouter une Voiture
        </Card.Header>

        <Form onReset={this.resetVoiture} onSubmit={this.submitVoiture} id="VoitureFormId">
          <Card.Body>
            <Row className="align-items-end">
              <Form.Group as={Col} controlId="formGridMarque">
                <Form.Label>Marque</Form.Label>
                <Form.Control
                  required
                  type="text"
                  name="marque"
                  value={this.state.marque}
                  autoComplete="off"
                  onChange={this.voitureChange}
                  className="bg-dark text-white light-placeholder"
                  placeholder="Entrez Marque Voiture"
                />
              </Form.Group>

              <Form.Group as={Col} controlId="formGridModele">
                <Form.Label>Modèle</Form.Label>
                <Form.Control
                  required
                  type="text"
                  name="modele"
                  value={this.state.modele}
                  autoComplete="off"
                  onChange={this.voitureChange}
                  className="bg-dark text-white light-placeholder"
                  placeholder="Entrez Modèle Voiture"
                />
              </Form.Group>

              <Form.Group as={Col} controlId="formGridCouleur">
                <Form.Label>Couleur</Form.Label>
                <Form.Control
                  type="text"
                  name="couleur"
                  value={this.state.couleur}
                  autoComplete="off"
                  onChange={this.voitureChange}
                  className="bg-dark text-white light-placeholder"
                  placeholder="Entrez Couleur Voiture"
                />
              </Form.Group>

              <Form.Group as={Col} controlId="formGridImmatricule">
                <Form.Label>Immatricule</Form.Label>
                <Form.Control
                  type="text"
                  name="immatricule"
                  value={this.state.immatricule}
                  autoComplete="off"
                  onChange={this.voitureChange}
                  className="bg-dark text-white light-placeholder"
                  placeholder="Entrez Immatricule Voiture"
                />
              </Form.Group>

              <Form.Group as={Col} controlId="formGridPrix">
                <Form.Label>Prix</Form.Label>
                <Form.Control
                  type="number"
                  name="prix"
                  value={this.state.prix}
                  autoComplete="off"
                  onChange={this.voitureChange}
                  className="bg-dark text-white light-placeholder"
                  placeholder="Entrez Prix Voiture"
                />
              </Form.Group>

              <Form.Group as={Col} controlId="formGridAnnee">
                <Form.Label>Année</Form.Label>
                <Form.Control
                  type="number"
                  name="annee"
                  value={this.state.annee}
                  autoComplete="off"
                  onChange={this.voitureChange}
                  className="bg-dark text-white light-placeholder"
                  placeholder="Entrez Année Voiture"
                />
              </Form.Group>
            </Row>
          </Card.Body>

          <Card.Footer style={{ textAlign: 'right' }}>
            <Button size="sm" variant="success" type="submit">
              <FontAwesomeIcon icon={faSave} /> Submit
            </Button>{' '}
            <Button size="sm" variant="info" type="reset">
              <FontAwesomeIcon icon={faUndo} /> Reset
            </Button>
          </Card.Footer>
        </Form>
      </Card>
      </div>
    );
  }
}

export default Voiture;
