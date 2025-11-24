export interface HealthData {
  id?: number;
  weight: number;
  height: number;
  bmi?: number;
  age: number;
  recordDate: string;
}

export interface VitalSign {
  id?: number;
  heartRate?: number;
  bloodPressureSystolic?: number;
  bloodPressureDiastolic?: number;
  bloodSugar?: number;
  recordDate: string;
}

export interface ExerciseRecord {
  id?: number;
  exerciseType: string;
  durationMinutes: number;
  intensity: string;
  caloriesBurned?: number;
  recordDate: string;
}

export interface TrainingPlan {
  id?: number;
  planName: string;
  planType: string;
  content: string;
  createdDate: string;
  aiGenerated?: boolean;
}

export interface AICoachRequest {
  message: string;
  context?: string;
}

export interface AICoachResponse {
  response: string;
  planType?: string;
  planContent?: string;
}

export interface DashboardData {
  latestHealthData?: HealthData;
  recentExercises: ExerciseRecord[];
  recentVitalSigns: VitalSign[];
  recentPlans: TrainingPlan[];
}

export interface ExerciseSummary {
  totalCaloriesBurned: number;
  totalDurationMinutes: number;
  startDate: string;
}

