// translate router.meta.title, be used in breadcrumb sidebar tagsview
export function generateTitle(title) {
  const hasKey = this.$te('route.' + title)

  if (hasKey) {
    // $t :this method from vue-i18n, inject in @/lang/index.js
    const translatedTitle = this.$t('route.' + title)

    return translatedTitle
  }
  return title
}
//用于生成面包屑导航栏标签视图的标题翻译的函数。
//首先，它检查是否存在与给定标题相对应的键值。如果存在，它将使用vue-i18n库中的$t方法获取翻译后的标题并返回。如果不存在，它将直接返回原始标题。
