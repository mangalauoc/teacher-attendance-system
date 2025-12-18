import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { useNavigate } from 'react-router-dom';
import attendanceService from '../services/attendanceService';
import notificationService from '../services/notificationService';
import adminService from '../services/adminService';
import './Dashboard.css';

const Dashboard = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const [attendanceData, setAttendanceData] = useState([]);
  const [notifications, setNotifications] = useState([]);
  const [unreadCount, setUnreadCount] = useState(0);
  const [pendingRegistrations, setPendingRegistrations] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showMarkAttendance, setShowMarkAttendance] = useState(false);
  const [attendanceForm, setAttendanceForm] = useState({
    attendanceDate: new Date().toISOString().split('T')[0],
    status: 'PRESENT',
    checkInTime: '',
    checkOutTime: '',
    notes: '',
  });

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      const endDate = new Date().toISOString().split('T')[0];
      const startDate = new Date(Date.now() - 30 * 24 * 60 * 60 * 1000).toISOString().split('T')[0];

      const [attendance, unread] = await Promise.all([
        user.role === 'TEACHER'
          ? attendanceService.getMyAttendance(startDate, endDate)
          : attendanceService.getAttendanceSummary(startDate, endDate),
        notificationService.getUnreadCount(),
      ]);

      setAttendanceData(attendance);
      setUnreadCount(unread);

      if (user.role === 'ADMIN' || user.role === 'PRINCIPAL') {
        const pending = await adminService.getPendingRegistrations();
        setPendingRegistrations(pending);
      }

      setLoading(false);
    } catch (error) {
      console.error('Error fetching data:', error);
      setLoading(false);
    }
  };

  const handleMarkAttendance = async (e) => {
    e.preventDefault();
    try {
      await attendanceService.markOwnAttendance(attendanceForm);
      alert('Attendance marked successfully!');
      setShowMarkAttendance(false);
      fetchData();
    } catch (error) {
      alert(error.response?.data?.message || 'Failed to mark attendance');
    }
  };

  const handleApproveRegistration = async (id) => {
    if (!window.confirm('Approve this registration?')) return;
    try {
      await adminService.approveRegistration(id);
      alert('Registration approved!');
      fetchData();
    } catch (error) {
      alert('Failed to approve registration');
    }
  };

  const handleRejectRegistration = async (id) => {
    const reason = prompt('Enter rejection reason:');
    if (!reason) return;
    try {
      await adminService.rejectRegistration(id, reason);
      alert('Registration rejected');
      fetchData();
    } catch (error) {
      alert('Failed to reject registration');
    }
  };

  const getStatusBadge = (status) => {
    const colors = {
      PRESENT: '#4caf50',
      ABSENT: '#f44336',
      LATE: '#ff9800',
      HALF_DAY: '#2196f3',
    };
    return (
      <span style={{
        padding: '4px 12px',
        borderRadius: '12px',
        background: colors[status] || '#999',
        color: 'white',
        fontSize: '12px',
        fontWeight: '600',
      }}>
        {status}
      </span>
    );
  };

  if (loading) {
    return <div className="dashboard-loading">Loading...</div>;
  }

  return (
    <div className="dashboard">
      <nav className="dashboard-nav">
        <h1>Daham Pasala Attendance</h1>
        <div className="nav-right">
          <button className="notification-btn" onClick={() => navigate('/notifications')}>
            Notifications {unreadCount > 0 && <span className="badge">{unreadCount}</span>}
          </button>
          <span className="user-info">{user.fullName} ({user.role})</span>
          <button className="btn-logout" onClick={logout}>Logout</button>
        </div>
      </nav>

      <div className="dashboard-content">
        <div className="welcome-card">
          <h2>Welcome, {user.fullName}!</h2>
          <p>Role: <strong>{user.role}</strong></p>
          {user.schoolId && <p>School ID: {user.schoolId}</p>}
        </div>

        {user.role !== 'ADMIN' && (
          <div className="action-card">
            <button
              className="btn-primary"
              onClick={() => setShowMarkAttendance(!showMarkAttendance)}
            >
              {showMarkAttendance ? 'Cancel' : 'Mark My Attendance'}
            </button>

            {showMarkAttendance && (
              <form onSubmit={handleMarkAttendance} className="attendance-form">
                <div className="form-row">
                  <div className="form-group">
                    <label>Date</label>
                    <input
                      type="date"
                      value={attendanceForm.attendanceDate}
                      onChange={(e) => setAttendanceForm({ ...attendanceForm, attendanceDate: e.target.value })}
                      required
                    />
                  </div>
                  <div className="form-group">
                    <label>Status</label>
                    <select
                      value={attendanceForm.status}
                      onChange={(e) => setAttendanceForm({ ...attendanceForm, status: e.target.value })}
                    >
                      <option value="PRESENT">Present</option>
                      <option value="ABSENT">Absent</option>
                      <option value="LATE">Late</option>
                      <option value="HALF_DAY">Half Day</option>
                    </select>
                  </div>
                </div>
                <div className="form-row">
                  <div className="form-group">
                    <label>Check In Time</label>
                    <input
                      type="time"
                      value={attendanceForm.checkInTime}
                      onChange={(e) => setAttendanceForm({ ...attendanceForm, checkInTime: e.target.value })}
                    />
                  </div>
                  <div className="form-group">
                    <label>Check Out Time</label>
                    <input
                      type="time"
                      value={attendanceForm.checkOutTime}
                      onChange={(e) => setAttendanceForm({ ...attendanceForm, checkOutTime: e.target.value })}
                    />
                  </div>
                </div>
                <div className="form-group">
                  <label>Notes</label>
                  <input
                    type="text"
                    value={attendanceForm.notes}
                    onChange={(e) => setAttendanceForm({ ...attendanceForm, notes: e.target.value })}
                    placeholder="Optional notes"
                  />
                </div>
                <button type="submit" className="btn-primary">Submit Attendance</button>
              </form>
            )}
          </div>
        )}

        {(user.role === 'ADMIN' || user.role === 'PRINCIPAL') && pendingRegistrations.length > 0 && (
          <div className="registrations-card">
            <h3>Pending Registrations ({pendingRegistrations.length})</h3>
            <div className="registrations-list">
              {pendingRegistrations.map((reg) => (
                <div key={reg.id} className="registration-item">
                  <div>
                    <strong>{reg.fullName}</strong>
                    <p>{reg.email}</p>
                    <p>Role: {reg.requestedRole}</p>
                  </div>
                  <div className="registration-actions">
                    <button
                      className="btn-approve"
                      onClick={() => handleApproveRegistration(reg.id)}
                    >
                      Approve
                    </button>
                    <button
                      className="btn-reject"
                      onClick={() => handleRejectRegistration(reg.id)}
                    >
                      Reject
                    </button>
                  </div>
                </div>
              ))}
            </div>
          </div>
        )}

        <div className="attendance-card">
          <h3>Recent Attendance (Last 30 Days)</h3>
          {attendanceData.length === 0 ? (
            <p>No attendance records found.</p>
          ) : (
            <div className="attendance-table">
              <table>
                <thead>
                  <tr>
                    {user.role !== 'TEACHER' && <th>Teacher</th>}
                    <th>Date</th>
                    <th>Status</th>
                    <th>Check In</th>
                    <th>Check Out</th>
                    <th>Marked By</th>
                  </tr>
                </thead>
                <tbody>
                  {attendanceData.slice(0, 10).map((record) => (
                    <tr key={record.id}>
                      {user.role !== 'TEACHER' && <td>{record.userName}</td>}
                      <td>{record.attendanceDate}</td>
                      <td>{getStatusBadge(record.status)}</td>
                      <td>{record.checkInTime || '-'}</td>
                      <td>{record.checkOutTime || '-'}</td>
                      <td>{record.markedByName}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
