/** @type {import('tailwindcss').Config} */
export default {
  content: ['./index.html', './src/**/*.{js,jsx}'],
  theme: {
    extend: {
      colors: {
        pitch: '#0f172a',
        turf: '#16a34a',
        turfLight: '#4ade80'
      }
    }
  },
  plugins: []
}
