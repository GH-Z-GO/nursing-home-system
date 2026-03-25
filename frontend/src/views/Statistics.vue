<template>
  <div class="statistics-page">
    <el-row :gutter="20">
      <!-- 学习概览 -->
      <el-col :span="24">
        <el-card>
          <template #header>
            <span>📊 学习统计概览</span>
          </template>
          <el-row :gutter="20">
            <el-col :span="8">
              <div class="stat-item">
                <div class="stat-icon blue">
                  <el-icon><Document /></el-icon>
                </div>
                <div class="stat-content">
                  <div class="stat-value">{{ stats.totalWords || 0 }}</div>
                  <div class="stat-label">累计学习</div>
                </div>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="stat-item">
                <div class="stat-icon green">
                  <el-icon><CircleCheck /></el-icon>
                </div>
                <div class="stat-content">
                  <div class="stat-value">{{ stats.masteredWords || 0 }}</div>
                  <div class="stat-label">已掌握</div>
                </div>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="stat-item">
                <div class="stat-icon orange">
                  <el-icon><Clock /></el-icon>
                </div>
                <div class="stat-content">
                  <div class="stat-value">{{ consecutiveDays }}</div>
                  <div class="stat-label">连续打卡(天)</div>
                </div>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>

    <!-- 学习进度图表 -->
    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="24">
        <el-card>
          <template #header>
            <span>📈 掌握进度</span>
          </template>
          <div class="progress-chart">
            <div class="progress-bar">
              <div 
                class="progress-fill mastered" 
                :style="{ width: masteredPercent + '%' }"
              ></div>
              <div 
                class="progress-fill learning" 
                :style="{ width: learningPercent + '%' }"
              ></div>
            </div>
            <div class="progress-legend">
              <div class="legend-item">
                <span class="dot mastered"></span>
                <span>已掌握 ({{ stats.masteredWords || 0 }})</span>
              </div>
              <div class="legend-item">
                <span class="dot learning"></span>
                <span>学习中 ({{ stats.learnedWords || 0 }})</span>
              </div>
              <div class="legend-item">
                <span class="dot new"></span>
                <span>新词 ({{ stats.newWords || 0 }})</span>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 打卡日历 -->
    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="24">
        <el-card>
          <template #header>
            <span>📅 {{ currentMonth }} 月打卡记录</span>
          </template>
          <div class="calendar-grid">
            <div class="calendar-header">
              <span v-for="day in weekDays" :key="day">{{ day }}</span>
            </div>
            <div class="calendar-body">
              <div 
                v-for="(day, index) in calendarDays" 
                :key="index"
                class="calendar-day"
                :class="{ 
                  'has-record': day.hasRecord,
                  'completed': day.isCompleted,
                  'empty': !day.date 
                }"
              >
                <span v-if="day.date">{{ day.date }}</span>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 打卡按钮 -->
    <el-row style="margin-top: 20px">
      <el-col :span="24">
        <el-card>
          <div class="checkin-section">
            <div class="checkin-info">
              <h3>今日打卡</h3>
              <p v-if="todayCheckin">
                已学习 {{ todayCheckin.studyCount }} 个单词
                <el-tag v-if="todayCheckin.isCompleted" type="success" size="small">
                  目标达成
                </el-tag>
              </p>
              <p v-else>今日还未打卡</p>
            </div>
            <el-button 
              v-if="!todayCheckin" 
              type="primary" 
              size="large"
              @click="handleCheckin"
              :loading="checkinLoading"
            >
              <el-icon><CircleCheck /></el-icon>
              打卡
            </el-button>
            <el-tag v-else type="success" size="large">
              ✓ 已打卡
            </el-tag>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { studyApi, checkinApi } from '../api/modules'
import dayjs from 'dayjs'

const userId = 1
const stats = ref({})
const consecutiveDays = ref(0)
const todayCheckin = ref(null)
const checkinLoading = ref(false)
const checkinRecords = ref([])

const currentMonth = dayjs().format('YYYY-MM')
const weekDays = ['日', '一', '二', '三', '四', '五', '六']

const masteredPercent = computed(() => {
  const total = stats.value.totalWords || 1
  return Math.round((stats.value.masteredWords || 0) / total * 100)
})

const learningPercent = computed(() => {
  const total = stats.value.totalWords || 1
  return Math.round((stats.value.learnedWords || 0) / total * 100)
})

const calendarDays = computed(() => {
  const days = []
  const startOfMonth = dayjs().startOf('month')
  const endOfMonth = dayjs().endOf('month')
  const startDay = startOfMonth.day()
  
  // 填充空白
  for (let i = 0; i < startDay; i++) {
    days.push({ date: '', hasRecord: false })
  }
  
  // 填充日期
  for (let i = 1; i <= endOfMonth.date(); i++) {
    const dateStr = dayjs().date(i).format('YYYY-MM-DD')
    const record = checkinRecords.value.find(r => r.checkinDate === dateStr)
    days.push({
      date: i,
      hasRecord: !!record,
      isCompleted: record?.isCompleted === 1
    })
  }
  
  return days
})

const loadData = async () => {
  try {
    // 加载学习统计
    const statData = await studyApi.getStatistics(userId)
    stats.value = statData || {}
    
    // 加载连续打卡天数
    const consecutiveData = await checkinApi.getConsecutive(userId)
    consecutiveDays.value = consecutiveData?.consecutiveDays || 0
    
    // 加载今日打卡
    todayCheckin.value = await checkinApi.getToday(userId)
    
    // 加载月打卡记录
    const monthData = await checkinApi.getMonth(userId, dayjs().format('YYYY-MM-DD'))
    checkinRecords.value = monthData || []
  } catch (error) {
    console.error('加载数据失败:', error)
  }
}

const handleCheckin = async () => {
  checkinLoading.value = true
  try {
    await checkinApi.checkin(userId, 1, 5)
    ElMessage.success('打卡成功！')
    await loadData()
  } catch (error) {
    ElMessage.error('打卡失败')
  } finally {
    checkinLoading.value = false
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.stat-item {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 15px;
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
}

.stat-icon.blue {
  background: #ecf5ff;
  color: #409EFF;
}

.stat-icon.green {
  background: #f0f9eb;
  color: #67C23A;
}

.stat-icon.orange {
  background: #fdf6ec;
  color: #E6A23C;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
}

.stat-label {
  font-size: 14px;
  color: #909399;
}

.progress-chart {
  padding: 20px 0;
}

.progress-bar {
  height: 30px;
  background: #f0f9eb;
  border-radius: 15px;
  overflow: hidden;
  display: flex;
}

.progress-fill {
  height: 100%;
  transition: width 0.5s ease;
}

.progress-fill.mastered {
  background: linear-gradient(90deg, #67C23A, #85ce61);
}

.progress-fill.learning {
  background: linear-gradient(90deg, #E6A23C, #ebb563);
}

.progress-legend {
  display: flex;
  justify-content: center;
  gap: 30px;
  margin-top: 15px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #606266;
}

.dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
}

.dot.mastered {
  background: #67C23A;
}

.dot.learning {
  background: #E6A23C;
}

.dot.new {
  background: #f0f9eb;
  border: 1px solid #dcdfe6;
}

.calendar-grid {
  padding: 10px 0;
}

.calendar-header {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  text-align: center;
  margin-bottom: 10px;
  color: #606266;
  font-weight: bold;
}

.calendar-body {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  gap: 5px;
}

.calendar-day {
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 8px;
  font-size: 14px;
  color: #606266;
}

.calendar-day.empty {
  background: transparent;
}

.calendar-day.has-record {
  background: #ecf5ff;
  color: #409EFF;
}

.calendar-day.completed {
  background: #f0f9eb;
  color: #67C23A;
  font-weight: bold;
}

.checkin-section {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
}

.checkin-info h3 {
  margin: 0 0 10px 0;
}

.checkin-info p {
  margin: 0;
  color: #606266;
}
</style>
