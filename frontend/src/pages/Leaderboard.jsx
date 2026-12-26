import { useEffect, useState } from 'react';
import { getTop10Leaderboard } from '../services/leaderboardService';

function Leaderboard() {

    const [players, setPlayers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState('');

    useEffect(() => {
        loadLeaderboard();
    }, []);

    const loadLeaderboard = async () => {
        try {
            const data = await getTop10Leaderboard();
            setPlayers(data);
        } catch (error) {
            setError('Unable to load leaderboard.');
        } finally {
            setLoading(false);
        }
    };

    if (loading) {
        return <div className="container mt-4">Loading leaderboard...</div>;
    }

    if (error) {
        return <div className="container mt-4 alert alert-danger">{error}</div>;
    }

    return (
        <div className="container mt-4">

            <h2 className="text-center mb-4">Leaderboard</h2>

            {players.length === 0 ? (
                <p className="text-center">No players on the leaderboard yet.</p>
            ) : (
                <div className="table-responsive">

                    <table className="table table-striped table-bordered text-center">

                        <thead className="table-dark">
                            <tr>
                                <th>Rank</th>
                                <th>Username</th>
                                <th>Total Predictions</th>
                                <th>Total Points</th>
                            </tr>
                        </thead>

                        <tbody>
                            {players.map((player, index) => (
                                <tr key={player.userId}>
                                    <td>{index + 1}</td>
                                    <td>{player.username}</td>
                                    <td>{player.totalPredictions}</td>
                                    <td><strong>{player.totalPoints}</strong></td>
                                </tr>
                            ))}
                        </tbody>

                    </table>

                </div>
            )}

        </div>
    );
}

export default Leaderboard;