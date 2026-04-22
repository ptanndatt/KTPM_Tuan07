import axios from "axios";

const API = "http://localhost:8080";

export const registerUser = (data) => axios.post(`${API}/api/users/register`, data);
export const loginUser = (data) => axios.post(`${API}/api/users/login`, data);
export const getMovies = () => axios.get(`${API}/api/movies`);
export const addMovie = (data) => axios.post(`${API}/api/movies`, data);
export const createBooking = (data) => axios.post(`${API}/api/bookings`, data);
export const getBookings = () => axios.get(`${API}/api/bookings`);
