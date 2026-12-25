function Home() {
  return (
    <div className="container mt-5">

      <div className="text-center mb-5">
        <h1 className="fw-bold">Welcome to Krikbuzz Live</h1>
        <p className="text-muted">
          Live Cricket Scores, Predictions and Leaderboard
        </p>
      </div>

      <div className="row g-4">

        <div className="col-md-4">
          <div className="card shadow text-center p-4">
            <h4>Live Matches</h4>
            <p>Follow live cricket matches and scores.</p>
          </div>
        </div>

        <div className="col-md-4">
          <div className="card shadow text-center p-4">
            <h4>Predictions</h4>
            <p>Predict match scores and earn points.</p>
          </div>
        </div>

        <div className="col-md-4">
          <div className="card shadow text-center p-4">
            <h4>Leaderboard</h4>
            <p>Check your ranking and points.</p>
          </div>
        </div>

      </div>
    </div>
  );
}

export default Home;