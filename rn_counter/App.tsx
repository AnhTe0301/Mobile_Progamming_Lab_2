import { useState } from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';

// Component = hàm trả về giao diện (JSX). Khi state đổi, React gọi lại hàm để vẽ lại
export default function App() {
  // useState(0): tạo biến count = 0 và hàm setCount để đổi nó (đổi -> UI tự cập nhật)
  const [count, setCount] = useState(0);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Hello World – React Native</Text>
      <Text style={styles.info}>Lê Nguyễn Thảo Anh</Text>
      <Text style={styles.info}>MSSV: 24090028</Text>

      {/* Bonus: nhấn giữ vào số để reset */}
      <Pressable onLongPress={() => setCount(0)}>
        <Text style={[styles.count, { color: count > 0 ? 'blue' : 'black' }]}>{count}</Text>
      </Pressable>

      <View style={styles.row}>
        {/* Bonus: không cho xuống số âm (nút mờ khi count = 0) */}
        <Pressable
          style={[styles.btn, count === 0 && styles.disabled]}
          disabled={count === 0}
          onPress={() => setCount(c => c - 1)}>
          <Text style={styles.btnText}>−</Text>
        </Pressable>
        <Pressable style={styles.btn} onPress={() => setCount(0)}>
          <Text style={styles.btnText}>Reset</Text>
        </Pressable>
        <Pressable style={styles.btn} onPress={() => setCount(c => c + 1)}>
          <Text style={styles.btnText}>+</Text>
        </Pressable>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, alignItems: 'center', justifyContent: 'center', backgroundColor: '#fff' },
  title: { fontSize: 24, fontWeight: 'bold' },
  info: { fontSize: 18 },
  count: { fontSize: 64, fontWeight: 'bold', marginVertical: 32 },
  row: { flexDirection: 'row', gap: 12 },
  btn: { backgroundColor: '#6750A4', paddingVertical: 10, paddingHorizontal: 20, borderRadius: 20 },
  disabled: { opacity: 0.4 },
  btnText: { color: '#fff', fontSize: 20 },
});
