import React from 'react';
import { Card, Table, Button } from 'react-bootstrap';

import axios from 'axios';

import {FontAwesomeIcon} from '@fortawesome/react-fontawesome'
import {faList, faTrash, faEdit} from '@fortawesome/free-solid-svg-icons';

import MyToast from './myToast';



class VoitureListe extends React.Component {

    constructor(props){
        super(props);
        this.state = { 
        voitures : [],
        show:false
    };
}
   
    componentDidMount() {
    axios.get("http://localhost:8080/voitures")
    .then(response => response.data)
    .then((data) => {
        this.setState ({voitures: data});
    });
}

deleteVoiture = (voitureId) => {
axios.delete("http://localhost:8080/voitures/"+voitureId)
.then(response => {
if (response.status === 200) {
  this.setState({
    voitures: this.state.voitures.filter(voiture => voiture.id !== voitureId),
    show: true
  });
  setTimeout(() => this.setState({ show: false }), 3000);
} else {
  this.setState({ show: false });
}

})
};




  render() {
    return (
        <div>
      <div style={{ display: this.state.show ? "block" : "none" }}>
        <MyToast
          children={{
            show: this.state.show,
            message: "Voiture supprimée avec succès.",
            type: "danger"
          }}
        />
      </div>
       
      <Card className="border border-dark bg-dark text-white mt-5">
        <Card.Header> <FontAwesomeIcon icon={faList}/> Liste des Voitures</Card.Header>
        <Card.Body>
          <Table bordered hover striped variant="dark">
            <thead>
              <tr>
                <th>Marque</th>
                <th>Modèle</th>
                <th>Couleur</th>
                <th>Immatricule</th>
                <th>Année</th>
                <th>Prix</th>
              </tr>
            </thead>
            <tbody>
                {
                    this.state.voitures.length ===0 ?
                    <tr align="center">
                        <td colSpan="6">
                            Voitures disponibles.
                        </td>
                    </tr> :
                    this.state.voitures.map((voiture) => (
                        <tr key={voiture.id}>
                            <td>{voiture.marque}</td>
                            <td>{voiture.modele}</td>
                            <td>{voiture.couleur}</td>
                            <td>{voiture.immatricule}</td>
                            <td>{voiture.annee}</td>
                            <td>{voiture.prix}</td>

                            <td>
                                <buttonGroup>
                                    <Button size="sm" variant="outline-primary"><FontAwesomeIcon icon={faEdit} /> </Button>{' '}
                                    <Button size="sm" variant="outline-danger" onClick={this.deleteVoiture.bind(this,voiture.id)}><FontAwesomeIcon icon={faTrash} /> </Button>
                                </buttonGroup>
                            </td>
                        </tr>
                    ))

                }
             
            </tbody>
          </Table>
        </Card.Body>
      </Card>
      </div>
    );
  }
}

export default VoitureListe;
