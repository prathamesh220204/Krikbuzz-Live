import api from './api';

export const getChatMessages = async (matchId) => {
    const response = await api.get(`/matches/${matchId}/chat`);
    return response.data;
};

export const sendChatMessage = async (matchId, message) => {
    const response = await api.post(`/matches/${matchId}/chat`, {
        message
    });
    return response.data;
};