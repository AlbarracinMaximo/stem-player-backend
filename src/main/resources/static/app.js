const form = document.getElementById('stemForm');
const linkInput = document.getElementById('linkInput');
const statusMessage = document.getElementById('statusMessage');


form.addEventListener('submit', async(event) => {
     
event.preventDefault();
try{
     
     const response = await fetch('/api/stem/procesar', 
          {method: 'POST',
          headers: {'Content-Type': 'application/json'},
          body: JSON.stringify({url: linkInput.value})});

          if(!response.ok) throw new Error('Request failed: ' + response.status);
          
          const message = await response.text();
          
          statusMessage.textContent = message;
     }
catch(error)
{
     statusMessage.textContent = 'Error connecting to server';
     console.error(error);
}
});


     