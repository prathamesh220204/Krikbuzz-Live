function BallCommentary({ balls }) {
    return (
        <div className="card shadow-sm">
            <div className="card-header bg-dark text-white">
                <h5 className="mb-0">Ball-by-Ball Commentary</h5>
            </div>

            <div className="card-body">

                {balls.length === 0 ? (
                    <p className="text-muted">No commentary available.</p>
                ) : (
                    [...balls].reverse().map((ball) => (
                        <div className="border-bottom py-3" key={ball.id}>

                            <div className="d-flex justify-content-between">
                                <strong>
                                    Over {ball.overNumber}.{ball.ballNumber}
                                </strong>

                                <span className={`badge ${
                                    ball.wicket ? 'bg-danger' : 'bg-primary'
                                }`}>
                                    {ball.wicket
                                        ? 'WICKET'
                                        : `${ball.runs + ball.extras} Runs`}
                                </span>
                            </div>

                            <p className="mt-2 mb-1">
                                {ball.commentary || 'Ball delivered'}
                            </p>

                            <small className="text-muted">
                                Batter: {ball.batter || 'Not available'}
                                {' | '}
                                Bowler: {ball.bowler || 'Not available'}
                            </small>

                            {ball.extras > 0 && (
                                <div>
                                    <small className="text-warning">
                                        Extras: {ball.extras}
                                    </small>
                                </div>
                            )}

                        </div>
                    ))
                )}

            </div>
        </div>
    );
}

export default BallCommentary;