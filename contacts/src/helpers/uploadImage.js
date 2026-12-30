import {getStorage, ref, putFile, getDownloadURL} from '@react-native-firebase/storage'

export default (file) => (onSuccess) => (onError) => {

    const path = `contact-picutres/user/555/  ${file.modificationDate || file.creationDate || file.path}`;
    const fileRef = ref(getStorage(), path);
    const task = putFile(fileRef, file.path);

    task.then(async () => {
        const url = await getDownloadURL(fileRef);
        onSuccess(url);
    }).catch(error => {
        onError(error)
    });
};