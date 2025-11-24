import { defineStore } from 'pinia';
import { ref } from 'vue';
import type {
  HealthData,
  VitalSign,
  ExerciseRecord,
  TrainingPlan,
  DashboardData
} from '../types';
import {
  healthDataApi,
  vitalSignApi,
  exerciseApi,
  trainingPlanApi,
  dashboardApi
} from '../services/api';

export const useHealthStore = defineStore('health', () => {
  const dashboardData = ref<DashboardData | null>(null);
  const loading = ref(false);
  const error = ref<string | null>(null);

  // 获取仪表板数据
  const fetchDashboardData = async () => {
    loading.value = true;
    error.value = null;
    try {
      const response = await dashboardApi.getData();
      dashboardData.value = response.data;
    } catch (err: any) {
      error.value = err.message || '获取数据失败';
    } finally {
      loading.value = false;
    }
  };

  // 健康数据操作
  const createHealthData = async (data: HealthData) => {
    try {
      await healthDataApi.create(data);
      await fetchDashboardData();
    } catch (err: any) {
      throw new Error(err.message || '创建健康数据失败');
    }
  };

  // 生命体征操作
  const createVitalSign = async (data: VitalSign) => {
    try {
      await vitalSignApi.create(data);
      await fetchDashboardData();
    } catch (err: any) {
      throw new Error(err.message || '创建生命体征数据失败');
    }
  };

  // 运动记录操作
  const createExercise = async (data: ExerciseRecord) => {
    try {
      await exerciseApi.create(data);
      await fetchDashboardData();
    } catch (err: any) {
      throw new Error(err.message || '创建运动记录失败');
    }
  };

  return {
    dashboardData,
    loading,
    error,
    fetchDashboardData,
    createHealthData,
    createVitalSign,
    createExercise
  };
});

