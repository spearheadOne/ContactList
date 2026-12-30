import React from 'react';
import {act, create} from 'react-test-renderer';
import App from '../App';

it('renders the login screen on first launch', async () => {
  let app;
  await act(async () => {
    app = create(<App />);
  });
  expect(JSON.stringify(app.toJSON())).toContain('Welcome to Contacts');
  await act(async () => app.unmount());
});
