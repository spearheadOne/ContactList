import React from 'react';
import {GestureHandlerRootView} from 'react-native-gesture-handler';
import {SafeAreaProvider} from 'react-native-safe-area-context';
import GlobalProvider from './src/context/Provider';
import AppNavContainer from './src/navigations';

export default function App() {
  return (
    <GestureHandlerRootView style={{flex: 1}}>
      <SafeAreaProvider>
        <GlobalProvider>
          <AppNavContainer />
        </GlobalProvider>
      </SafeAreaProvider>
    </GestureHandlerRootView>
  );
}
