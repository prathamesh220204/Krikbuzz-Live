
import { useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import { createPrediction } from '../services/predictionService';

function Prediction() {
    const { id } = useParams();

    const [formData, setFormData] = useState({
        innings: 1,
        overNumber: 0,
        predictedRuns: ''
    });

    const [message, setMessage] = useState('');
    const [error, setError] = useState('');
    const [loading, setLoading] = useState(false);

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        setMessage('');
        setError('');
        setLoading(true);

        try {
            const response = await createPrediction(id, {
                innings: Number(formData.innings),
                overNumber: Number(formData.overNumber),
                predictedRuns: Number(formData.predictedRuns)
            });

            setMessage(
                response.message || 'Prediction submitted successfully!'
            );

            setFormData({
                ...formData,
                predictedRuns: ''
            });

        } catch (err) {
            if (err.response?.status === 409) {
                setError('You have already predicted this over.');
            } else {
                setError(
                    err.response?.data?.message ||
                    'Unable to submit prediction.'
                );
            }
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="container py-4 py-md-5">

            <div className="row justify-content-center">

                <div className="col-12 col-sm-10 col-md-7 col-lg-6">

                    <div className="card shadow-sm p-3 p-md-4">

                        <h2 className="text-center fw-bold mb-3">
                            🏏 Make Your Prediction
                        </h2>

                        <p className="text-center text-muted">
                            Match ID: {id}
                        </p>

                        {message && (
                            <div className="alert alert-success">
                                {message}
                            </div>
                        )}

                        {error && (
                            <div className="alert alert-danger">
                                {error}
                            </div>
                        )}

                        <form onSubmit={handleSubmit}>

                            <div className="mb-3">
                                <label className="form-label">
                                    Select Innings
                                </label>

                                <select
                                    name="innings"
                                    className="form-select"
                                    value={formData.innings}
                                    onChange={handleChange}
                                >
                                    <option value={1}>1st Innings</option>
                                    <option value={2}>2nd Innings</option>
                                </select>
                            </div>

                            <div className="mb-3">
                                <label className="form-label">
                                    Over Number
                                </label>

                                <input
                                    type="number"
                                    name="overNumber"
                                    className="form-control"
                                    min="0"
                                    value={formData.overNumber}
                                    onChange={handleChange}
                                    required
                                />
                            </div>

                            <div className="mb-3">
                                <label className="form-label">
                                    Predicted Runs
                                </label>

                                <input
                                    type="number"
                                    name="predictedRuns"
                                    className="form-control"
                                    min="0"
                                    value={formData.predictedRuns}
                                    onChange={handleChange}
                                    required
                                />
                            </div>

                            <button
                                type="submit"
                                className="btn btn-primary w-100"
                                disabled={loading}
                            >
                                {loading
                                    ? 'Submitting...'
                                    : 'Submit Prediction'}
                            </button>

                        </form>

                        <Link
                            to={`/matches/${id}`}
                            className="btn btn-outline-secondary w-100 mt-3"
                        >
                            Back to Match
                        </Link>

                    </div>

                </div>

            </div>

        </div>
    );
}

export default Prediction;
