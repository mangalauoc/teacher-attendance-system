import api from './api';

const attendanceService = {
  markOwnAttendance: async (attendanceData) => {
    const response = await api.post('/attendance/mark', attendanceData);
    return response.data;
  },

  markAttendanceForTeacher: async (teacherId, attendanceData) => {
    const response = await api.post(`/attendance/mark/${teacherId}`, attendanceData);
    return response.data;
  },

  getMyAttendance: async (startDate, endDate) => {
    const response = await api.get('/attendance/my', {
      params: { startDate, endDate },
    });
    return response.data;
  },

  getTeacherAttendance: async (teacherId, startDate, endDate) => {
    const response = await api.get(`/attendance/teacher/${teacherId}`, {
      params: { startDate, endDate },
    });
    return response.data;
  },

  getAttendanceSummary: async (startDate, endDate) => {
    const response = await api.get('/attendance/summary', {
      params: { startDate, endDate },
    });
    return response.data;
  },
};

export default attendanceService;
