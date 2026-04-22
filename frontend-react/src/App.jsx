import { useEffect, useState } from "react";
import axios from "axios";
import "./App.css";

const API = "http://localhost:8080";

function App() {
  const [registerForm, setRegisterForm] = useState({
    username: "",
    email: "",
    password: "",
  });

  const [loginForm, setLoginForm] = useState({
    email: "",
    password: "",
  });

  const [movieForm, setMovieForm] = useState({
    title: "",
    genre: "",
    duration: "",
    showtime: "",
    price: "",
  });

  const [bookingForm, setBookingForm] = useState({
    userId: "",
    movieId: "",
    movieName: "",
    seats: "",
    totalAmount: "",
  });

  const [movies, setMovies] = useState([]);
  const [bookings, setBookings] = useState([]);
  const [message, setMessage] = useState("");

  const getErrorMessage = (error, fallback) => {
    const data = error?.response?.data;

    if (typeof data === "string" && data.trim() !== "") {
      return data;
    }

    if (data?.message) {
      return data.message;
    }

    return fallback;
  };

  const fetchMovies = async () => {
    try {
      const res = await axios.get(`${API}/api/movies`);
      setMovies(res.data);
    } catch (error) {
      console.error("Fetch movies error:", error);
    }
  };

  const fetchBookings = async () => {
    try {
      const res = await axios.get(`${API}/api/bookings`);
      setBookings(res.data);
    } catch (error) {
      console.error("Fetch bookings error:", error);
    }
  };

  useEffect(() => {
    fetchMovies();
    fetchBookings();
  }, []);

  const handleRegisterChange = (e) => {
    const { name, value } = e.target;
    setRegisterForm((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleLoginChange = (e) => {
    const { name, value } = e.target;
    setLoginForm((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleMovieChange = (e) => {
    const { name, value } = e.target;
    setMovieForm((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleBookingChange = (e) => {
    const { name, value } = e.target;
    setBookingForm((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleRegister = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const payload = {
        username: registerForm.username.trim(),
        email: registerForm.email.trim(),
        password: registerForm.password.trim(),
      };

      const res = await axios.post(`${API}/api/users/register`, payload);

      setMessage(
        typeof res.data === "string"
          ? res.data
          : res.data?.message || "Register successful"
      );

      setRegisterForm({
        username: "",
        email: "",
        password: "",
      });
    } catch (error) {
      console.error("Register error:", error.response?.data || error.message);
      setMessage(getErrorMessage(error, "Register failed"));
    }
  };

  const handleLogin = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const payload = {
        email: loginForm.email.trim(),
        password: loginForm.password.trim(),
      };

      const res = await axios.post(`${API}/api/users/login`, payload);

      setMessage(
        typeof res.data === "string"
          ? res.data
          : res.data?.message || "Login successful"
      );

      setLoginForm({
        email: "",
        password: "",
      });
    } catch (error) {
      console.error("Login error:", error.response?.data || error.message);
      setMessage(getErrorMessage(error, "Login failed"));
    }
  };

  const handleAddMovie = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const payload = {
        title: movieForm.title.trim(),
        genre: movieForm.genre.trim(),
        duration: Number(movieForm.duration),
        showtime: movieForm.showtime.trim(),
        price: Number(movieForm.price),
      };

      const res = await axios.post(`${API}/api/movies`, payload);

      setMessage(`Thêm phim thành công: ${res.data.title}`);
      setMovieForm({
        title: "",
        genre: "",
        duration: "",
        showtime: "",
        price: "",
      });

      fetchMovies();
    } catch (error) {
      console.error("Add movie error:", error.response?.data || error.message);
      setMessage(getErrorMessage(error, "Thêm phim thất bại"));
    }
  };

  const handleBooking = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const payload = {
        userId: Number(bookingForm.userId),
        movieId: Number(bookingForm.movieId),
        movieName: bookingForm.movieName.trim(),
        seats: bookingForm.seats
          .split(",")
          .map((seat) => seat.trim())
          .filter((seat) => seat !== ""),
        totalAmount: Number(bookingForm.totalAmount),
      };

      const res = await axios.post(`${API}/api/bookings`, payload);

      setMessage(`Đặt vé thành công. Booking ID: ${res.data.id}`);
      setBookingForm({
        userId: "",
        movieId: "",
        movieName: "",
        seats: "",
        totalAmount: "",
      });

      fetchBookings();
      setTimeout(fetchBookings, 2000);
    } catch (error) {
      console.error("Booking error:", error.response?.data || error.message);
      setMessage(getErrorMessage(error, "Đặt vé thất bại"));
    }
  };

  return (
    <div className="app">
      <h1>Movie Ticket System</h1>
      {message && <p className="message">{message}</p>}

      <div className="grid">
        <div className="card">
          <h2>Register</h2>
          <form onSubmit={handleRegister}>
            <input
              type="text"
              name="username"
              placeholder="Username"
              value={registerForm.username}
              onChange={handleRegisterChange}
              required
            />
            <input
              type="email"
              name="email"
              placeholder="Email"
              value={registerForm.email}
              onChange={handleRegisterChange}
              required
            />
            <input
              type="password"
              name="password"
              placeholder="Password"
              value={registerForm.password}
              onChange={handleRegisterChange}
              required
            />
            <button type="submit">Register</button>
          </form>
        </div>

        <div className="card">
          <h2>Login</h2>
          <form onSubmit={handleLogin}>
            <input
              type="email"
              name="email"
              placeholder="Email"
              value={loginForm.email}
              onChange={handleLoginChange}
              required
            />
            <input
              type="password"
              name="password"
              placeholder="Password"
              value={loginForm.password}
              onChange={handleLoginChange}
              required
            />
            <button type="submit">Login</button>
          </form>
        </div>

        <div className="card">
          <h2>Thêm phim</h2>
          <form onSubmit={handleAddMovie}>
            <input
              type="text"
              name="title"
              placeholder="Tên phim"
              value={movieForm.title}
              onChange={handleMovieChange}
              required
            />
            <input
              type="text"
              name="genre"
              placeholder="Thể loại"
              value={movieForm.genre}
              onChange={handleMovieChange}
              required
            />
            <input
              type="number"
              name="duration"
              placeholder="Thời lượng"
              value={movieForm.duration}
              onChange={handleMovieChange}
              required
            />
            <input
              type="text"
              name="showtime"
              placeholder="Suất chiếu (vd: 2026-04-22 19:00)"
              value={movieForm.showtime}
              onChange={handleMovieChange}
              required
            />
            <input
              type="number"
              name="price"
              placeholder="Giá"
              value={movieForm.price}
              onChange={handleMovieChange}
              required
            />
            <button type="submit">Thêm phim</button>
          </form>
        </div>

        <div className="card">
          <h2>Đặt vé</h2>
          <form onSubmit={handleBooking}>
            <input
              type="number"
              name="userId"
              placeholder="User ID"
              value={bookingForm.userId}
              onChange={handleBookingChange}
              required
            />
            <input
              type="number"
              name="movieId"
              placeholder="Movie ID"
              value={bookingForm.movieId}
              onChange={handleBookingChange}
              required
            />
            <input
              type="text"
              name="movieName"
              placeholder="Movie Name"
              value={bookingForm.movieName}
              onChange={handleBookingChange}
              required
            />
            <input
              type="text"
              name="seats"
              placeholder="Seats (vd: A1,A2)"
              value={bookingForm.seats}
              onChange={handleBookingChange}
              required
            />
            <input
              type="number"
              name="totalAmount"
              placeholder="Total Amount"
              value={bookingForm.totalAmount}
              onChange={handleBookingChange}
              required
            />
            <button type="submit">Đặt vé</button>
          </form>
        </div>
      </div>

      <div className="grid">
        <div className="card">
          <h2>Danh sách phim</h2>
          {movies.length === 0 ? (
            <p>Chưa có phim nào</p>
          ) : (
            <ul>
              {movies.map((movie) => (
                <li key={movie.id}>
                  <strong>{movie.title}</strong> - {movie.genre} - {movie.duration} phút -{" "}
                  {movie.showtime} - {movie.price}
                </li>
              ))}
            </ul>
          )}
        </div>

        <div className="card">
          <h2>Danh sách booking</h2>
          {bookings.length === 0 ? (
            <p>Chưa có booking nào</p>
          ) : (
            <ul>
              {bookings.map((booking) => (
                <li key={booking.id}>
                  <strong>Booking #{booking.id}</strong> - User {booking.userId} - Movie{" "}
                  {booking.movieName} - Seats: {booking.seats} - Total: {booking.totalAmount} -{" "}
                  Status: {booking.status}
                </li>
              ))}
            </ul>
          )}
        </div>
      </div>
    </div>
  );
}

export default App;