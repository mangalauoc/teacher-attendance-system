import api from './api';

const adminService = {
  getPendingRegistrations: async () => {
    const response = await api.get('/admin/registrations/pending');
    return response.data;
  },

  approveRegistration: async (requestId) => {
    const response = await api.post(`/admin/registrations/${requestId}/approve`);
    return response.data;
  },

  rejectRegistration: async (requestId, reason) => {
    const response = await api.post(`/admin/registrations/${requestId}/reject`, { reason });
    return response.data;
  },
};

export default adminService;
