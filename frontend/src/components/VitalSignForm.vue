<template>
  <div class="vital-sign-form">
    <h3>录入生命体征</h3>
    <form @submit.prevent="handleSubmit">
      <div class="form-group">
        <label>心率 (bpm)</label>
        <input
          v-model.number="formData.heartRate"
          type="number"
          placeholder="请输入心率"
        />
      </div>
      <div class="form-group">
        <label>收缩压 (mmHg)</label>
        <input
          v-model.number="formData.bloodPressureSystolic"
          type="number"
          placeholder="请输入收缩压"
        />
      </div>
      <div class="form-group">
        <label>舒张压 (mmHg)</label>
        <input
          v-model.number="formData.bloodPressureDiastolic"
          type="number"
          placeholder="请输入舒张压"
        />
      </div>
      <div class="form-group">
        <label>血糖 (mmol/L)</label>
        <input
          v-model.number="formData.bloodSugar"
          type="number"
          step="0.1"
          placeholder="请输入血糖值"
        />
      </div>
      <div class="form-group">
        <label>记录时间</label>
        <input
          v-model="formData.recordDate"
          type="datetime-local"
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
import type { VitalSign } from '../types';
import { vitalSignApi } from '../services/api';

const emit = defineEmits<{
  (e: 'success'): void;
}>();

const loading = ref(false);
const now = new Date();
now.setMinutes(now.getMinutes() - now.getTimezoneOffset());
const defaultDateTime = now.toISOString().slice(0, 16);

const formData = reactive<Partial<VitalSign>>({
  heartRate: undefined,
  bloodPressureSystolic: undefined,
  bloodPressureDiastolic: undefined,
  bloodSugar: undefined,
  recordDate: defaultDateTime
});

const handleSubmit = async () => {
  loading.value = true;
  try {
    const submitData = {
      ...formData,
      recordDate: new Date(formData.recordDate!).toISOString()
    };
    await vitalSignApi.create(submitData as VitalSign);
    emit('success');
    // 重置表单
    formData.heartRate = undefined;
    formData.bloodPressureSystolic = undefined;
    formData.bloodPressureDiastolic = undefined;
    formData.bloodSugar = undefined;
    formData.recordDate = defaultDateTime;
  } catch (error: any) {
    alert('提交失败：' + (error.message || '未知错误'));
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.vital-sign-form {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.vital-sign-form h3 {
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
  border-color: #FF9800;
}

button {
  width: 100%;
  padding: 12px;
  background-color: #FF9800;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s;
}

button:hover:not(:disabled) {
  background-color: #F57C00;
}

button:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}
</style>

