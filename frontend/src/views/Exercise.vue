<template>
  <div class="exercise-page">
    <h1>运动记录</h1>
    <div class="page-content">
      <div class="form-section">
        <ExerciseForm @success="loadData" />
      </div>
      <div class="data-list">
        <h2>运动记录列表</h2>
        <div v-if="loading" class="loading">加载中...</div>
        <div v-else>
          <div class="summary" v-if="summary">
            <h3>统计信息（最近30天）</h3>
            <div class="summary-cards">
              <div class="summary-card">
                <div class="summary-label">总消耗卡路里</div>
                <div class="summary-value">{{ summary.totalCaloriesBurned }}</div>
              </div>
              <div class="summary-card">
                <div class="summary-label">总运动时长</div>
                <div class="summary-value">{{ summary.totalDurationMinutes }} 分钟</div>
              </div>
            </div>
          </div>
          <table>
            <thead>
              <tr>
                <th>日期</th>
                <th>运动类型</th>
                <th>时长 (分钟)</th>
                <th>强度</th>
                <th>卡路里</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in exercises" :key="item.id">
                <td>{{ item.recordDate }}</td>
                <td>{{ item.exerciseType }}</td>
                <td>{{ item.durationMinutes }}</td>
                <td>{{ item.intensity }}</td>
                <td>{{ item.caloriesBurned || '-' }}</td>
                <td>
                  <button @click="deleteExercise(item.id!)" class="delete-btn">
                    删除
                  </button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import ExerciseForm from '../components/ExerciseForm.vue';
import { exerciseApi } from '../services/api';
import type { ExerciseRecord, ExerciseSummary } from '../types';

const loading = ref(false);
const exercises = ref<ExerciseRecord[]>([]);
const summary = ref<ExerciseSummary | null>(null);

const loadData = async () => {
  loading.value = true;
  try {
    const [exerciseRes, summaryRes] = await Promise.all([
      exerciseApi.getAll(),
      exerciseApi.getSummary()
    ]);
    exercises.value = exerciseRes.data;
    summary.value = summaryRes.data;
  } catch (error) {
    console.error('加载数据失败', error);
  } finally {
    loading.value = false;
  }
};

const deleteExercise = async (id: number) => {
  if (confirm('确定要删除这条记录吗？')) {
    try {
      await exerciseApi.delete(id);
      await loadData();
    } catch (error) {
      alert('删除失败');
    }
  }
};

onMounted(() => {
  loadData();
});
</script>

<style scoped>
.exercise-page {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.exercise-page h1 {
  margin-bottom: 30px;
  color: #333;
}

.page-content {
  display: grid;
  grid-template-columns: 400px 1fr;
  gap: 30px;
}

.form-section {
  background: #f9f9f9;
  padding: 20px;
  border-radius: 8px;
}

.data-list h2 {
  margin-bottom: 20px;
  color: #333;
}

.summary {
  margin-bottom: 30px;
}

.summary h3 {
  margin-bottom: 15px;
  color: #333;
}

.summary-cards {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.summary-card {
  flex: 1;
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.summary-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
}

.summary-value {
  font-size: 24px;
  font-weight: bold;
  color: #4CAF50;
}

table {
  width: 100%;
  border-collapse: collapse;
  background: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

thead {
  background-color: #2196F3;
  color: white;
}

th,
td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

tbody tr:hover {
  background-color: #f5f5f5;
}

.delete-btn {
  padding: 6px 12px;
  background-color: #f44336;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 12px;
}

.delete-btn:hover {
  background-color: #d32f2f;
}

.loading {
  text-align: center;
  padding: 40px;
  color: #666;
}
</style>

