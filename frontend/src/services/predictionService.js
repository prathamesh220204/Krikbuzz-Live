import api from './api';

export const createPrediction = async (matchId, predictionData) => {
    const response = await api.post(
        `/matches/${matchId}/predictions`,
        predictionData
    );

    return response.data;
};

export const getMyPredictions = async () => {
    const response = await api.get('/predictions/my');
    return response.data;
};