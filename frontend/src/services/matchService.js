import api from './api';

export const getAllMatches = async () => {
    const response = await api.get('/matches');
    return response.data;
};

export const getLiveMatches = async () => {
    const response = await api.get('/matches/live');
    return response.data;
};