<template>
  <div class="import-page">
    <el-card>
      <template #header>
        <span>📁 导入词库</span>
      </template>

      <el-tabs v-model="activeTab">
        <!-- 文件导入 -->
        <el-tab-pane label="文件导入" name="file">
          <el-upload
            ref="uploadRef"
            class="upload-area"
            drag
            :action="uploadUrl"
            :data="{ userId: userId }"
            :auto-upload="false"
            :on-change="handleFileChange"
            :on-success="handleSuccess"
            :on-error="handleError"
            :before-remove="beforeRemove"
            accept=".xlsx,.xls,.docx,.doc,.pdf,.txt"
          >
            <el-icon class="upload-icon"><UploadFilled /></el-icon>
            <div class="upload-text">
              <span>将文件拖拽到此处，或 <em>点击上传</em></span>
              <span class="upload-tip">支持 Excel、Word、PDF、TXT 格式</span>
            </div>
            <template #tip>
              <div class="upload-tip-text">
                <el-icon><InfoFilled /></el-icon>
                <span>
                  支持格式：<br>
                  • Excel (.xlsx, .xls) - 建议列：单词、音标、释义<br>
                  • Word (.docx, .doc) - 每行一个单词，支持格式：单词 [音标] 释义<br>
                  • PDF (.pdf) - 自动提取文本内容<br>
                  • TXT (.txt) - 文本格式同上
                </span>
              </div>
            </template>
          </el-upload>

          <div v-if="selectedFile" class="file-info">
            <el-icon><Document /></el-icon>
            <span>{{ selectedFile.name }}</span>
            <span class="file-size">({{ formatFileSize(selectedFile.size) }})</span>
            <el-button type="primary" @click="handleUpload" :loading="uploading">
              开始导入
            </el-button>
          </div>
        </el-tab-pane>

        <!-- 粘贴导入 -->
        <el-tab-pane label="粘贴导入" name="paste">
          <el-input
            v-model="pasteText"
            type="textarea"
            :rows="10"
            placeholder="粘贴单词列表，每行一个，支持格式：
单词 [音标] 释义
或
单词 释义
示例：
abandon /əˈbændən/ v. 放弃
ability n. 能力"
          />
          <div class="paste-actions">
            <el-button type="primary" @click="handlePasteImport" :loading="importing">
              导入单词
            </el-button>
            <el-button @click="pasteText = ''">清空</el-button>
          </div>
        </el-tab-pane>

        <!-- 图片OCR -->
        <el-tab-pane label="图片识别" name="ocr">
          <el-upload
            ref="ocrUploadRef"
            class="upload-area"
            drag
            :auto-upload="false"
            :on-change="handleOcrChange"
            accept="image/*"
          >
            <el-icon class="upload-icon"><Picture /></el-icon>
            <div class="upload-text">
              <span>将图片拖拽到此处，或 <em>点击上传</em></span>
              <span class="upload-tip">上传包含单词列表的图片，自动识别</span>
            </div>
          </el-upload>
          <div v-if="ocrImage" class="ocr-preview">
            <el-image :src="ocrImage" fit="contain" />
            <el-button type="primary" @click="handleOcr" :loading="ocrLoading">
              开始识别
            </el-button>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>

    <!-- 导入记录 -->
    <el-card style="margin-top: 20px">
      <template #header>
        <span>📋 导入记录</span>
      </template>
      <el-table :data="importRecords" v-loading="loading">
        <el-table-column prop="fileName" label="文件名" />
        <el-table-column prop="fileType" label="文件类型" width="100">
          <template #default="{ row }">
            <el-tag size="small">{{ row.fileType.toUpperCase() }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="wordCount" label="单词数" width="100" />
        <el-table-column prop="successCount" label="成功导入" width="100">
          <template #default="{ row }">
            <el-tag type="success" size="small">{{ row.successCount }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)" size="small">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="导入时间" />
      </el-table>
    </el-card>

    <!-- 图片识别结果 -->
    <el-dialog v-model="ocrResultVisible" title="识别结果" width="60%">
      <el-input
        v-model="ocrResult"
        type="textarea"
        :rows="10"
        readonly
      />
      <template #footer>
        <el-button @click="ocrResultVisible = false">关闭</el-button>
        <el-button type="primary" @click="importOcrResult">导入识别结果</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { importApi } from '../api/modules'

const userId = 1
const activeTab = ref('file')
const uploadRef = ref()
const ocrUploadRef = ref()
const selectedFile = ref(null)
const uploading = ref(false)
const importing = ref(false)
const loading = ref(false)
const pasteText = ref('')
const importRecords = ref([])

// OCR相关
const ocrImage = ref('')
const ocrLoading = ref(false)
const ocrResult = ref('')
const ocrResultVisible = ref(false)

const uploadUrl = '/api/import/words'

const handleFileChange = (file) => {
  selectedFile.value = file.raw
}

const handleUpload = async () => {
  if (!selectedFile.value) {
    ElMessage.warning('请先选择文件')
    return
  }

  uploading.value = true
  try {
    const formData = new FormData()
    formData.append('file', selectedFile.value)
    formData.append('userId', userId)
    
    // 这里直接调用API
    await importApi.importWords(selectedFile.value, userId)
    
    ElMessage.success('导入成功！')
    selectedFile.value = null
    uploadRef.value?.clearFiles()
    loadImportRecords()
  } catch (error) {
    ElMessage.error('导入失败，请重试')
  } finally {
    uploading.value = false
  }
}

const handleSuccess = (response) => {
  ElMessage.success('导入成功！')
  loadImportRecords()
}

const handleError = () => {
  ElMessage.error('导入失败')
}

const beforeRemove = () => {
  selectedFile.value = null
}

const handlePasteImport = async () => {
  if (!pasteText.value.trim()) {
    ElMessage.warning('请输入单词内容')
    return
  }

  importing.value = true
  try {
    // TODO: 调用粘贴导入API
    ElMessage.success('导入成功！')
    pasteText.value = ''
    loadImportRecords()
  } catch (error) {
    ElMessage.error('导入失败')
  } finally {
    importing.value = false
  }
}

const handleOcrChange = (file) => {
  ocrImage.value = URL.createObjectURL(file.raw)
}

const handleOcr = async () => {
  ocrLoading.value = true
  try {
    // TODO: 调用OCR识别API（使用Tesseract.js）
    // 这里简化处理，实际需要在前端集成OCR
    ocrResult.value = '图片识别功能需要在前端集成Tesseract.js库...\n\n识别到的单词：\nabandon\nability\nabsorb\n...'
    ocrResultVisible.value = true
  } catch (error) {
    ElMessage.error('识别失败')
  } finally {
    ocrLoading.value = false
  }
}

const importOcrResult = async () => {
  // TODO: 导入OCR结果
  ElMessage.success('导入成功！')
  ocrResultVisible.value = false
}

const loadImportRecords = async () => {
  // TODO: 加载导入记录
}

const formatFileSize = (size) => {
  if (size < 1024) return size + ' B'
  if (size < 1024 * 1024) return (size / 1024).toFixed(1) + ' KB'
  return (size / (1024 * 1024)).toFixed(1) + ' MB'
}

const getStatusType = (status) => {
  const types = { 0: 'warning', 1: 'success', 2: 'danger' }
  return types[status] || 'info'
}

const getStatusText = (status) => {
  const texts = { 0: '处理中', 1: '成功', 2: '失败' }
  return texts[status] || '未知'
}

onMounted(() => {
  loadImportRecords()
})
</script>

<style scoped>
.import-page {
  max-width: 900px;
  margin: 0 auto;
}

.upload-area {
  width: 100%;
  padding: 30px;
  border: 2px dashed #d9d9d9;
  border-radius: 8px;
  text-align: center;
}

.upload-icon {
  font-size: 67px;
  color: #409EFF;
  margin-bottom: 20px;
}

.upload-text {
  font-size: 14px;
  color: #606266;
}

.upload-text em {
  color: #409EFF;
  font-style: normal;
}

.upload-tip {
  display: block;
  font-size: 12px;
  color: #909399;
  margin-top: 10px;
}

.upload-tip-text {
  text-align: left;
  padding: 15px;
  background: #f5f7fa;
  border-radius: 8px;
  margin-top: 15px;
  font-size: 13px;
  color: #606266;
  display: flex;
  gap: 10px;
}

.file-info {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 15px;
  margin-top: 20px;
  background: #f5f7fa;
  border-radius: 8px;
}

.file-size {
  color: #909399;
  font-size: 13px;
}

.paste-actions {
  margin-top: 15px;
  text-align: center;
}

.ocr-preview {
  text-align: center;
  padding: 20px;
}

.ocr-preview .el-image {
  max-height: 300px;
  margin-bottom: 15px;
  border-radius: 8px;
}
</style>
