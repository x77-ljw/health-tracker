<template>
  <div class="dashboard-page">
    <h1>个人体质跟踪系统</h1>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else class="dashboard-content">
      <div class="stats-grid">
        <div class="stat-card" v-if="dashboardData?.latestHealthData">
          <h3>最新健康数据</h3>
          <div class="stat-item">
            <span class="label">体重:</span>
            <span class="value">{{ dashboardData.latestHealthData.weight }} kg</span>
          </div>
          <div class="stat-item">
            <span class="label">身高:</span>
            <span class="value">{{ dashboardData.latestHealthData.height }} cm</span>
          </div>
          <div class="stat-item">
            <span class="label">BMI:</span>
            <span class="value">{{ dashboardData.latestHealthData.bmi?.toFixed(2) }}</span>
          </div>
          <div class="stat-item">
            <span class="label">年龄:</span>
            <span class="value">{{ dashboardData.latestHealthData.age }} 岁</span>
          </div>
        </div>
        <div class="stat-card">
          <h3>最近运动</h3>
          <div v-if="dashboardData?.recentExercises.length === 0" class="empty">
            暂无运动记录
          </div>
          <div v-else>
            <div
              v-for="exercise in dashboardData?.recentExercises.slice(0, 5)"
              :key="exercise.id"
              class="exercise-item"
            >
              <span class="exercise-type">{{ exercise.exerciseType }}</span>
              <span class="exercise-duration">{{ exercise.durationMinutes }} 分钟</span>
            </div>
          </div>
        </div>
        <div class="stat-card">
          <h3>最近生命体征</h3>
          <div v-if="dashboardData?.recentVitalSigns.length === 0" class="empty">
            暂无记录
          </div>
          <div v-else>
            <div
              v-for="vital in dashboardData?.recentVitalSigns.slice(0, 3)"
              :key="vital.id"
              class="vital-item"
            >
              <div class="vital-date">
                {{ new Date(vital.recordDate).toLocaleDateString('zh-CN') }}
              </div>
              <div class="vital-values">
                <span v-if="vital.heartRate">心率: {{ vital.heartRate }}</span>
                <span v-if="vital.bloodPressureSystolic">
                  血压: {{ vital.bloodPressureSystolic }}/{{ vital.bloodPressureDiastolic }}
                </span>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="quick-actions">
        <h2>快速操作</h2>
        <div class="action-buttons">
          <router-link to="/health-data" class="action-btn primary">
            录入健康数据
          </router-link>
          <router-link to="/exercise" class="action-btn primary">
            记录运动
          </router-link>
          <router-link to="/ai-coach" class="action-btn secondary">
            AI 教练
          </router-link>
          <router-link to="/visualization" class="action-btn secondary">
            数据可视化
          </router-link>
        </div>
      </div>
      <div class="recent-plans" v-if="dashboardData?.recentPlans.length">
        <h2>最近训练计划</h2>
        <div class="plans-grid">
          <div
            v-for="plan in dashboardData.recentPlans"
            :key="plan.id"
            class="plan-card"
          >
            <h3>{{ plan.planName }}</h3>
            <p class="plan-type">{{ plan.planType }}</p>
            <div class="plan-preview">
              {{ plan.content.substring(0, 100) }}...
            </div>
            <div class="plan-date">
              {{ new Date(plan.createdDate).toLocaleDateString('zh-CN') }}
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useHealthStore } from '../stores/healthStore';

const healthStore = useHealthStore();
const loading = ref(true);
const dashboardData = ref(healthStore.dashboardData);

onMounted(async () => {
  await healthStore.fetchDashboardData();
  dashboardData.value = healthStore.dashboardData;
  loading.value = false;
});
</script>

<style scoped>
.dashboard-page {
  padding: 20px;
  max-width: 1400px;
  margin: 0 auto;
}

.dashboard-page h1 {
  margin-bottom: 30px;
  color: #333;
}

.loading {
  text-align: center;
  padding: 40px;
  font-size: 18px;
  color: #666;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.stat-card h3 {
  margin-bottom: 15px;
  color: #333;
  border-bottom: 2px solid #4CAF50;
  padding-bottom: 10px;
}

.stat-item {
  display: flex;
  justify-content: space-between;
  padding: 8px 0;
  border-bottom: 1px solid #eee;
}

.stat-item:last-child {
  border-bottom: none;
}

.label {
  color: #666;
}

.value {
  font-weight: bold;
  color: #333;
}

.exercise-item,
.vital-item {
  padding: 10px 0;
  border-bottom: 1px solid #eee;
}

.exercise-item:last-child,
.vital-item:last-child {
  border-bottom: none;
}

.exercise-type {
  font-weight: 500;
  color: #333;
}

.exercise-duration {
  float: right;
  color: #666;
}

.vital-date {
  font-size: 12px;
  color: #999;
  margin-bottom: 5px;
}

.vital-values {
  font-size: 14px;
  color: #666;
}

.empty {
  color: #999;
  text-align: center;
  padding: 20px;
}

.quick-actions {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  margin-bottom: 30px;
}

.quick-actions h2 {
  margin-bottom: 20px;
  color: #333;
}

.action-buttons {
  display: flex;
  gap: 15px;
  flex-wrap: wrap;
}

.action-btn {
  padding: 12px 24px;
  border-radius: 6px;
  text-decoration: none;
  font-weight: 500;
  transition: all 0.3s;
  display: inline-block;
}

.action-btn.primary {
  background-color: #4CAF50;
  color: white;
}

.action-btn.primary:hover {
  background-color: #45a049;
}

.action-btn.secondary {
  background-color: #2196F3;
  color: white;
}

.action-btn.secondary:hover {
  background-color: #1976D2;
}

.recent-plans {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.recent-plans h2 {
  margin-bottom: 20px;
  color: #333;
}

.plans-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.plan-card {
  background: #f9f9f9;
  padding: 15px;
  border-radius: 6px;
  border-left: 4px solid #4CAF50;
}

.plan-card h3 {
  margin-bottom: 10px;
  color: #333;
  font-size: 16px;
}

.plan-type {
  color: #666;
  font-size: 12px;
  margin-bottom: 10px;
}

.plan-preview {
  color: #666;
  font-size: 14px;
  line-height: 1.5;
  margin-bottom: 10px;
}

.plan-date {
  color: #999;
  font-size: 12px;
}
</style>

