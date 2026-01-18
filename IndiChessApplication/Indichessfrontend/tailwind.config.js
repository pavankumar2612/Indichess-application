/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  darkMode: 'class',
  theme: {
    extend: {
      colors: {
        // Legacy chess colors (mapped to new theme variables)
        'chess-dark': 'var(--bg-app)',
        'chess-panel': 'var(--bg-panel)',
        'chess-card': 'var(--bg-elevated)',
        'chess-text': 'var(--text-primary)',
        'chess-green-dark': 'var(--board-dark)',
        'chess-green-light': 'var(--board-light)',
        // Semantic color tokens
        'bg-app': 'var(--bg-app)',
        'bg-panel': 'var(--bg-panel)',
        'bg-elevated': 'var(--bg-elevated)',
        'accent-primary': 'var(--accent-primary)',
        'accent-active': 'var(--accent-active)',
        'accent-warn': 'var(--accent-warn)',
        // Board colors via CSS variables
        'board-light': 'var(--board-light)',
        'board-dark': 'var(--board-dark)',
      },
      backgroundColor: {
        'app': 'var(--bg-app)',
        'panel': 'var(--bg-panel)',
        'elevated': 'var(--bg-elevated)',
      },
      borderColor: {
        'panel': 'var(--bg-panel)',
        'elevated': 'var(--bg-elevated)',
      },
      textColor: {
        'primary': 'var(--text-primary)',
        'muted': 'var(--text-muted)',
      },
      animation: {
        'fade-in': 'fadeIn 0.1s ease-out',
        'slide-up': 'slideUp 0.1s ease-out',
        'pulse-slow': 'pulse 3s cubic-bezier(0.4, 0, 0.6, 1) infinite',
      },
      keyframes: {
        fadeIn: {
          '0%': { opacity: '0' },
          '100%': { opacity: '1' },
        },
        slideUp: {
          '0%': { transform: 'translateY(10px)', opacity: '0' },
          '100%': { transform: 'translateY(0)', opacity: '1' },
        },
      },
      transitionDuration: {
        '100': '100ms',
      },
      transitionTimingFunction: {
        'out': 'ease-out',
      },
    },
  },
  plugins: [],
}

