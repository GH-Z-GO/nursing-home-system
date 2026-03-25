<template>
  <div class="notebook-page">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>📒 我的生词本</span>
          <el-input
            v-model="searchKeyword"
            placeholder="搜索单词"
            style="width: 200px"
            clearable
          >
            <template #prefix>
              <el-icon><Search /></el-icon>
            </template>
          </el-input>
        </div>
      </template>

      <el-table :data="filteredList" v-loading="loading" stripe>
        <el-table-column prop="word" label="单词" width="150">
          <template #default="{ row }">
            <strong>{{ row.word }}</strong>
          </template>
        </el-table-column>
        
        <el-table-column label="音标" width="200">
          <template #default="{ row }">
            <div v-if="row.phoneticUk" class="phonetic">
              <span>英{{ row.phoneticUk }}</span>
            </div>
            <div v-if="row.phoneticUs" class="phonetic">
              <span>美{{ row.phoneticUs }}</span>
            </div>
          </template>
        </el-table-column>
        
        <el-table-column prop="translation" label="释义" show-overflow-tooltip />
        
        <el-table-column prop="note" label="笔记" width="200">
          <template #default="{ row }">
            <el-input
              v-if="row.editing"
              v-model="row.tempNote"
              size="small"
              @blur="saveNote(row)"
              @keyup.enter="saveNote(row)"
            />
            <span v-else @click="startEdit(row)" class="note-text">
              {{ row.note || '点击添加笔记' }}
            </span>
          </template>
        </el-table-column>
        
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.isMastered ? 'success' : 'warning'" size="small">
              {{ row.isMastered ? '已掌握' : '学习中' }}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button 
              v-if="!row.isMastered"
              type="success" 
              size="small"
              @click="markMastered(row)"
            >
              标记掌握
            </el-button>
            <el-button 
              type="danger" 
              size="small"
              @click="removeWord(row)"
            >
              移除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-empty v-if="!loading && filteredList.length === 0" description="生词本为空" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { notebookApi, wordApi } from '../api/modules'

const userId = 1
const loading = ref(false)
const notebookList = ref([])
const searchKeyword = ref('')

const filteredList = computed(() => {
  if (!searchKeyword.value) return notebookList.value
  return notebookList.value.filter(item => 
    item.word?.toLowerCase().includes(searchKeyword.value.toLowerCase())
  )
})

const loadNotebook = async () => {
  loading.value = true
  try {
    const list = await notebookApi.getList(userId)
    // 补充单词详情
    const enrichedList = await Promise.all(
      (list || []).map(async (item) => {
        try {
          const wordDetail = await wordApi.getDetail(item.wordId)
          return {
            ...item,
            ...wordDetail?.word,
            editing: false,
            tempNote: item.note || ''
          }
        } catch {
          return { ...item, editing: false, tempNote: item.note || '' }
        }
      })
    )
    notebookList.value = enrichedList
  } catch (error) {
    console.error('加载生词本失败:', error)
  } finally {
    loading.value = false
  }
}

const startEdit = (row) => {
  row.editing = true
  row.tempNote = row.note || ''
}

const saveNote = async (row) => {
  row.editing = false
  row.note = row.tempNote
  // TODO: 调用API保存笔记
  ElMessage.success('笔记已保存')
}

const markMastered = async (row) => {
  try {
    await notebookApi.markMastered(row.id)
    row.isMastered = 1
    ElMessage.success('已标记为掌握')
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

const removeWord = async (row) => {
  try {
    await ElMessageBox.confirm('确定从生词本中移除该单词吗？', '提示', {
      type: 'warning'
    })
    await notebookApi.remove(userId, row.wordId)
    notebookList.value = notebookList.value.filter(item => item.id !== row.id)
    ElMessage.success('已移除')
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('移除失败')
    }
  }
}

onMounted(() => {
  loadNotebook()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.phonetic {
  font-size: 13px;
  color: #606266;
  font-family: 'Times New Roman', serif;
}

.note-text {
  color: #909399;
  cursor: pointer;
}

.note-text:hover {
  color: #409EFF;
}
</style>
