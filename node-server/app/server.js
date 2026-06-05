const express = require("express");
const app = express();
const port = process.env.PORT || 7070;

function getRandomColor() {
  const letters = '0123456789ABCDEF';
  let color = '#';
  for (let i = 0; i < 6; i++) {
    color += letters[Math.floor(Math.random() * 16)];
  }
  return color;
}

const color = getRandomColor();
const servername = require('os').hostname();

app.get('/', function(req, res) {
    const msg = `<h1 style="color:${color};">Responding Server: ${servername} </h1>`;
    res.send(msg);
});

app.listen(port, function() {
    console.log("Server running at http://localhost:" + port);
});
