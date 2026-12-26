
import { useEffect, useState } from "react";
import { Link, useParams } from "react-router-dom";

import {
    getMatchById,
    getMatchScore,
    getMatchBalls,
} from "../services/matchService";

import Scoreboard from "../components/Scoreboard";
import BallCommentary from "../components/BallCommentary";
import Chat from "../components/Chat";

function MatchDetails() {
    const { id } = useParams();

    const [match, setMatch] = useState(null);
    const [score, setScore] = useState(null);
    const [balls, setBalls] = useState([]);
    const [innings, setInnings] = useState(1);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        let active = true;

        const loadMatchData = async () => {
            try {
                const [matchData, scoreData, ballsData] = await Promise.all([
                    getMatchById(id),
                    getMatchScore(id, innings),
                    getMatchBalls(id),
                ]);

                if (active) {
                    setMatch(matchData);
                    setScore(scoreData);
                    setBalls(
                        ballsData.filter(ball => ball.innings === innings)
                    );
                    setError("");
                }
            } catch (err) {
                console.error(err);

                if (active) {
                    setError("Unable to load match details.");
                }
            } finally {
                if (active) {
                    setLoading(false);
                }
            }
        };

        loadMatchData();

        const intervalId = setInterval(loadMatchData, 5000);

        return () => {
            active = false;
            clearInterval(intervalId);
        };

    }, [id, innings]);

    if (loading) {
        return (
            <div className="container text-center mt-5">
                <div className="spinner-border text-primary"></div>
                <p>Loading match...</p>
            </div>
        );
    }

    if (error && !match) {
        return (
            <div className="container mt-5">
                <div className="alert alert-danger">{error}</div>

                <Link to="/" className="btn btn-primary">
                    Go Home
                </Link>
            </div>
        );
    }

    if (!match) {
        return (
            <div className="container mt-5">
                Match not found.
            </div>
        );
    }

    return (
        <div className="container-fluid container-lg py-4">

            <Link to="/" className="btn btn-outline-secondary mb-4">
                ← Back to Matches
            </Link>

            {/* Match Information */}
            <div className="card shadow-sm mb-4">
                <div className="card-body text-center p-3 p-md-4">

                    <span
                        className={`badge ${
                            match.status === "LIVE"
                                ? "bg-danger"
                                : "bg-primary"
                        }`}
                    >
                        {match.status}
                    </span>

                    <h2 className="fw-bold mt-3">
                        {match.teamA} VS {match.teamB}
                    </h2>

                    <p className="text-muted mb-0">
                        Venue: {match.venue || "Not available"}
                    </p>

                </div>
            </div>

            {/* Prediction Button */}
            <div className="mb-4">
                <Link
                    to={`/matches/${id}/predictions`}
                    className="btn btn-success w-100"
                >
                    Make a Prediction
                </Link>
            </div>

            {error && (
                <div className="alert alert-warning">{error}</div>
            )}

            {/* Scoreboard Heading */}
            <div className="d-flex flex-column flex-sm-row justify-content-between align-items-sm-center gap-3 mb-3">

                <h3 className="fw-bold mb-0">
                    Live Scoreboard
                </h3>

                <select
                    className="form-select w-100 w-sm-auto"
                    value={innings}
                    onChange={e => setInnings(Number(e.target.value))}
                    style={{ maxWidth: "180px" }}
                >
                    <option value={1}>1st Innings</option>
                    <option value={2}>2nd Innings</option>
                </select>

            </div>

            <div className="mb-4">
                <Scoreboard score={score} />
            </div>

            {/* Commentary */}
            <section className="mb-4">
                <h3 className="fw-bold mb-3">
                    Match Commentary
                </h3>

                <BallCommentary balls={balls} />
            </section>

            {/* Chat */}
            <section className="mb-4">
                <Chat matchId={id} />
            </section>

        </div>
    );
}

export default MatchDetails;
