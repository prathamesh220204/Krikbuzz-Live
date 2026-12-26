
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
            setPlayers(Array.isArray(data) ? data : []);
        } catch (err) {
            console.error(err);
            setError('Unable to load leaderboard.');
        } finally {
            setLoading(false);
        }
    };

    if (loading) {
        return (
            <div className="container text-center mt-5">
                <div className="spinner-border text-primary"></div>
                <p>Loading leaderboard...</p>
            </div>
        );
    }

    if (error) {
        return (
            <div className="container mt-4">
                <div className="alert alert-danger">{error}</div>
            </div>
        );
    }

    return (
        <div className="container-fluid container-lg py-4">

            <h2 className="text-center fw-bold mb-4">
                🏆 Leaderboard
            </h2>

            {players.length === 0 ? (
                <p className="text-center text-muted">
                    No players on the leaderboard yet.
                </p>
            ) : (
                <div className="card shadow-sm">
                    <div className="card-body p-2 p-md-4">

                        <div className="table-responsive">

                            <table className="table table-striped table-bordered text-center align-middle mb-0">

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
                                            <td className="fw-bold">
                                                {index + 1}
                                            </td>

                                            <td>
                                                {player.username}
                                            </td>

                                            <td>
                                                {player.totalPredictions}
                                            </td>

                                            <td className="fw-bold text-success">
                                                {player.totalPoints}
                                            </td>
                                        </tr>
                                    ))}
                                </tbody>

                            </table>

                        </div>

                    </div>
                </div>
            )}

        </div>
    );
}

export default Leaderboard;
