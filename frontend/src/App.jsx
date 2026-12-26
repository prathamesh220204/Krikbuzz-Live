import { BrowserRouter, Routes, Route } from "react-router-dom";

import Navbar from "./components/Navbar";
import Home from "./pages/Home";
import Login from "./pages/Login";
import Register from "./pages/Register";
import MatchDetails from "./pages/MatchDetails";
import NotFound from "./pages/NotFound";
import Prediction from "./pages/Prediction";
import MyPredictions from "./pages/MyPredictions";
import Leaderboard from "./pages/Leaderboard";
import ProtectedRoute from "./components/ProtectedRoute";

function App() {
  return (
    <BrowserRouter>
      <Navbar />

      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />
        <Route path="/matches/:id" element={<MatchDetails />} />
        <Route path="*" element={<NotFound />} />
        <Route path="/matches/:id/predictions" element={<Prediction />} />
        <Route path="/my-predictions" element={<MyPredictions />} />
        <Route path="/leaderboard" element={<Leaderboard />} />

        {/* Protected Routes */}
        <Route element={<ProtectedRoute />}>
          <Route path="/matches/:id/predictions" element={<Prediction />} />

          <Route path="/my-predictions" element={<MyPredictions />} />
        </Route>

        <Route path="*" element={<NotFound />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
