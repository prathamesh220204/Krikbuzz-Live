import { Link } from 'react-router-dom';

function MatchCard({ match }) {
    return (
        <div className="card shadow-sm h-100">
            <div className="card-body">

                <div className="d-flex justify-content-between mb-3">
                    <span className="badge bg-primary">
                        {match.status}
                    </span>

                    {match.status === 'LIVE' && (
                        <span className="badge bg-danger">LIVE</span>
                    )}
                </div>

                <h5 className="text-center fw-bold">
                    {match.teamA}
                </h5>

                <h6 className="text-center text-muted">VS</h6>

                <h5 className="text-center fw-bold">
                    {match.teamB}
                </h5>

                <hr />

                <p className="mb-2">
                    <strong>Venue:</strong> {match.venue}
                </p>

                <p className="mb-3">
                    <strong>Start:</strong>{' '}
                    {match.startTime
                        ? new Date(match.startTime).toLocaleString()
                        : 'Not available'}
                </p>

                <Link
                    to={`/matches/${match.id}`}
                    className="btn btn-outline-primary w-100"
                >
                    View Match
                </Link>

            </div>
        </div>
    );
}

export default MatchCard;