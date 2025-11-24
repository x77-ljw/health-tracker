<template>
  <div class="exercise-form">
    <h3>录入运动记录</h3>
    <form @submit.prevent="handleSubmit">
      <div class="form-group">
        <label>运动类型</label>
        <select v-model="formData.exerciseType" required>
          <option value="">请选择</option>
          <option value="跑步">跑步</option>
          <option value="游泳">游泳</option>
          <option value="健身">健身</option>
          <option value="骑行">骑行</option>
          <option value="瑜伽">瑜伽</option>
          <option value="其他">其他</option>
        </select>
      </div>
      <div class="form-group">
        <label>运动时长 (分钟)</label>
        <input
          v-model.number="formData.durationMinutes"
          type="number"
          required
          placeholder="请输入运动时长"
        />
      </div>
      <div class="form-group">
        <label>强度</label>
        <select v-model="formData.intensity" required>
          <option value="">请选择</option>
          <option value="低">低</option>
          <option value="中">中</option>
          <option value="高">高</option>
        </select>
      </div>
      <div class="form-group">
        <label>消耗卡路里 (可选)</label>
        <input
          v-model.number="formData.caloriesBurned"
          type="number"
          placeholder="请输入消耗的卡路里"
        />
      </div>
      <div class="form-group">
        <label>记录日期</label>
        <input
          v-model="formData.recordDate"
          type="date"
          required
        />
      </div>
      <button type="submit" :disabled="loading">
        {{ loading ? '提交中...' : '提交' }}
      </button>
    </form>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue';
import type { ExerciseRecord } from '../types';
import { exerciseApi } from '../services/api';

const emit = defineEmits<{
  (e: 'success'): void;
}>();

const loading = ref(false);
const formData = reactive<Partial<ExerciseRecord>>({
  exerciseType: '',
  durationMinutes: undefined,
  intensity: '',
  caloriesBurned: undefined,
  recordDate: new Date().toISOString().split('T')[0]
});

const handleSubmit = async () => {
  loading.value = true;
  try {
    await exerciseApi.create(formData as ExerciseRecord);
    emit('success');
    // 重置表单
    formData.exerciseType = '';
    formData.durationMinutes = undefined;
    formData.intensity = '';
    formData.caloriesBurned = undefined;
    formData.recordDate = new Date().toISOString().split('T')[0];
  } catch (error: any) {
    alert('提交失败：' + (error.message || '未知错误'));
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.exercise-form {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.exercise-form h3 {
  margin-bottom: 20px;
  color: #333;
}

.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  color: #666;
  font-weight: 500;
}

.form-group input,
.form-group select {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-group input:focus,
.form-group select:focus {
  outline: none;
  border-color: #2196F3;
}

button {
  width: 100%;
  padding: 12px;
  background-color: #2196F3;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s;
}

button:hover:not(:disabled) {
  background-color: #1976D2;
}

button:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}
</style>

