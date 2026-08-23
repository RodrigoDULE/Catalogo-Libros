import { BrowserRouter } from 'react-router-dom'
import './index.css'

import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import App from "./App.jsx";
import { Auth0Provider } from "@auth0/auth0-react";
/*
createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <Auth0Provider
      domain="dev-ct0rgcayrl1p3wx0.us.auth0.com"
      clientId="x9iJnogxv2YnNFiKzeu8G9ucwXC296wy"
      authorizationParams={{ redirect_uri: window.location.origin }}
    >
      <App />
    </Auth0Provider>
  </StrictMode>,
);*/

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    
    <Auth0Provider
      domain="dev-ct0rgcayrl1p3wx0.us.auth0.com"
      clientId="x9iJnogxv2YnNFiKzeu8G9ucwXC296wy"
      authorizationParams={{ redirect_uri: window.location.origin }}
    >
      <BrowserRouter>
        <App />
      </BrowserRouter>
    </Auth0Provider>
  </StrictMode>,
);