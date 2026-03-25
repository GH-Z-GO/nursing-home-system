<template>
  <div class="study-page">
    <el-row :gutter="20">
      <!-- 学习卡片 -->
      <el-col :span="24">
        <el-card class="study-card" v-loading="loading">
          <div v-if="currentWord" class="word-card">
            <!-- 单词头部 -->
            <div class="word-header">
              <div class="word-title">
                <h1>{{ currentWord.word }}</h1>
                <div class="word-tags">
                  <el-tag v-if="currentWord.isCore" type="danger" size="small">核心</el-tag>
                  <el-tag v-if="currentWord.frequency > 30" type="warning" size="small">高频</el-tag>
                </div>
              </div>
              <div class="word-actions">
                <el-button circle @click="addToNotebook">
                  <el-icon><Star /></el-icon>
                </el-button>
              </div>
            </div>

            <!-- 音标和发音 -->
            <div class="pronunciation">
              <div class="phonetic-item">
                <span class="phonetic-label">英</span>
                <span class="phonetic">{{ currentWord.phoneticUk || '暂无' }}</span>
                <el-button 
                  circle 
                  size="small" 
                  @click="playAudio('uk')"
                  :loading="audioLoading"
                >
                  <el-icon><VideoPlay /></el-icon>
                </el-button>
              </div>
              <div class="phonetic-item">
                <span class="phonetic-label">美</span>
                <span class="phonetic">{{ currentWord.phoneticUs || '暂无' }}</span>
                <el-button 
                  circle 
                  size="small" 
                  @click="playAudio('us')"
                  :loading="audioLoading"
                >
                  <el-icon><VideoPlay /></el-icon>
                </el-button>
              </div>
            </div>

            <!-- 释义 -->
            <div class="translation-section">
              <h3>释义</h3>
              <p class="translation">{{ currentWord.translation }}</p>
              <p v-if="currentWord.definition" class="definition">
                {{ currentWord.definition }}
              </p>
            </div>

            <!-- 真题例句 -->
            <div v-if="examples.length > 0" class="examples-section">
              <h3>📚 真题例句</h3>
              <div 
                v-for="(example, index) in examples" 
                :key="index"
                class="example-item"
              >
                <p class="example-en">{{ example.exampleEn }}</p>
                <p class="example-cn">{{ example.exampleCn }}</p>
                <el-tag v-if="example.source" size="small" type="info">
                  {{ example.source }}
                </el-tag>
              </div>
            </div>

            <!-- 学习控制 -->
            <div class="study-controls">
              <el-button 
                type="danger" 
                size="large"
                @click="handleWrong"
              >
                <el-icon><CircleClose /></el-icon>
                不认识
              </el-button>
              <el-button 
                type="success" 
                size="large"
                @click="handleCorrect"
              >
                <el-icon><CircleCheck /></el-icon>
                认识
              </el-button>
              <el-button 
                type="primary" 
                size="large"
                @click="nextWord"
              >
                下一个
                <el-icon><ArrowRight /></el-icon>
              </el-button>
            </div>
          </div>

          <!-- 空状态 -->
          <el-empty v-else description="暂无单词，请先导入词库">
            <el-button type="primary" @click="$router.push('/import')">
              导入单词
            </el-button>
          </el-empty>
        </el-card>
      </el-col>
    </el-row>

    <!-- 学习进度 -->
    <el-row class="progress-section">
      <el-col :span="24">
        <el-card>
          <div class="progress-info">
            <span>今日进度: {{ todayCount }} / {{ dailyGoal }}</span>
            <el-progress 
              :percentage="progressPercent" 
              :stroke-width="10"
              style="width: 200px"
            />
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { wordApi, studyApi, notebookApi } from '../api/modules'

const userId = 1
const loading = ref(false)
const audioLoading = ref(false)
const currentWord = ref(null)
const examples = ref([])
const wordList = ref([])
const currentIndex = ref(0)
const todayCount = ref(0)
const dailyGoal = ref(20)
const studyRecordId = ref(null)

const progressPercent = computed(() => {
  return Math.min(100, Math.round((todayCount.value / dailyGoal.value) * 100))
})

// 加载单词列表
const loadWords = async () => {
  loading.value = true
  try {
    const words = await wordApi.getList({ category: 'cet4', limit: 20 })
    wordList.value = words || []
    if (wordList.value.length > 0) {
      await showWord(0)
    }
  } catch (error) {
    console.error('加载单词失败:', error)
  } finally {
    loading.value = false
  }
}

// 显示指定单词
const showWord = async (index) => {
  currentIndex.value = index
  currentWord.value = wordList.value[index]
  examples.value = []
  
  if (currentWord.value) {
    try {
      // 加载单词详情（含例句）
      const detail = await wordApi.getDetail(currentWord.value.id)
      if (detail && detail.examples) {
        examples.value = detail.examples
      }
      
      // 开始学习记录
      const record = await studyApi.startLearning(userId, currentWord.value.id)
      studyRecordId.value = record?.id
    } catch (error) {
      console.error('加载单词详情失败:', error)
    }
  }
}

// 播放发音
const playAudio = async (type) => {
  if (!currentWord.value) return
  
  audioLoading.value = true
  try {
    const baseUrl = type === 'uk' 
      ? 'https://dict.youdao.com/dictvoice?type=1&audio='
      : 'https://dict.youdao.com/dictvoice?type=2&audio='
    
    const audio = new Audio(baseUrl + encodeURIComponent(currentWord.value.word))
    await audio.play()
  } catch (error) {
    ElMessage.error('播放失败，请重试')
  } finally {
    audioLoading.value = false
  }
}

// 答对
const handleCorrect = async () => {
  if (studyRecordId.value) {
    await studyApi.markCorrect(studyRecordId.value)
    todayCount.value++
    ElMessage.success('回答正确！')
  }
  nextWord()
}

// 答错
const handleWrong = async () => {
  if (studyRecordId.value) {
    await studyApi.markWrong(studyRecordId.value)
    ElMessage.info('已加入复习队列')
  }
  nextWord()
}

// 下一个单词
const nextWord = () => {
  if (currentIndex.value < wordList.value.length - 1) {
    showWord(currentIndex.value + 1)
  } else {
    // 列表学完，重新加载
    ElMessage.success('本组单词学习完成！')
    loadWords()
  }
}

// 添加到生词本
const addToNotebook = async () => {
  if (!currentWord.value) return
  
  try {
    await notebookApi.add(userId, currentWord.value.id)
    ElMessage.success('已添加到生词本')
  } catch (error) {
    ElMessage.error('添加失败，可能已在生词本中')
  }
}

onMounted(() => {
  loadWords()
})
</script>

<style scoped>
.study-page {
  max-width: 800px;
  margin: 0 auto;
}

.study-card {
  margin-bottom: 20px;
}

.word-card {
  padding: 20px;
}

.word-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.word-title {
  display: flex;
  align-items: center;
  gap: 15px;
}

.word-title h1 {
  font-size: 36px;
  margin: 0;
  color: #303133;
}

.word-tags {
  display: flex;
  gap: 8px;
}

.pronunciation {
  display: flex;
  gap: 30px;
  margin-bottom: 25px;
  padding: 15px;
  background: #f5f7fa;
  border-radius: 8px;
}

.phonetic-item {
  display: flex;
  align-items: center;
  gap: 10px;
}

.phonetic-label {
  font-size: 12px;
  color: #909399;
  background: #fff;
  padding: 2px 6px;
  border-radius: 4px;
}

.phonetic {
  font-size: 16px;
  color: #606266;
  font-family: 'Times New Roman', serif;
}

.translation-section {
  margin-bottom: 25px;
}

.translation-section h3 {
  font-size: 16px;
  color: #303133;
  margin-bottom: 10px;
  border-left: 4px solid #409EFF;
  padding-left: 10px;
}

.translation {
  font-size: 18px;
  color: #303133;
  line-height: 1.6;
}

.definition {
  font-size: 14px;
  color: #606266;
  margin-top: 8px;
  font-style: italic;
}

.examples-section {
  margin-bottom: 25px;
}

.examples-section h3 {
  font-size: 16px;
  color: #303133;
  margin-bottom: 15px;
  border-left: 4px solid #67C23A;
  padding-left: 10px;
}

.example-item {
  padding: 15px;
  background: #f0f9eb;
  border-radius: 8px;
  margin-bottom: 10px;
}

.example-en {
  font-size: 15px;
  color: #303133;
  margin-bottom: 8px;
  line-height: 1.5;
}

.example-cn {
  font-size: 14px;
  color: #606266;
  margin-bottom: 8px;
}

.study-controls {
  display: flex;
  justify-content: center;
  gap: 20px;
  padding-top: 20px;
  border-top: 1px solid #e4e7ed;
}

.progress-section {
  margin-top: 20px;
}

.progress-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
