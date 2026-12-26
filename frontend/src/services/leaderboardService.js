import api from './api';

export const getTop10Leaderboard = async () => {
    const response = await api.get('/leaderboard/top10');
    return response.data;
};