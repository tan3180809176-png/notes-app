import { createRouter, createWebHistory } from 'vue-router'
import NoteListView from '../views/NoteListView.vue'
import NoteEditView from '../views/NoteEditView.vue'

const router = createRouter({
    history: createWebHistory(
        import.meta.env.BASE_URL),
    routes: [
        { path: '/', redirect: '/notes' },
        { path: '/notes', component: NoteListView },
        { path: '/notes/new', component: NoteEditView },
        { path: '/notes/:id/edit', component: NoteEditView, props: true },
    ],
})

export default router