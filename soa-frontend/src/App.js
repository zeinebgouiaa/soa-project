import React, { useState } from 'react';
import BestSellingProducts from './components/BestSellingProducts';
import BestSellingProductsByYear from './components/BestSellingProductsByYear';
import OutOfStockProducts from './components/OutOfStockProducts';

function App() {
  const [activeTab, setActiveTab] = useState('overall');

  const tabs = [
    { id: 'overall', label: 'Best-Selling (Overall)', component: BestSellingProducts },
    { id: 'yearly', label: 'Best-Selling (By Year)', component: BestSellingProductsByYear },
    { id: 'outofstock', label: 'Out of Stock', component: OutOfStockProducts }
  ];

  const ActiveComponent = tabs.find(tab => tab.id === activeTab)?.component;

  return (
    <div className="min-h-screen bg-gradient-to-br from-gray-50 to-gray-100">
      <div className="container mx-auto px-4 py-8">
        <header className="mb-8">
          <h1 className="text-4xl font-bold text-gray-800 mb-2">Product Statistics Dashboard</h1>
          <p className="text-gray-600">Activity 7 - SOA Project</p>
        </header>

        <div className="mb-6">
          <div className="border-b border-gray-200">
            <nav className="flex space-x-8">
              {tabs.map(tab => (
                <button
                  key={tab.id}
                  onClick={() => setActiveTab(tab.id)}
                  className={`py-4 px-1 border-b-2 font-medium text-sm transition-colors ${
                    activeTab === tab.id
                      ? 'border-blue-500 text-blue-600'
                      : 'border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300'
                  }`}
                >
                  {tab.label}
                </button>
              ))}
            </nav>
          </div>
        </div>

        <main>
          {ActiveComponent && <ActiveComponent />}
        </main>
      </div>
    </div>
  );
}

export default App;