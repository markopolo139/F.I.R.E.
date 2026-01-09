const { Client } = require('@stomp/stompjs');
const WebSocket = require('ws');

Object.assign(global, { WebSocket });

const client = new Client({
    brokerURL: 'ws://localhost:8080/websocket',
    connectHeaders: {},
    debug: function (str) {
        console.log(str);
    },
    reconnectDelay: 5000,
    heartbeatIncoming: 4000,
    heartbeatOutgoing: 4000,
});

client.onConnect = function (frame) {
    console.log('Connected: ' + frame);

    client.subscribe('/topic/recommendation', function (message) {
        console.log('Received intermediate recommendation: ' + message.body);
    });

    client.subscribe('/topic/recommendation/final', function (message) {
        console.log('Received final recommendation: ' + message.body);
        // client.deactivate(); // You might want to disconnect after receiving the final message
    });

    client.subscribe('/topic/recommender-logs', function (message) {
        console.log('Received recommendation log: ' + message.body);
        // client.deactivate(); // You might want to disconnect after receiving the final message
    });

    const payload = {
        reportTime: new Date().toISOString(),
        location: "ul. Kwiatowa 1, 00-001 Warszawa",
        description: "Pożar w budynku mieszkalnym, 3 piętro. Widoczne zadymienie z okien.",
    };

    client.publish({
        destination: '/app/recommend',
        body: JSON.stringify(payload),
    });

    console.log('Sent message:', JSON.stringify(payload, null, 2));
};

client.onStompError = function (frame) {
    console.log('Broker reported error: ' + frame.headers['message']);
    console.log('Additional details: ' + frame.body);
};

client.onWebSocketError = function (error) {
    console.error('WebSocket Error: ', error);
};

console.log('Activating STOMP client...');
client.activate();

// Keep the script running
process.stdin.resume();
