<template>
  <div class="health-form">
    <h3>录入健康数据</h3>
    <form @submit.prevent="handleSubmit">
      <div class="form-group">
        <label>体重 (kg)</label>
        <input
          v-model.number="formData.weight"
          type="number"
          step="0.1"
          required
          placeholder="请输入体重"
        />
      </div>
      <div class="form-group">
        <label>身高 (cm)</label>
        <input
          v-model.number="formData.height"
          type="number"
          step="0.1"
          required
          placeholder="请输入身高"
        />
      </div>
      <div class="form-group">
        <label>年龄</label>
        <input
          v-model.number="formData.age"
          type="number"
          required
          placeholder="请输入年龄"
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
import type { HealthData } from '../types';
import { healthDataApi } from '../services/api';

const emit = defineEmits<{
  (e: 'success'): void;
}>();

const loading = ref(false);
const formData = reactive<Partial<HealthData>>({
  weight: undefined,
  height: undefined,
  age: undefined,
  recordDate: new Date().toISOString().split('T')[0]
});

const handleSubmit = async () => {
  loading.value = true;
  try {
    await healthDataApi.create(formData as HealthData);
    emit('success');
    // 重置表单
    formData.weight = undefined;
    formData.height = undefined;
    formData.age = undefined;
    formData.recordDate = new Date().toISOString().split('T')[0];
  } catch (error: any) {
    alert('提交失败：' + (error.message || '未知错误'));
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.health-form {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.health-form h3 {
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

.form-group input {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-group input:focus {
  outline: none;
  border-color: #4CAF50;
}

button {
  width: 100%;
  padding: 12px;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s;
}

button:hover:not(:disabled) {
  background-color: #45a049;
}

button:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}
</style>

