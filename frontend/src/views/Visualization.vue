<template>
  <div class="visualization-page">
    <h1>数据可视化</h1>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else class="charts-container">
      <div class="chart-row">
        <div class="chart-wrapper">
          <Line
            :data="weightChartData"
            :options="chartOptions"
          />
        </div>
      </div>
      <div class="chart-row">
        <div class="chart-wrapper">
          <Bar
            :data="exerciseChartData"
            :options="chartOptions"
          />
        </div>
      </div>
      <div class="chart-row">
        <div class="chart-wrapper">
          <Line
            :data="vitalSignChartData"
            :options="chartOptions"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue';
import { Line, Bar } from 'vue-chartjs';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement,
  Title,
  Tooltip,
  Legend
} from 'chart.js';
import { healthDataApi, exerciseApi, vitalSignApi } from '../services/api';
import type { HealthData, ExerciseRecord, VitalSign } from '../types';

ChartJS.register(
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement,
  Title,
  Tooltip,
  Legend
);

const loading = ref(true);
const healthData = ref<HealthData[]>([]);
const exercises = ref<ExerciseRecord[]>([]);
const vitalSigns = ref<VitalSign[]>([]);

const chartOptions = {
  responsive: true,
  maintainAspectRatio: false,
  plugins: {
    legend: {
      position: 'top' as const
    }
  }
};

const weightChartData = computed(() => {
  const sorted = [...healthData.value].sort((a, b) =>
    new Date(a.recordDate).getTime() - new Date(b.recordDate).getTime()
  );
  return {
    labels: sorted.map(d => d.recordDate),
    datasets: [
      {
        label: '体重 (kg)',
        data: sorted.map(d => d.weight),
        borderColor: 'rgb(75, 192, 192)',
        backgroundColor: 'rgba(75, 192, 192, 0.2)',
        tension: 0.1
      },
      {
        label: 'BMI',
        data: sorted.map(d => d.bmi),
        borderColor: 'rgb(255, 99, 132)',
        backgroundColor: 'rgba(255, 99, 132, 0.2)',
        tension: 0.1,
        yAxisID: 'y1'
      }
    ]
  };
});

const exerciseChartData = computed(() => {
  const exerciseTypes = [...new Set(exercises.value.map(e => e.exerciseType))];
  const typeCounts = exerciseTypes.map(type => ({
    type,
    count: exercises.value.filter(e => e.exerciseType === type).length
  }));
  
  return {
    labels: typeCounts.map(t => t.type),
    datasets: [
      {
        label: '运动次数',
        data: typeCounts.map(t => t.count),
        backgroundColor: [
          'rgba(255, 99, 132, 0.6)',
          'rgba(54, 162, 235, 0.6)',
          'rgba(255, 206, 86, 0.6)',
          'rgba(75, 192, 192, 0.6)',
          'rgba(153, 102, 255, 0.6)'
        ]
      }
    ]
  };
});

const vitalSignChartData = computed(() => {
  const sorted = [...vitalSigns.value].sort((a, b) =>
    new Date(a.recordDate).getTime() - new Date(b.recordDate).getTime()
  );
  return {
    labels: sorted.map(v => new Date(v.recordDate).toLocaleDateString()),
    datasets: [
      {
        label: '心率 (bpm)',
        data: sorted.map(v => v.heartRate).filter(v => v != null),
        borderColor: 'rgb(255, 99, 132)',
        backgroundColor: 'rgba(255, 99, 132, 0.2)',
        tension: 0.1
      },
      {
        label: '收缩压 (mmHg)',
        data: sorted.map(v => v.bloodPressureSystolic).filter(v => v != null),
        borderColor: 'rgb(54, 162, 235)',
        backgroundColor: 'rgba(54, 162, 235, 0.2)',
        tension: 0.1
      }
    ]
  };
});

onMounted(async () => {
  try {
    const [healthRes, exerciseRes, vitalRes] = await Promise.all([
      healthDataApi.getAll(),
      exerciseApi.getAll(),
      vitalSignApi.getAll()
    ]);
    healthData.value = healthRes.data;
    exercises.value = exerciseRes.data;
    vitalSigns.value = vitalRes.data;
  } catch (error) {
    console.error('加载数据失败', error);
  } finally {
    loading.value = false;
  }
});
</script>

<style scoped>
.visualization-page {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.visualization-page h1 {
  margin-bottom: 30px;
  color: #333;
}

.loading {
  text-align: center;
  padding: 40px;
  font-size: 18px;
  color: #666;
}

.charts-container {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.chart-row {
  display: flex;
  gap: 20px;
}

.chart-wrapper {
  flex: 1;
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  height: 400px;
}
</style>

