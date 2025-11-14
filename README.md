📨 ThreadLink Messaging – Real-Time Multi-Threaded Chat Application
A multi-client chat system built using Java Sockets and Multithreading.
----------------------------------------------

📌 Overview
ThreadLink Messaging is a real-time client–server chat application developed using Java Sockets and Multithreading.
It supports:
-Multiple clients connected simultaneously
-Nickname support
-Broadcasting messages
-Private messaging
-User list
-Proper connect/disconnect handling
-Cross-device communication on the same Wi-Fi network

--->This project demonstrates core concepts important in backend development:
-Socket programming
-Multithreading
-Concurrent user handling
-Network I/O
-Client–server architecture

------------------------------------------------

🚀 Features
✔ Multi-Threaded Server
-Each connected client gets its own handler thread.
✔ Real-Time Messaging
-Messages are delivered instantly to all connected users.
✔ Broadcast Chat
-Every user sees public messages sent by others.
✔ Private Messaging
- /pm <user> <message>
✔ Set Nickname
- /nick <username>
✔ List Active Users
- /list
✔ Graceful Disconnect
- /quit
✔ Multi-Device Support
-Can run across laptops, PCs, and mobile phones connected to the same network.

----------------------------------------------
🏗 Project Structure
ThreadLink-Messaging/
│
├── server/
│   └── src/main/java/Server.java
│
└── client/
└── src/main/java/Client.java

🧩 How It Works (Architecture)

Server (Java)
-Listens on TCP port 12345
-Accepts incoming client connections
-Creates a new thread per client (ClientHandler)
-Maintains a list of online users

Routes:
-Public messages → broadcast to all
-Private messages → one-to-one
-Client (Java)
-Connects to server using TCP
-Sends commands or messages
-Receives messages in a separate thread
-Presents chat logs in terminal
----------------------------------------------

📦 Installation & Setup
1. Clone the Repository
   git clone https://github.com/yourusername/ThreadLink-Messaging.git

🖥 Running the Server
-Open the server module in IntelliJ
-Run Server.java
Or from terminal:
- cd ThreadLink-Messaging/server/src/main/java
  javac Server.java
  java Server

Server starts on:
- Port: 12345
- 
💬 Running Multiple Clients
From IntelliJ:
Enable:
Run → Edit Configurations → Allow multiple instances
Then run Client.java as many times as you want.
From terminal:
- java Client
- java Client
- java Client
Each instance represents a new user.

-------------------------------------------------

🌐 Connecting Multiple Devices (Laptop + Phone)
-ThreadLink Messaging supports cross-device chat as long as all devices are on the same Wi-Fi network.

---> Step 1 — Get Server IP
On server laptop:
- ipconfig //in cmd
Look for:
- IPv4 Address: 192.168.x.x

---> Step 2 — Update Client to connect to this IP
In Client.java:
- String host = "192.168.x.x";  // Replace with laptop's IP

---> Step 3 — Allow Java through Firewall
On Windows:
-Open Firewall settings
-Allow Java(TM) Platform SE binary
-Enable both Private and Public

--->Step 4 — Use a Telnet App on Mobile
Android:
Install:
- terminus
iPhone:
Install:
- Mocha Telnet
Blink Shell (raw TCP)

--->Step 5 — Connect using your mobile
Enter:
- Host: your laptop’s IP
- Port: 12345
- Connection type: Raw TCP or Telnet
-You will immediately see:
Welcome to ThreadLink Messaging!
Please set your nickname using: /nick YourName

-And now your phone + laptop clients can talk to each other.

----------------------------------------------

🧪 Client Commands
-->Command	Description
- /nick <name>	Set username
- /pm <user> <msg>	Private message
- /list	List active users
- /quit	Exit client

----------------------------------------------

📸 Example Output
[SERVER] Alice joined the chat!
[Alice]: Hello everyone
[Bob]: Hi Alice!
[PM from Bob]: Are you free?

----------------------------------------------

🔐 Security Notes
-For simplicity this project uses:
-No encryption (plain TCP)
-No authentication

----------------------------------------------
👨‍💻 About Me
-- Hi! I'm Nishant Tiwari, a passionate and dedicated software developer currently exploring the world of backend development, networking, and full-stack technologies.
   I enjoy building real-time systems, scalable applications, and solving practical engineering problems using clean, structured code.

-- What I Do
💻 Java Development
⚛️ Frontend (React)
🌐 Networking & Socket Programming
🛠 Full-stack Projects
📚 Continuous learning through real-world projects