import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue')
  },
  {
    path: '/study',
    name: 'Study',
    component: () => import('../views/Study.vue')
  },
  {
    path: '/notebook',
    name: 'Notebook',
    component: () => import('../views/Notebook.vue')
  },
  {
    path: '/statistics',
    name: 'Statistics',
    component: () => import('../views/Statistics.vue')
  },
  {
    path: '/import',
    name: 'Import',
    component: () => import('../views/Import.vue')
  },
  {
    path: '/dictation',
    name: 'Dictation',
    component: () => import('../views/Dictation.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
