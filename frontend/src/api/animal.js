import api from './request'

export const getAnimals = () => {
  return api.get('/animals')
}

export const getAnimalById = (id) => {
  return api.get(`/animals/${id}`)
}

export const createAnimal = (data) => {
  return api.post('/animals', data)
}

export const deleteAnimal = (id) => {
  return api.delete(`/animals/${id}`)
}

export const markAnimalAdopted = (id) => {
  return api.put(`/animals/${id}/mark-adopted`)
}
