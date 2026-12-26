import { useEffect, useState } from 'react';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';
import {
    getChatMessages,
    sendChatMessage
} from '../services/chatService';

function Chat({ matchId }) {

    const [messages, setMessages] = useState([]);
    const [message, setMessage] = useState('');
    const [error, setError] = useState('');
    const [connected, setConnected] = useState(false);

    useEffect(() => {

        let stompClient;

        const loadChat = async () => {
            try {
                const data = await getChatMessages(matchId);
                setMessages(data);
            } catch (err) {
                setError('Unable to load chat messages.');
            }
        };

        loadChat();

        stompClient = new Client({
            webSocketFactory: () =>
                new SockJS('http://localhost:8080/ws'),

            reconnectDelay: 5000,

            onConnect: () => {
                setConnected(true);

                stompClient.subscribe(
                    `/topic/matches/${matchId}/chat`,
                    (response) => {
                        const newMessage = JSON.parse(response.body);

                        setMessages((previousMessages) => {
                            const exists = previousMessages.some(
                                (item) => item.id === newMessage.id
                            );

                            if (exists) {
                                return previousMessages;
                            }

                            return [...previousMessages, newMessage];
                        });
                    }
                );
            },

            onDisconnect: () => {
                setConnected(false);
            },

            onWebSocketClose: () => {
                setConnected(false);
            }
        });

        stompClient.activate();

        return () => {
            stompClient.deactivate();
        };

    }, [matchId]);

    const handleSendMessage = async (e) => {
        e.preventDefault();

        if (!message.trim()) {
            return;
        }

        try {
            await sendChatMessage(matchId, message.trim());
            setMessage('');
            setError('');
        } catch (err) {
            setError(
                err.response?.data?.message || 'Unable to send message.'
            );
        }
    };

    return (
        <div className="card mt-4">

            <div className="card-header d-flex justify-content-between">
                <h5 className="mb-0">Live Match Chat</h5>

                <span className={connected ? 'text-success' : 'text-danger'}>
                    {connected ? 'Connected' : 'Disconnected'}
                </span>
            </div>

            <div
                className="card-body"
                style={{
                    height: '350px',
                    overflowY: 'auto'
                }}
            >

                {messages.length === 0 ? (
                    <p className="text-center text-muted">
                        No messages yet. Start the conversation!
                    </p>
                ) : (

                    messages.map((item) => (
                        <div key={item.id} className="mb-3">

                            <strong>{item.username}</strong>

                            <div className="bg-light p-2 rounded">
                                {item.message}
                            </div>

                            <small className="text-muted">
                                {new Date(item.createdAt).toLocaleString()}
                            </small>

                        </div>
                    ))

                )}

            </div>

            {error && (
                <div className="alert alert-danger mx-3">
                    {error}
                </div>
            )}

            <div className="card-footer">

                <form onSubmit={handleSendMessage} className="d-flex gap-2">

                    <input
                        type="text"
                        className="form-control"
                        placeholder="Write a message..."
                        value={message}
                        onChange={(e) => setMessage(e.target.value)}
                        maxLength={1000}
                    />

                    <button
                        type="submit"
                        className="btn btn-primary"
                        disabled={!message.trim()}
                    >
                        Send
                    </button>

                </form>

            </div>

        </div>
    );
}

export default Chat;