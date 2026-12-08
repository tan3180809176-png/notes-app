<script setup>
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getNote, createNote, updateNote } from '../api/notes'
import { computed } from 'vue'
import MarkdownIt from 'markdown-it'
import DOMPurify from 'dompurify'
const md = new MarkdownIt()
const previewHtml = computed(() => DOMPurify.sanitize(md.render(form.content)))
const props = defineProps({ id: String })

const router = useRouter()
const formRef = ref()
const saving = ref(false)
const form = reactive({ title: '', content: '' })

const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }],
}

onMounted(async () => {
  if (props.id) {
    const note = await getNote(props.id)
    form.title = note.title
    form.content = note.content
  }
})

async function save() {
  await formRef.value.validate() // 校验不通过会在这里停下，并在表单上显示提示
  saving.value = true
  try {
    if (props.id) {
      await updateNote(props.id, form)
    } else {
      await createNote(form)
    }
    ElMessage.success('已保存')
    router.push('/notes')
  } finally {
    saving.value = false
  }
}
</script>

<template>
  <div class="page">
    <h2>{{ id ? '编辑笔记' : '新建笔记' }}</h2>
    <el-form ref="formRef" :model="form" :rules="rules" label-position="top">
      <el-form-item label="标题" prop="title">
        <el-input v-model="form.title" maxlength="200" show-word-limit />
      </el-form-item>
      <el-form-item label="内容（Markdown）" prop="content">
        <el-input v-model="form.content" type="textarea" :rows="16" />
      </el-form-item>
      <el-form-item label="预览">
  <div v-html="previewHtml"></div>
</el-form-item>
<!-- DOMPurify.sanitize 不能省：v-html 会把字符串当 HTML 渲染，不清理的话，笔记里夹带的恶意脚本会在页面上执行（XSS 攻击）。 -->
      <el-button type="primary" :loading="saving" @click="save">保存</el-button>
      <el-button @click="router.push('/notes')">取消</el-button>
    </el-form>
  </div>
</template>

<style scoped>
.page {
  max-width: 800px;
  margin: 0 auto;
}
</style>