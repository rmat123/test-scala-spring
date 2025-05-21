import logo from './logo.svg';
import './App.css';
import {useEffect, useState} from "react";
import axios from 'axios';

function App() {

    const [message, setMessage] = useState("");

    useEffect(() => {

        let su = ". Spring user: "

        fetch("/api/users/me",
            {method: "GET"})
            .then(res => res.json())
            .then(data => {
                su += data.username
                setMessage("Rest not authorized" + su)
            })

        fetch("/api/users",
            {method: "GET"})
            .then(res => res.json())
            .then(
                data => setMessage("Rest authorized (got data: " + data.map(d => d.username).join(", ") + ")" + su)
            )
        

    }, []);

    const handleLogout = async () => {
        try {
            await axios.post('/logout');
            window.location.reload(); // Force full page reload
        } catch (error) {
            console.error(error);
        }
    };

    return (
        <div className="App">
            <header className="App-header">
                <img src={logo} className="App-logo" alt="logo"/>
                <p>
                    Edit <code>src/App.js</code> and save to reload.
                </p>
                <p>
                    {message || "Loading..."}
                </p>
                <p>
                    <a
                        className="App-link"
                        target="_blank"
                        rel="noopener noreferrer"
                        href="/swagger-ui.html"
                    >
                        Swagger
                    </a>
                </p>
                <button onClick={handleLogout}>Logout</button>
                <p>
                    <a
                        className="App-link"
                        href="https://reactjs.org"
                        target="_blank"
                        rel="noopener noreferrer"
                    >
                        Learn React
                    </a>
                </p>
            </header>
        </div>
    );
}

export default App;
