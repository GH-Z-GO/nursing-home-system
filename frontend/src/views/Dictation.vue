<template>
  <div class="dictation-page">
    <el-card class="dictation-card" v-loading="loading">
      <template #header>
        <div class="card-header">
          <span>🎧 单词听写</span>
          <div class="header-actions">
            <el-select v-model="difficulty" style="width: 120px">
              <el-option label="全部" :value="0" />
              <el-option label="简单" :value="1" />
              <el-option label="中等" :value="2" />
              <el-option label="困难" :value="3" />
            </el-select>
          </div>
        </div>
      </template>

      <div v-if="currentWord" class="dictation-content">
        <!-- 播放按钮 -->
        <div class="play-section">
          <el-button 
            type="primary" 
            size="large" 
            circle
            @click="playAudio"
            :loading="audioLoading"
          >
            <el-icon size="32"><VideoPlay /></el-icon>
          </el-button>
          <p class="play-hint">点击播放发音</p>
        </div>

        <!-- 输入区域 -->
        <div class="input-section">
          <el-input
            v-model="userInput"
            placeholder="请输入听到的单词"
            size="large"
            @keyup.enter="checkAnswer"
            :disabled="answered"
            class="word-input"
          />
        </div>

        <!-- 结果显示 -->
        <div v-if="answered" class="result-section" :class="resultClass">
          <div class="result-header">
            <el-icon v-if="isCorrect" size="48" color="#67C23A"><CircleCheck /></el-icon>
            <el-icon v-else size="48" color="#F56C6C"><CircleClose /></el-icon>
            <span class="result-text">{{ isCorrect ? '回答正确！' : '回答错误' }}</span>
          </div>
          
          <div class="result-detail">
            <p><strong>正确答案：</strong>{{ currentWord.word }}</p>
            <p><strong>你的答案：</strong>{{ userInput }}</p>
            <p><strong>释义：</strong>{{ currentWord.translation }}</p>
          </div>

          <div class="pronunciation-btns">
            <el-button @click="playAudio('uk')">
              🔊 英式发音
            </el-button>
            <el-button @click="playAudio('us')">
              🔊 美式发音
            </el-button>
          </div>
        </div>

        <!-- 操作按钮 -->
        <div class="action-section">
          <el-button 
            v-if="!answered" 
            type="primary" 
            size="large"
            @click="checkAnswer"
          >
            确认
          </el-button>
          <el-button 
            v-else 
            type="primary" 
            size="large"
            @click="nextWord"
          >
            下一个
            <el-icon><ArrowRight /></el-icon>
          </el-button>
          <el-button size="large" @click="skipWord">
            跳过
          </el-button>
        </div>
      </div>

      <!-- 空状态 -->
      <el-empty v-else description="暂无待听写单词">
        <el-button type="primary" @click="loadWords">
          重新加载
        </el-button>
      </el-empty>
    </el-card>

    <!-- 听写统计 -->
    <el-row :gutter="20" class="stats-section">
      <el-col :span="8">
        <el-card>
          <div class="stat-item">
            <span class="stat-value">{{ totalCount }}</span>
            <span class="stat-label">总题数</span>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <div class="stat-item">
            <span class="stat-value correct">{{ correctCount }}</span>
            <span class="stat-label">正确</span>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <div class="stat-item">
            <span class="stat-value">{{ accuracyPercent }}%</span>
            <span class="stat-label">正确率</span>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { wordApi } from '../api/modules'

const userId = 1
const loading = ref(false)
const audioLoading = ref(false)
const difficulty = ref(0)
const wordList = ref([])
const currentIndex = ref(0)
const currentWord = ref(null)
const userInput = ref('')
const answered = ref(false)
const isCorrect = ref(false)

// 统计
const totalCount = ref(0)
const correctCount = ref(0)

const resultClass = computed(() => {
  return isCorrect.value ? 'result-correct' : 'result-wrong'
})

const accuracyPercent = computed(() => {
  if (totalCount.value === 0) return 0
  return Math.round(correctCount.value / totalCount.value * 100)
})

const loadWords = async () => {
  loading.value = true
  try {
    const words = await wordApi.getList({ category: 'cet4', limit: 20 })
    wordList.value = words || []
    if (wordList.value.length > 0) {
      currentIndex.value = 0
      currentWord.value = wordList.value[0]
      userInput.value = ''
      answered.value = false
    }
  } catch (error) {
    console.error('加载单词失败:', error)
  } finally {
    loading.value = false
  }
}

const playAudio = async (type = 'uk') => {
  if (!currentWord.value) return
  
  audioLoading.value = true
  try {
    const baseUrl = type === 'uk' 
      ? 'https://dict.youdao.com/dictvoice?type=1&audio='
      : 'https://dict.youdao.com/dictvoice?type=2&audio='
    
    const audio = new Audio(baseUrl + encodeURIComponent(currentWord.value.word))
    audio.play()
  } catch (error) {
    ElMessage.error('播放失败')
  } finally {
    audioLoading.value = false
  }
}

const checkAnswer = () => {
  if (!userInput.value.trim()) {
    ElMessage.warning('请输入单词')
    return
  }
  
  answered.value = true
  totalCount.value++
  
  const userAnswer = userInput.value.trim().toLowerCase()
  const correctAnswer = currentWord.value.word.toLowerCase()
  
  isCorrect.value = userAnswer === correctAnswer
  
  if (isCorrect.value) {
    correctCount.value++
  } else {
    ElMessage.error('回答错误，请加强记忆')
  }
}

const nextWord = () => {
  if (currentIndex.value < wordList.value.length - 1) {
    currentIndex.value++
    currentWord.value = wordList.value[currentIndex.value]
    userInput.value = ''
    answered.value = false
  } else {
    ElMessage.success('本轮听写完成！')
    loadWords()
  }
}

const skipWord = () => {
  if (currentIndex.value < wordList.value.length - 1) {
    nextWord()
  } else {
    ElMessage.info('没有更多单词了')
  }
}

onMounted(() => {
  loadWords()
  // 自动播放第一个单词
  setTimeout(() => playAudio(), 500)
})
</script>

<style scoped>
.dictation-page {
  max-width: 600px;
  margin: 0 auto;
}

.dictation-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.dictation-content {
  padding: 30px;
  text-align: center;
}

.play-section {
  margin-bottom: 30px;
}

.play-hint {
  color: #909399;
  margin-top: 15px;
}

.input-section {
  margin-bottom: 25px;
}

.word-input {
  max-width: 400px;
  margin: 0 auto;
}

.word-input :deep(.el-input__inner) {
  text-align: center;
  font-size: 20px;
  letter-spacing: 2px;
}

.result-section {
  padding: 25px;
  border-radius: 12px;
  margin-bottom: 25px;
  text-align: left;
}

.result-correct {
  background: #f0f9eb;
  border: 1px solid #67C23A;
}

.result-wrong {
  background: #fef0f0;
  border: 1px solid #F56C6C;
}

.result-header {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 20px;
}

.result-text {
  font-size: 20px;
  font-weight: bold;
}

.result-detail {
  margin-bottom: 20px;
}

.result-detail p {
  margin: 10px 0;
  font-size: 15px;
}

.pronunciation-btns {
  display: flex;
  gap: 15px;
  justify-content: center;
}

.action-section {
  display: flex;
  gap: 15px;
  justify-content: center;
}

.stats-section {
  margin-top: 20px;
}

.stat-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 15px;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
}

.stat-value.correct {
  color: #67C23A;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 5px;
}
</style>
