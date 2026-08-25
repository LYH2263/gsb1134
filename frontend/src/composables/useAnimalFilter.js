import { computed, ref, unref } from 'vue'

/**
 * 领养状态常量
 */
export const ADOPTION_STATUS = {
  AVAILABLE: 'available',
  ADOPTED: 'adopted'
}

/**
 * Tab 筛选项定义：全部 / 待领养 / 已领养
 */
export const FILTER_TABS = [
  { key: 'all', label: '全部' },
  { key: ADOPTION_STATUS.AVAILABLE, label: '待领养' },
  { key: ADOPTION_STATUS.ADOPTED, label: '已领养' }
]

/**
 * 封装流浪动物的筛选与统计逻辑。
 * AnimalList.vue 只负责调用本 composable，禁止内联筛选算法。
 *
 * @param {import('vue').Ref<Array>|Array} animalsSource 动物列表数据源（ref 或普通数组）
 * @returns {{
 *   activeTab: import('vue').Ref<string>,
 *   tabs: typeof FILTER_TABS,
 *   filteredAnimals: import('vue').ComputedRef<Array>,
 *   stats: import('vue').ComputedRef<{ total: number, available: number, adopted: number }>,
 *   setActiveTab: (key: string) => void
 * }}
 */
export function useAnimalFilter(animalsSource) {
  const activeTab = ref('all')

  const stats = computed(() => {
    const list = unref(animalsSource) || []
    const available = list.filter(
      item => item.adoptionStatus === ADOPTION_STATUS.AVAILABLE
    ).length
    const adopted = list.filter(
      item => item.adoptionStatus === ADOPTION_STATUS.ADOPTED
    ).length
    return {
      total: list.length,
      available,
      adopted
    }
  })

  const filteredAnimals = computed(() => {
    const list = unref(animalsSource) || []
    if (activeTab.value === 'all') {
      return list
    }
    return list.filter(item => item.adoptionStatus === activeTab.value)
  })

  const setActiveTab = (key) => {
    activeTab.value = key
  }

  return {
    activeTab,
    tabs: FILTER_TABS,
    filteredAnimals,
    stats,
    setActiveTab
  }
}
