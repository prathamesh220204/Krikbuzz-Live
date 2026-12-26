
import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { getMyPredictions } from "../services/predictionService";

function MyPredictions() {
    const [predictions, setPredictions] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        loadPredictions();
    }, []);

    const loadPredictions = async () => {
        try {
            const data = await getMyPredictions();
            setPredictions(Array.isArray(data) ? data : []);
        } catch (err) {
            console.error(err);
            setError("Unable to load your predictions. Please login again.");
        } finally {
            setLoading(false);
        }
    };

    if (loading) {
        return (
            <div className="container text-center mt-5">
                <div className="spinner-border text-primary"></div>
                <p>Loading predictions...</p>
            </div>
        );
    }

    return (
        <div className="container-fluid container-lg py-4">

            <h2 className="fw-bold mb-4">
                My Predictions
            </h2>

            {error && (
                <div className="alert alert-danger">{error}</div>
            )}

            {!error && predictions.length === 0 && (
                <div className="alert alert-info">
                    You haven't made any predictions yet.
                </div>
            )}

            <div className="row g-3 g-md-4">

                {predictions.map(prediction => (
                    <div
                        className="col-12 col-sm-6 col-lg-4"
                        key={prediction.predictionId}
                    >

                        <div className="card shadow-sm h-100">

                            <div className="card-body">

                                <div className="d-flex justify-content-between align-items-center flex-wrap gap-2">

                                    <h5 className="fw-bold mb-0">
                                        Match #{prediction.matchId}
                                    </h5>

                                    <span
                                        className={`badge ${
                                            prediction.settled
                                                ? "bg-success"
                                                : "bg-warning text-dark"
                                        }`}
                                    >
                                        {prediction.settled
                                            ? "Settled"
                                            : "Pending"}
                                    </span>

                                </div>

                                <hr />

                                <p>
                                    <strong>Innings:</strong> {prediction.innings}
                                </p>

                                <p>
                                    <strong>Over:</strong> {prediction.overNumber}
                                </p>

                                <p>
                                    <strong>Predicted Runs:</strong> {prediction.predictedRuns}
                                </p>

                                <p>
                                    <strong>Actual Runs:</strong>{" "}
                                    {prediction.actualRuns ?? "Pending"}
                                </p>

                                <p>
                                    <strong>Points Earned:</strong>{" "}
                                    {prediction.points ?? 0}
                                </p>

                                <Link
                                    to={`/matches/${prediction.matchId}`}
                                    className="btn btn-outline-primary w-100 mt-2"
                                >
                                    View Match
                                </Link>

                            </div>

                        </div>

                    </div>
                ))}

            </div>

        </div>
    );
}

export default MyPredictions;
