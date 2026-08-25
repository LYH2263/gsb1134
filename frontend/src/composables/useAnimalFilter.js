import { ref, computed } from 'vue'

export const ADOPTION_STATUS = {
  AVAILABLE: 'available',
  ADOPTED: 'adopted'
}

export const STATUS_LABELS = {
  [ADOPTION_STATUS.AVAILABLE]: '待领养',
  [ADOPTION_STATUS.ADOPTED]: '已领养'
}

export const isAdopted = (animal) => animal.adoptionStatus === ADOPTION_STATUS.ADOPTED

export const isAvailable = (animal) => !isAdopted(animal)

export function useAnimalFilter(animals) {
  const activeTab = ref('all')

  const tabs = computed(() => [
    { key: 'all', label: '全部', count: totalCount.value },
    { key: ADOPTION_STATUS.AVAILABLE, label: STATUS_LABELS[ADOPTION_STATUS.AVAILABLE], count: availableCount.value },
    { key: ADOPTION_STATUS.ADOPTED, label: STATUS_LABELS[ADOPTION_STATUS.ADOPTED], count: adoptedCount.value }
  ])

  const totalCount = computed(() => animals.value.length)

  const adoptedCount = computed(
    () => animals.value.filter(isAdopted).length
  )

  const availableCount = computed(
    () => totalCount.value - adoptedCount.value
  )

  const filteredAnimals = computed(() => {
    if (activeTab.value === ADOPTION_STATUS.AVAILABLE) {
      return animals.value.filter(isAvailable)
    }
    if (activeTab.value === ADOPTION_STATUS.ADOPTED) {
      return animals.value.filter(isAdopted)
    }
    return animals.value
  })

  const setActiveTab = (key) => {
    activeTab.value = key
  }

  return {
    activeTab,
    tabs,
    filteredAnimals,
    totalCount,
    availableCount,
    adoptedCount,
    setActiveTab
  }
}
