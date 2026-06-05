from flask import Flask
import os
import random
import socket

app = Flask(__name__)
port = int(os.environ.get("PORT", 7070))

def get_random_color():
    letters = '0123456789ABCDEF'
    return '#' + ''.join(random.choice(letters) for _ in range(6))

color = get_random_color()
servername = socket.gethostname()

@app.route('/')
def home():
    msg = f'<h1 style="color:{color};">Responding Server: {servername} </h1>'
    return msg

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=port)
