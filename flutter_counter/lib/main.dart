import 'package:material_ui/material_ui.dart';

void main() => runApp(const MyApp());

// StatelessWidget: widget không có trạng thái, chỉ dựng khung app
class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      debugShowCheckedModeBanner: false,
      home: CounterPage(),
    );
  }
}

// StatefulWidget: widget có trạng thái (bộ đếm), state nằm trong lớp _CounterPageState
class CounterPage extends StatefulWidget {
  const CounterPage({super.key});

  @override
  State<CounterPage> createState() => _CounterPageState();
}

class _CounterPageState extends State<CounterPage> {
  int _count = 0;

  // setState(): đổi biến rồi báo Flutter gọi lại build() để vẽ lại giao diện
  void _up() => setState(() => _count++);
  void _down() => setState(() {
        if (_count > 0) _count--; // Bonus: không cho xuống số âm
      });
  void _reset() => setState(() => _count = 0);

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Text('Hello World – Flutter',
                style: TextStyle(fontSize: 24, fontWeight: FontWeight.bold)),
            const Text('Lê Nguyễn Thảo Anh', style: TextStyle(fontSize: 18)),
            const Text('MSSV: 24090028', style: TextStyle(fontSize: 18)),
            const SizedBox(height: 32),
            // Bonus: nhấn giữ vào số để reset
            GestureDetector(
              onLongPress: _reset,
              child: Text('$_count',
                  style: TextStyle(
                      fontSize: 64,
                      fontWeight: FontWeight.bold,
                      color: _count > 0 ? Colors.blue : Colors.black)),
            ),
            const SizedBox(height: 32),
            Row(
              mainAxisAlignment: MainAxisAlignment.center,
              children: [
                ElevatedButton(onPressed: _count > 0 ? _down : null, child: const Text('−', style: TextStyle(fontSize: 24))),
                const SizedBox(width: 12),
                ElevatedButton(onPressed: _reset, child: const Text('Reset')),
                const SizedBox(width: 12),
                ElevatedButton(onPressed: _up, child: const Text('+', style: TextStyle(fontSize: 24))),
              ],
            ),
          ],
        ),
      ),
    );
  }
}
