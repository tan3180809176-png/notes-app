<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { listNotes, deleteNote } from '../api/notes'

const router = useRouter()
const notes = ref([])
const loading = ref(false)

async function load() {
  loading.value = true
  try {
    notes.value = await listNotes()
  } finally {
    loading.value = false
  }
}

async function remove(note) {
  try {
    await ElMessageBox.confirm(`确定删除「${note.title}」吗？`, '提示', { type: 'warning' })
  } catch {
    return // 点了取消
  }
  await deleteNote(note.id)
  ElMessage.success('已删除')
  await load()
}

onMounted(load)
</script>

<template>
  <div class="page">
    <div class="toolbar">
      <h2>我的笔记</h2>
      <el-button type="primary" @click="router.push('/notes/new')">新建笔记</el-button>
    </div>

    <el-empty v-if="!loading && notes.length === 0" description="还没有笔记，点右上角新建一篇" />

    <el-card v-for="note in notes" :key="note.id" class="note-card" shadow="hover">
      <div class="note-title">{{ note.title }}</div>
      <div class="note-meta">更新于 {{ new Date(note.updatedAt).toLocaleString() }}</div>
      <el-button link type="primary" @click="router.push(`/notes/${note.id}/edit`)">编辑</el-button>
      <el-button link type="danger" @click="remove(note)">删除</el-button>
    </el-card>
  </div>
</template>

<style scoped>
.page {
  max-width: 800px;
  margin: 0 auto;
}
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.note-card {
  margin-bottom: 12px;
}
.note-title {
  font-size: 16px;
  font-weight: 600;
}
.note-meta {
  color: #909399;
  font-size: 12px;
  margin: 4px 0 8px;
}
</style>