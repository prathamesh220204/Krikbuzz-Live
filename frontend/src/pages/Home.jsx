import { useEffect, useState } from 'react';
import MatchCard from '../components/MatchCard';
import { getAllMatches, getLiveMatches } from '../services/matchService';

function Home() {
    const [matches, setMatches] = useState([]);
    const [liveMatches, setLiveMatches] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState('');

    useEffect(() => {
        loadMatches();
    }, []);

    const loadMatches = async () => {
        try {
            const [allData, liveData] = await Promise.all([
                getAllMatches(),
                getLiveMatches()
            ]);

            setMatches(allData);
            setLiveMatches(liveData);
        } catch (err) {
            setError('Unable to load matches. Please try again.');
            console.error(err);
        } finally {
            setLoading(false);
        }
    };

    if (loading) {
        return (
            <div className="container text-center mt-5">
                <div className="spinner-border text-primary"></div>
                <p>Loading matches...</p>
            </div>
        );
    }

    return (
        <div className="container mt-4">

            <div className="text-center mb-5">
                <h1 className="fw-bold">🏏 Krikbuzz Live</h1>
                <p className="text-muted">
                    Live Cricket Scores, Predictions and Leaderboard
                </p>
            </div>

            {error && (
                <div className="alert alert-danger">{error}</div>
            )}

            <h3 className="mb-3">
                <span className="text-danger">●</span> Live Matches
            </h3>

            <div className="row g-4 mb-5">
                {liveMatches.length > 0 ? (
                    liveMatches.map(match => (
                        <div className="col-md-6 col-lg-4" key={match.id}>
                            <MatchCard match={match} />
                        </div>
                    ))
                ) : (
                    <p className="text-muted">No live matches currently.</p>
                )}
            </div>

            <h3 className="mb-3">All Matches</h3>

            <div className="row g-4">
                {matches.length > 0 ? (
                    matches.map(match => (
                        <div className="col-md-6 col-lg-4" key={match.id}>
                            <MatchCard match={match} />
                        </div>
                    ))
                ) : (
                    <p className="text-muted">No matches available.</p>
                )}
            </div>

        </div>
    );
}

export default Home;