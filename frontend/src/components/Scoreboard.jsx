function Scoreboard({ score }) {
  if (!score) {
    return <p>Score not available.</p>;
  }

  return (
    <div className="card shadow scoreboard-card mb-4">
      <div className="card-body text-center">
        <h5 className="text-muted">
          {score.innings === 1 ? "1st Innings" : "2nd Innings"}
        </h5>

        <h1 className="display-3 fw-bold text-primary">
          {score.runs}/{score.wickets}
        </h1>

        <h4>Overs: {score.overs}</h4>

        <div className="row mt-4">
          <div className="col-4">
            <h6>Runs</h6>
            <h4>{score.runs}</h4>
          </div>

          <div className="col-4">
            <h6>Wickets</h6>
            <h4>{score.wickets}</h4>
          </div>

          <div className="col-4">
            <h6>Extras</h6>
            <h4>{score.extras}</h4>
          </div>
        </div>

        <p className="text-muted mt-3 mb-0">Legal Balls: {score.legalBalls}</p>
      </div>
    </div>
  );
}

export default Scoreboard;
