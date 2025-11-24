<template>
  <div class="chart-card">
    <h3>{{ title }}</h3>
    <div class="chart-container">
      <canvas ref="chartCanvas"></canvas>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, watch } from 'vue';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement,
  ArcElement,
  Title,
  Tooltip,
  Legend,
  Filler
} from 'chart.js';
import { Line, Bar, Pie } from 'vue-chartjs';

ChartJS.register(
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement,
  ArcElement,
  Title,
  Tooltip,
  Legend,
  Filler
);

interface Props {
  title: string;
  type: 'line' | 'bar' | 'pie';
  data: any;
  options?: any;
}

const props = defineProps<Props>();
const chartCanvas = ref<HTMLCanvasElement | null>(null);

onMounted(() => {
  // Chart will be rendered by vue-chartjs component
});
</script>

<style scoped>
.chart-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
}

.chart-card h3 {
  margin-bottom: 15px;
  color: #333;
}

.chart-container {
  position: relative;
  height: 300px;
}
</style>

