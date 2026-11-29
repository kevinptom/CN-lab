# Algorithm: Concurrent Time Server Using UDP
### A. Server Algorithm
##### 1. Start the program.
##### 2. Create a DatagramSocket using port number 5000.
##### 3. Create a DatagramPacket to receive client requests.
##### 4. Receive the client request using receive().
##### 5. Create a separate thread using Thread() to handle the request.
##### 6. Get the current system time using Date().
##### 7. Convert the time into bytes using getBytes().
##### 8. Create a response packet using DatagramPacket() with the client's IP address and port number.
##### 9. Send the time to the client using send().
##### 10. Repeat the process to handle new client requests.
### B. Client Algorithm
##### 1. Start the program.
##### 2. Create a DatagramSocket.
##### 3. Get the server IP address using getByName().
##### 4. Create a time request packet using DatagramPacket().
##### 5. Send the request to the server using send().
##### 6. Create a packet to receive the server response.
##### 7. Receive the server time using receive().
##### 8. Convert the received bytes into a string using new String().
##### 9. Display the received time.
##### 10. Close the socket using close().
