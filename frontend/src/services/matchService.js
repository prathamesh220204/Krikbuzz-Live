import api from "./api";

export const getAllMatches = async () => {
  const response = await api.get("/matches");
  return response.data;
};

export const getLiveMatches = async () => {
  const response = await api.get("/matches/live");
  return response.data;
};

export const getMatchById = async (matchId) => {
  const response = await api.get(`/matches/${matchId}`);
  return response.data;
};

export const getMatchScore = async (matchId, innings) => {
  const response = await api.get(
    `/matches/${matchId}/score?innings=${innings}`,
  );
  return response.data;
};

export const getMatchBalls = async (matchId) => {
  const response = await api.get(`/matches/${matchId}/balls`);
  return response.data;
};
