module.exports = {
  preset: '@react-native/jest-preset',
  resolver: 'react-native-reanimated/jest/resolver',
  transformIgnorePatterns: [
    'node_modules/(?!((jest-)?react-native|@react-native|@react-navigation|@react-native-community|@react-native-async-storage|@react-native-masked-view)/|react-native-)',
  ],
  setupFilesAfterEnv: ['<rootDir>/jest.setup.js'],
};
