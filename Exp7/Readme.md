# Algorithm: Multi-User Chat Server Using TCP
### Server Algorithm
###### 1. Start the program.
###### 2. Create a ServerSocket with a port number.
###### 3. Wait for client connections.
###### 4. Accept the client connection.
###### 5. Create a separate thread for each client.
###### 6. Receive the client's name.
###### 7. Add the client to the client list.
###### 8. Receive messages from the client.
###### 9. Broadcast messages to all other connected clients with the sender's name.
###### 10. Remove the client when disconnected.
###### 11. Repeat the process for new clients.
### Client Algorithm
###### 1. Start the program.
###### 2. Create a Socket and connect to the server.
###### 3. Create input and output streams.
###### 4. Enter the client's name and send it to the server.
###### 5. Create a separate thread to receive messages.
###### 6. Enter messages using the keyboard.
###### 7. Send messages to the server.
###### 8. Receive and display messages from other clients.
###### 9. Close the connection when finished.
###### 10. Stop the program.
