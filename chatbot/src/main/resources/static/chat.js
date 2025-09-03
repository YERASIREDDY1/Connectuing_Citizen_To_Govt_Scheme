const API_URL = "http://localhost:8080/chat"; 
const TOKEN = localStorage.getItem("jwt"); // retrieved after login

function addMessage(text, sender) {
  const chatBox = document.getElementById("chat-box");
  const div = document.createElement("div");
  div.classList.add("message", sender);
  div.innerText = text;
  chatBox.appendChild(div);
  chatBox.scrollTop = chatBox.scrollHeight;
}

async function sendMessage() {
  const input = document.getElementById("message");
  const message = input.value.trim();
  if (!message) return;

  addMessage(message, "user");
  input.value = "";

  try {
    const response = await fetch(API_URL, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        "Authorization": "Bearer " + TOKEN
      },
      body: JSON.stringify({ message: message, language: "EN" })
    });

    const data = await response.json();
    addMessage(data.reply, "bot");
  } catch (err) {
    addMessage("⚠️ Error connecting to chatbot.", "bot");
  }
}
function startVoice() {
  const recognition = new (window.SpeechRecognition || window.webkitSpeechRecognition)();
  recognition.lang = "en-IN"; // change to "ta-IN" for Tamil
  recognition.start();

  recognition.onresult = function(event) {
    const transcript = event.results[0][0].transcript;
    document.getElementById("message").value = transcript;
    sendMessage();
  };
}
