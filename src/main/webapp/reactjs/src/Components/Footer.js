import React from 'react';
import { Navbar} from 'react-bootstrap';

class Footer extends React.Component {
  render() {
    const year = new Date().getFullYear();

    return (
      <Navbar fixed="bottom" 
            className="justify-content-center py-2"
      >

        <div style={{ color: '#CCCCCC' }}>
          {year}-{year + 1}, All Rights Reserved by Master MIOLA
        </div>
      </Navbar>

    
    );
  }
}

export default Footer;
