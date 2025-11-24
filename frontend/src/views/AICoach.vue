<template>
  <div class="ai-coach-page">
    <div class="page-header">
      <h1>AI 个人教练</h1>
      <div class="action-buttons">
        <button @click="generateTrainingPlan" :disabled="loading">
          生成训练计划
        </button>
        <button @click="generateDietPlan" :disabled="loading">
          生成饮食计划
        </button>
      </div>
    </div>
    <AIChat />
    <div v-if="recentPlans.length > 0" class="recent-plans">
      <h2>最近生成的计划</h2>
      <div class="plans-list">
        <div
          v-for="plan in recentPlans"
          :key="plan.id"
          class="plan-card"
        >
          <h3>{{ plan.planName }}</h3>
          <p class="plan-type">{{ plan.planType }}</p>
          <div class="plan-content">{{ plan.content }}</div>
          <p class="plan-date">
            {{ new Date(plan.createdDate).toLocaleString('zh-CN') }}
          </p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import AIChat from '../components/AIChat.vue';
import { trainingPlanApi } from '../services/api';
import type { TrainingPlan } from '../types';

const loading = ref(false);
const recentPlans = ref<TrainingPlan[]>([]);

const generateTrainingPlan = async () => {
  loading.value = true;
  try {
    await trainingPlanApi.generate('训练计划');
    await loadRecentPlans();
    alert('训练计划生成成功！');
  } catch (error: any) {
    alert('生成失败：' + (error.message || '未知错误'));
  } finally {
    loading.value = false;
  }
};

const generateDietPlan = async () => {
  loading.value = true;
  try {
    await trainingPlanApi.generate('饮食计划');
    await loadRecentPlans();
    alert('饮食计划生成成功！');
  } catch (error: any) {
    alert('生成失败：' + (error.message || '未知错误'));
  } finally {
    loading.value = false;
  }
};

const loadRecentPlans = async () => {
  try {
    const response = await trainingPlanApi.getRecent();
    recentPlans.value = response.data;
  } catch (error) {
    console.error('加载计划失败', error);
  }
};

onMounted(() => {
  loadRecentPlans();
});
</script>

<style scoped>
.ai-coach-page {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.page-header h1 {
  color: #333;
}

.action-buttons {
  display: flex;
  gap: 10px;
}

.action-buttons button {
  padding: 10px 20px;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.action-buttons button:hover:not(:disabled) {
  background-color: #45a049;
}

.action-buttons button:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}

.recent-plans {
  margin-top: 40px;
}

.recent-plans h2 {
  margin-bottom: 20px;
  color: #333;
}

.plans-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.plan-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.plan-card h3 {
  margin-bottom: 10px;
  color: #333;
}

.plan-type {
  color: #666;
  font-size: 14px;
  margin-bottom: 10px;
}

.plan-content {
  color: #333;
  line-height: 1.6;
  margin-bottom: 10px;
  max-height: 200px;
  overflow-y: auto;
  white-space: pre-wrap;
}

.plan-date {
  color: #999;
  font-size: 12px;
}
</style>

