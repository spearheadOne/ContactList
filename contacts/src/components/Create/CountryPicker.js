import React, {useState} from 'react';
import {
  Button,
  FlatList,
  Modal,
  Text,
  TextInput,
  Pressable,
} from 'react-native';
import {SafeAreaView} from 'react-native-safe-area-context';
import countries from '../../utils/countryCodes';

const dialingCodes = countries.filter(item => /\d/.test(item.value));

export default function CountryPicker({code, onSelect}) {
  const [visible, setVisible] = useState(false);
  const [filter, setFilter] = useState('');
  const close = () => {
    setVisible(false);
    setFilter('');
  };
  return (
    <>
      <Button
        title={code ? '+' + code : 'Code'}
        onPress={() => setVisible(true)}
      />
      <Modal visible={visible} onRequestClose={close}>
        <SafeAreaView style={{flex: 1, padding: 16}}>
          <Button title="Cancel" onPress={close} />
          <TextInput
            placeholder="Search country or dialing code"
            value={filter}
            onChangeText={setFilter}
            style={{padding: 12}}
          />
          <FlatList
            keyboardShouldPersistTaps="handled"
            data={dialingCodes.filter(item =>
              item.text.toLowerCase().includes(filter.trim().toLowerCase()),
            )}
            renderItem={({item}) => (
              <Pressable
                accessibilityRole="button"
                onPress={() => {
                  onSelect(
                    item.key.toUpperCase(),
                    item.value.replace(/\D/g, ''),
                  );
                  close();
                }}>
                <Text style={{padding: 12}}>{item.text}</Text>
              </Pressable>
            )}
          />
        </SafeAreaView>
      </Modal>
    </>
  );
}
