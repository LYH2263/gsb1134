import { ref, computed } from 'vue'

// 领养状态筛选与统计逻辑
export function useAnimalFilter(animals) {
  const activeTab = ref('all')

  const stats = computed(() => {
    const list = animals.value
    return {
      total: list.length,
      available: list.filter(a => a.adoptionStatus === 'available').length,
      adopted: list.filter(a => a.adoptionStatus === 'adopted').length
    }
  })

  const filteredAnimals = computed(() => {
    if (activeTab.value === 'all') {
      return animals.value
    }
    return animals.value.filter(a => a.adoptionStatus === activeTab.value)
  })

  const setTab = (tab) => {
    activeTab.value = tab
  }

  return {
    activeTab,
    stats,
    filteredAnimals,
    setTab
  }
}
