import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/statistics/products';

export const productStatisticsAPI = {
  getBestSellingProducts: (limit = 10) => 
    axios.get(`${API_BASE_URL}/best-selling`, { params: { limit } }),
  
  getBestSellingProductsByYear: (year, limit = 10) => 
    axios.get(`${API_BASE_URL}/best-selling/year/${year}`, { params: { limit } }),
  
  getOutOfStockProducts: () => 
    axios.get(`${API_BASE_URL}/out-of-stock`),
  
  getAvailableYears: () => 
    axios.get(`${API_BASE_URL}/years`)
};