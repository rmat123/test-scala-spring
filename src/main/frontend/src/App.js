import logo from './logo.svg';
import './App.css';
import {useEffect, useState} from "react";
import bcrypt from "bcryptjs";
import { Buffer } from "buffer";

const salt = bcrypt.genSaltSync(10)
const userAndPass = 'root'
const hashedPassword = bcrypt.hashSync(userAndPass, salt) // hash created previously created upon sign up

function App() {
  
  const [message, setMessage] = useState("");

  useEffect(() => {
    const authString = 'root:' + hashedPassword
    let headers = new Headers();
    headers.set('Authorization', 'Basic ' + Buffer.from(authString).toString('base64'))
    
    fetch("/api/users/2", 
        {method: "GET", 
          headers: headers,})
        .then(res => res.json())
        .then(data => setMessage("Rest was authorized, got user: " + data.username))
    
  }, []);
  
  return (
    <div className="App">
      <header className="App-header">
        <img src={logo} className="App-logo" alt="logo" />
        <p>
          Edit <code>src/App.js</code> and save to reload.
        </p>
        <p>
          {message || "Loading..."}
        </p>
        <a
          className="App-link"
          href="https://reactjs.org"
          target="_blank"
          rel="noopener noreferrer"
        >
          Learn React
        </a>
      </header>
    </div>
  );
}

export default App;
