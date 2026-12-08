import http from './http'

export const listNotes = () => http.get('/api/notes').then((res) => res.data)
export const getNote = (id) => http.get(`/api/notes/${id}`).then((res) => res.data)
export const createNote = (data) => http.post('/api/notes', data).then((res) => res.data)
export const updateNote = (id, data) => http.put(`/api/notes/${id}`, data).then((res) => res.data)
export const deleteNote = (id) => http.delete(`/api/notes/${id}`)
    /*/*
    这段代码封装了笔记的 HTTP API 操作：

    第 1 行：导入配置好的 Axios 实例，用于发送请求。
    第 3 行：listNotes() 获取所有笔记。
    第 4 行：getNote(id) 根据 ID 获取单条笔记。
    第 5 行：createNote(data) 创建新笔记。
    第 6 行：updateNote(id, data) 更新指定笔记。
    第 7 行：deleteNote(id) 删除指定笔记。
    .then((res) => res.data) 表示只返回接口响应中的业务数据，不保留完整的 HTTP 响应。代码位于 frontend/src/api/notes.js。


    */