import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import './Auth.css';

const Register = () => {
  const navigate = useNavigate();
  const { register } = useAuth();
  const [formData, setFormData] = useState({
    email: '',
    fullName: '',
    phone: '',
    requestedRole: 'TEACHER',
    schoolId: '1',
    notes: '',
  });
  const [error, setError] = useState('');
  const [success, setSuccess] = useState(false);
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    const result = await register({
      ...formData,
      schoolId: parseInt(formData.schoolId),
    });

    if (result.success) {
      setSuccess(true);
      setTimeout(() => navigate('/login'), 3000);
    } else {
      setError(result.message);
    }

    setLoading(false);
  };

  if (success) {
    return (
      <div className="auth-container">
        <div className="auth-card">
          <h2>Registration Successful!</h2>
          <div className="success-message">
            Your registration request has been submitted successfully.
            Please wait for administrator approval. You will be redirected to login...
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="auth-container">
      <div className="auth-card">
        <h2>Daham Pasala Attendance System</h2>
        <h3>Register</h3>

        {error && <div className="error-message">{error}</div>}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Email *</label>
            <input
              type="email"
              name="email"
              value={formData.email}
              onChange={handleChange}
              required
              placeholder="Enter your email"
            />
          </div>

          <div className="form-group">
            <label>Full Name *</label>
            <input
              type="text"
              name="fullName"
              value={formData.fullName}
              onChange={handleChange}
              required
              placeholder="Enter your full name"
            />
          </div>

          <div className="form-group">
            <label>Phone</label>
            <input
              type="tel"
              name="phone"
              value={formData.phone}
              onChange={handleChange}
              placeholder="Enter your phone number"
            />
          </div>

          <div className="form-group">
            <label>Requested Role *</label>
            <select
              name="requestedRole"
              value={formData.requestedRole}
              onChange={handleChange}
              required
            >
              <option value="TEACHER">Teacher</option>
              <option value="TEACHER_IN_CHARGE">Teacher In Charge</option>
              <option value="PRINCIPAL">Principal</option>
            </select>
          </div>

          <div className="form-group">
            <label>School *</label>
            <select
              name="schoolId"
              value={formData.schoolId}
              onChange={handleChange}
              required
            >
              <option value="1">Colombo International Daham Pasala</option>
              <option value="2">Kandy Central Daham Pasala</option>
              <option value="3">Galle Buddhist Academy</option>
              <option value="4">Jaffna Dhamma School</option>
            </select>
          </div>

          <div className="form-group">
            <label>Notes</label>
            <input
              type="text"
              name="notes"
              value={formData.notes}
              onChange={handleChange}
              placeholder="Any additional information"
            />
          </div>

          <button type="submit" className="btn-primary" disabled={loading}>
            {loading ? 'Submitting...' : 'Register'}
          </button>
        </form>

        <p className="auth-link">
          Already have an account? <Link to="/login">Login here</Link>
        </p>
      </div>
    </div>
  );
};

export default Register;
