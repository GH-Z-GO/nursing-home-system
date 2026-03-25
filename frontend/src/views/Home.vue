<template>
  <div class="home-page">
    <!-- 欢迎区域 -->
    <el-row :gutter="20" class="welcome-section">
      <el-col :span="24">
        <el-card class="welcome-card">
          <div class="welcome-content">
            <h1>🎓 欢迎使用 CET-4 背单词</h1>
            (ZGH Private exclusive website~) 哈哈！
            <p>你的英语四级备考助手，科学记忆，高效学习</p>
            <div class="quick-actions">
              <el-button type="primary" size="large" @click="$router.push('/study')">
                <el-icon><EditPen /></el-icon>
                开始背单词
              </el-button>
              <el-button size="large" @click="$router.push('/dictation')">
                <el-icon><Headset /></el-icon>
                单词听写
              </el-button>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-section">
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon blue">
            <el-icon><Collection /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.totalWords || 0 }}</div>
            <div class="stat-label">总词汇量</div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon green">
            <el-icon><CircleCheck /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.masteredWords || 0 }}</div>
            <div class="stat-label">已掌握</div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon orange">
            <el-icon><Timer /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.reviewWords || 0 }}</div>
            <div class="stat-label">待复习</div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon purple">
            <el-icon><Calendar /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ consecutiveDays }}</div>
            <div class="stat-label">连续打卡(天)</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 今日任务和快捷入口 -->
    <el-row :gutter="20" class="main-section">
      <el-col :xs="24" :md="16">
        <el-card class="today-task">
          <template #header>
            <div class="card-header">
              <span>📋 今日学习任务</span>
              <el-tag :type="todayCompleted ? 'success' : 'warning'">
                {{ todayCompleted ? '已完成' : '进行中' }}
              </el-tag>
            </div>
          </template>
          <div class="task-content">
            <div class="task-progress">
              <el-progress 
                :percentage="progressPercent" 
                :status="todayCompleted ? 'success' : ''"
                :stroke-width="20"
              />
              <p class="progress-text">
                今日已学 <strong>{{ todayStudyCount }}</strong> / {{ dailyGoal }} 个单词
              </p>
            </div>
            <div class="task-actions">
              <el-button type="primary" @click="$router.push('/study')">
                继续学习
              </el-button>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="24" :md="8">
        <el-card class="quick-links">
          <template #header>
            <span>⚡ 快捷入口</span>
          </template>
          <div class="link-list">
            <div class="link-item" @click="$router.push('/study')">
              <el-icon><EditPen /></el-icon>
              <span>背单词</span>
            </div>
            <div class="link-item" @click="$router.push('/notebook')">
              <el-icon><Notebook /></el-icon>
              <span>生词本</span>
            </div>
            <div class="link-item" @click="$router.push('/dictation')">
              <el-icon><Headset /></el-icon>
              <span>听写练习</span>
            </div>
            <div class="link-item" @click="$router.push('/import')">
              <el-icon><Upload /></el-icon>
              <span>导入词库</span>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 核心词汇预览 -->
    <el-row class="core-words-section">
      <el-col :span="24">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>🔥 核心高频词汇</span>
              <el-button text @click="$router.push('/study')">查看更多</el-button>
            </div>
          </template>
          <div class="word-tags">
            <el-tag 
              v-for="word in coreWords" 
              :key="word.id"
              class="word-tag"
              effect="plain"
              size="large"
              @click="showWordDetail(word)"
            >
              {{ word.word }}
            </el-tag>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { studyApi, wordApi, checkinApi } from '../api/modules'

const userId = 1 // 默认用户ID
const stats = ref({})
const consecutiveDays = ref(0)
const todayStudyCount = ref(0)
const dailyGoal = ref(20)
const coreWords = ref([])

const progressPercent = computed(() => {
  return Math.min(100, Math.round((todayStudyCount.value / dailyGoal.value) * 100))
})

const todayCompleted = computed(() => {
  return todayStudyCount.value >= dailyGoal.value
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
    const todayData = await checkinApi.getToday(userId)
    if (todayData) {
      todayStudyCount.value = todayData.studyCount || 0
    }
    
    // 加载核心词汇
    const words = await wordApi.getCoreWords(15)
    coreWords.value = words || []
  } catch (error) {
    console.error('加载数据失败:', error)
  }
}

const showWordDetail = (word) => {
  // 显示单词详情弹窗
  console.log('查看单词:', word)
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.home-page {
  padding-bottom: 20px;
}

.welcome-section {
  margin-bottom: 20px;
}

.welcome-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.welcome-content {
  text-align: center;
  padding: 30px 0;
}

.welcome-content h1 {
  font-size: 32px;
  margin-bottom: 10px;
}

.welcome-content p {
  font-size: 16px;
  opacity: 0.9;
  margin-bottom: 25px;
}

.quick-actions {
  display: flex;
  gap: 15px;
  justify-content: center;
}

.stats-section {
  margin-bottom: 20px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 10px;
  margin-bottom: 15px;
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  margin-right: 15px;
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

.stat-icon.purple {
  background: #f5f0ff;
  color: #9254de;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 4px;
}

.main-section {
  margin-bottom: 20px;
}

.today-task {
  height: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
}

.task-content {
  padding: 20px 0;
}

.task-progress {
  margin-bottom: 20px;
}

.progress-text {
  text-align: center;
  margin-top: 15px;
  color: #606266;
}

.task-actions {
  text-align: center;
}

.quick-links {
  height: 100%;
}

.link-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.link-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 12px 15px;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s;
}

.link-item:hover {
  background: #f5f7fa;
  color: #409EFF;
}

.link-item .el-icon {
  font-size: 20px;
}

.core-words-section {
  margin-top: 20px;
}

.word-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  padding: 10px 0;
}

.word-tag {
  cursor: pointer;
  transition: all 0.3s;
}

.word-tag:hover {
  transform: scale(1.05);
}
</style>
