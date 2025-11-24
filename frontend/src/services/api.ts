import axios from 'axios';
import type {
  HealthData,
  VitalSign,
  ExerciseRecord,
  TrainingPlan,
  AICoachRequest,
  AICoachResponse,
  DashboardData,
  ExerciseSummary
} from '../types';

const api = axios.create({
  baseURL: '/api',
  headers: {
    'Content-Type': 'application/json'
  }
});

// 健康数据API
export const healthDataApi = {
  getAll: () => api.get<HealthData[]>('/health-data'),
  getById: (id: number) => api.get<HealthData>(`/health-data/${id}`),
  getLatest: () => api.get<HealthData>('/health-data/latest'),
  getByDateRange: (startDate: string, endDate: string) =>
    api.get<HealthData[]>('/health-data/stats', {
      params: { startDate, endDate }
    }),
  create: (data: HealthData) => api.post<HealthData>('/health-data', data),
  update: (id: number, data: HealthData) =>
    api.put<HealthData>(`/health-data/${id}`, data),
  delete: (id: number) => api.delete(`/health-data/${id}`)
};

// 生命体征API
export const vitalSignApi = {
  getAll: () => api.get<VitalSign[]>('/vitals'),
  getById: (id: number) => api.get<VitalSign>(`/vitals/${id}`),
  getRecent: () => api.get<VitalSign[]>('/vitals/recent'),
  create: (data: VitalSign) => api.post<VitalSign>('/vitals', data),
  update: (id: number, data: VitalSign) =>
    api.put<VitalSign>(`/vitals/${id}`, data),
  delete: (id: number) => api.delete(`/vitals/${id}`)
};

// 运动记录API
export const exerciseApi = {
  getAll: () => api.get<ExerciseRecord[]>('/exercises'),
  getById: (id: number) => api.get<ExerciseRecord>(`/exercises/${id}`),
  getRecent: () => api.get<ExerciseRecord[]>('/exercises/recent'),
  getSummary: (startDate?: string) =>
    api.get<ExerciseSummary>('/exercises/summary', {
      params: startDate ? { startDate } : {}
    }),
  create: (data: ExerciseRecord) =>
    api.post<ExerciseRecord>('/exercises', data),
  update: (id: number, data: ExerciseRecord) =>
    api.put<ExerciseRecord>(`/exercises/${id}`, data),
  delete: (id: number) => api.delete(`/exercises/${id}`)
};

// AI教练API
export const aiCoachApi = {
  chat: (request: AICoachRequest) =>
    api.post<AICoachResponse>('/ai-coach/chat', request)
};

// 训练计划API
export const trainingPlanApi = {
  getAll: () => api.get<TrainingPlan[]>('/training-plans'),
  getById: (id: number) => api.get<TrainingPlan>(`/training-plans/${id}`),
  getByType: (planType: string) =>
    api.get<TrainingPlan[]>(`/training-plans/type/${planType}`),
  getRecent: () => api.get<TrainingPlan[]>('/training-plans/recent'),
  generate: (planType: string) =>
    api.post<TrainingPlan>('/training-plans/generate', null, {
      params: { planType }
    }),
  delete: (id: number) => api.delete(`/training-plans/${id}`)
};

// 仪表板API
export const dashboardApi = {
  getData: () => api.get<DashboardData>('/dashboard')
};

export default api;

