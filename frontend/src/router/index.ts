import { createRouter, createWebHistory } from 'vue-router'
import Dashboard from '../views/Dashboard.vue'
import HealthData from '../views/HealthData.vue'
import Exercise from '../views/Exercise.vue'
import AICoach from '../views/AICoach.vue'
import Visualization from '../views/Visualization.vue'

const routes = [
  {
    path: '/',
    name: 'Dashboard',
    component: Dashboard
  },
  {
    path: '/health-data',
    name: 'HealthData',
    component: HealthData
  },
  {
    path: '/exercise',
    name: 'Exercise',
    component: Exercise
  },
  {
    path: '/ai-coach',
    name: 'AICoach',
    component: AICoach
  },
  {
    path: '/visualization',
    name: 'Visualization',
    component: Visualization
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router

