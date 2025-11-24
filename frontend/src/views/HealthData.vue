<template>
  <div class="health-data-page">
    <h1>健康数据管理</h1>
    <div class="page-content">
      <div class="form-section">
        <HealthForm @success="loadData" />
      </div>
      <div class="form-section">
        <VitalSignForm @success="loadData" />
      </div>
      <div class="data-list">
        <h2>历史记录</h2>
        <div v-if="loading" class="loading">加载中...</div>
        <div v-else>
          <div class="data-section">
            <h3>健康数据</h3>
            <table>
              <thead>
                <tr>
                  <th>日期</th>
                  <th>体重 (kg)</th>
                  <th>身高 (cm)</th>
                  <th>BMI</th>
                  <th>年龄</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="item in healthData" :key="item.id">
                  <td>{{ item.recordDate }}</td>
                  <td>{{ item.weight }}</td>
                  <td>{{ item.height }}</td>
                  <td>{{ item.bmi?.toFixed(2) }}</td>
                  <td>{{ item.age }}</td>
                  <td>
                    <button @click="deleteHealthData(item.id!)" class="delete-btn">
                      删除
                    </button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
          <div class="data-section">
            <h3>生命体征</h3>
            <table>
              <thead>
                <tr>
                  <th>时间</th>
                  <th>心率</th>
                  <th>血压</th>
                  <th>血糖</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="item in vitalSigns" :key="item.id">
                  <td>{{ new Date(item.recordDate).toLocaleString('zh-CN') }}</td>
                  <td>{{ item.heartRate || '-' }}</td>
                  <td>
                    {{ item.bloodPressureSystolic && item.bloodPressureDiastolic
                      ? `${item.bloodPressureSystolic}/${item.bloodPressureDiastolic}`
                      : '-' }}
                  </td>
                  <td>{{ item.bloodSugar || '-' }}</td>
                  <td>
                    <button @click="deleteVitalSign(item.id!)" class="delete-btn">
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
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import HealthForm from '../components/HealthForm.vue';
import VitalSignForm from '../components/VitalSignForm.vue';
import { healthDataApi, vitalSignApi } from '../services/api';
import type { HealthData, VitalSign } from '../types';

const loading = ref(false);
const healthData = ref<HealthData[]>([]);
const vitalSigns = ref<VitalSign[]>([]);

const loadData = async () => {
  loading.value = true;
  try {
    const [healthRes, vitalRes] = await Promise.all([
      healthDataApi.getAll(),
      vitalSignApi.getAll()
    ]);
    healthData.value = healthRes.data;
    vitalSigns.value = vitalRes.data;
  } catch (error) {
    console.error('加载数据失败', error);
  } finally {
    loading.value = false;
  }
};

const deleteHealthData = async (id: number) => {
  if (confirm('确定要删除这条记录吗？')) {
    try {
      await healthDataApi.delete(id);
      await loadData();
    } catch (error) {
      alert('删除失败');
    }
  }
};

const deleteVitalSign = async (id: number) => {
  if (confirm('确定要删除这条记录吗？')) {
    try {
      await vitalSignApi.delete(id);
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
.health-data-page {
  padding: 20px;
  max-width: 1400px;
  margin: 0 auto;
}

.health-data-page h1 {
  margin-bottom: 30px;
  color: #333;
}

.page-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 30px;
}

.data-list {
  grid-column: 1 / -1;
}

.form-section {
  background: #f9f9f9;
  padding: 20px;
  border-radius: 8px;
}

.data-section {
  margin-bottom: 30px;
}

.data-section h3 {
  margin-bottom: 15px;
  color: #333;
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
  background-color: #4CAF50;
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

