import { ref, computed } from 'vue'

export function useAnimalFilter(animals) {
  const activeTab = ref('all')

  const tabs = [
    { key: 'all', label: '全部' },
    { key: 'available', label: '待领养' },
    { key: 'adopted', label: '已领养' }
  ]

  const availableCount = computed(() => {
    return animals.value.filter(a => a.adoptionStatus === 'available').length
  })

  const adoptedCount = computed(() => {
    return animals.value.filter(a => a.adoptionStatus === 'adopted').length
  })

  const filteredAnimals = computed(() => {
    if (activeTab.value === 'all') {
      return animals.value
    }
    return animals.value.filter(a => a.adoptionStatus === activeTab.value)
  })

  const setActiveTab = (tab) => {
    activeTab.value = tab
  }

  return {
    activeTab,
    tabs,
    availableCount,
    adoptedCount,
    filteredAnimals,
    setActiveTab
  }
}
