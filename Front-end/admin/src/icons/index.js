import Vue from 'vue'
import SvgIcon from '@/components/SvgIcon'// svg component

// register globally
Vue.component('svg-icon', SvgIcon)

const req = require.context('./svg/svg', false, /\.svg$/)
const requireAll = requireContext => requireContext.keys().map(requireContext)
requireAll(req)
// 全局注册一个名为 'svg-icon' 的组件，该组件用于渲染 SVG 图标。同时，它还会遍历 './svg/svg' 目录下的所有 SVG 文件，并将它们导入到项目中。