# 从 C++ 迁移到 Java：算法题视角速查

> 你已经会数据结构和算法，缺的只是「同一件事在 Java 里怎么写」。
> 本文只讲**差异**和**对照**，不重复讲算法本身。
> 手写实现见 `com.xy.datastructure`，手写算法见 `com.xy.algorithm`。

---

## 1. 内存与对象模型

| 维度 | C++ | Java |
| --- | --- | --- |
| 对象位置 | 栈上（局部对象）或堆上（`new`），由你决定 | 基本类型在栈，**对象一律在堆**，变量里存的是引用 |
| 变量赋值 | `T a = b` 调用拷贝构造 | `T a = b` 只复制引用，两者指向同一对象 |
| 释放 | `delete` / 析构函数 / RAII | **没有**，GC 回收；没有析构函数 |
| 指针 | 有指针运算、`*`、`->` | 没有指针运算；引用不能做算术 |
| 形参 | 值传递 / 引用传递 `T&` / 指针 | **只有值传递**；对象传的是引用的值 |

**关键结论（最容易踩的一条）**：Java 没有引用传递。想在函数里修改调用方的对象，要传对象（数组、集合、自定义类），改它的**内部状态**；想「换掉整个对象」是做不到的。

```cpp
// C++
void clear(std::vector<int>& v) { v.clear(); }   // 真的清空了调用方的 v
```

```java
// Java
void clear(int[] arr) { arr[0] = 0; }        // 能改元素，因为改的是对象内部
void replace(int[] arr) { arr = new int[0]; } // 无效！只改了形参这个「引用值」
```

## 2. 相等性与哈希

C++ 靠 `operator==` 和 `std::hash<>` 特化；Java 靠 `equals` 和 `hashCode` 两个方法。

```java
class Point {
    int x, y;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Point p)) {   // Java 16+ 模式匹配
            return false;
        }
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
```

三条铁律：
1. **重写 `equals` 必须重写 `hashCode`**，否则进 `HashSet`/`HashMap` 会「找不到自己」。
2. `==` 对基本类型比值，对引用比地址。
3. 数组的 `equals` 是**引用比较**（继承自 `Object`），`int[] a` 和内容相同的 `int[] b` 永远 `a.equals(b) == false`。要比较内容用 `Arrays.equals`。

> 这也是 49 题的核心坑：`char[]` 不能直接当 `HashMap` 的 key。

## 3. 泛型：类型擦除 vs C++ 模板

| 维度 | C++ 模板 | Java 泛型 |
| --- | --- | --- |
| 实现时机 | 编译期为每个类型生成一份代码 | **类型擦除**，运行时只有一个 `ArrayList` |
| 基本类型 | `vector<int>` 可用 | **不行**，必须 `ArrayList<Integer>`（装箱） |
| 数组 | `vector<T>` 内部就是连续对象 | **不能 `new T[]`**，泛型数组要绕 |
| 性能 | 零开销 | 包装类有装箱/拆箱开销 |

```java
List<int>  bad  = new ArrayList<>();        // ✗ 编译失败
List<Integer> ok = new ArrayList<>();       // ✓
```

所以算法题里对性能敏感的「int 数组 + 下标」就老老实实用 `int[]`，别上 `List<Integer>`。这也是本仓库手写 `IntArrayList` 而不写 `ArrayList<Integer>` 的原因。

## 4. 基本类型与包装类型

| C++ | Java | 位宽 |
| --- | --- | --- |
| `int` | `int` | 固定 32 |
| `long long` | `long` | 固定 64 |
| `char`（8 位） | `char`（**16 位，UTF-16**） | 差异大 |
| `bool` | `boolean` | 只有 `true`/`false`，不能当 0/1 用 |
| `unsigned` | **不存在** | 用更大位宽或 `Integer.toUnsignedLong` |

- Java 整数运算**静默溢出**，不会像 UB 那样炸掉，但会悄悄给出错误答案。注意 `int` 乘法用 `long` 接。
- 包装类 `Integer` 的 `==` 在 `[-128, 127]` 之外比的是地址，必须用 `equals`。
- 默认值：`int` 是 0，`boolean` 是 `false`，引用类型是 `null`。数组 `new int[10]` 全 0，`new String[10]` 全 null。

## 5. 容器对照表

| C++ | Java | 注意 |
| --- | --- | --- |
| `vector<T>` | `ArrayList<T>` | Java 里最常用的线性容器 |
| `deque<T>` | `ArrayDeque<T>` | 双端队列，做栈/队列都用它 |
| `list<T>` | `LinkedList<T>` | 少用，随机访问是 O(n) |
| `stack<T>` | `ArrayDeque<T>` | `java.util.Stack` 是遗留类（继承 Vector，带锁），**别用** |
| `queue<T>` | `ArrayDeque<T>` | |
| `priority_queue<T>` | `PriorityQueue<T>` | 默认**小顶堆**；大顶堆传 `Comparator.reverseOrder()` |
| `unordered_map` | `HashMap` | 用 `computeIfAbsent` 省掉判空 |
| `map` | `TreeMap` | 有序，O(log n) |
| `unordered_set` | `HashSet` | |
| `set` | `TreeSet` | 有序 |
| `pair` / `tuple` | `record`（Java 16+） | 常用手法：`record Cell(int r, int c) {}` |
| `string` | `String`（不可变）+ `StringBuilder` | 循环拼接必须用后者 |
| `array` | `int[]` / `T[]` | 定长；长度 `.length`（不是 `size()`） |

**优先队列的两个常用写法**：

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();                       // 小顶堆
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder()); // 大顶堆
PriorityQueue<int[]> byFirst = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
```

## 6. 数组与字符串

```java
int[] a = new int[10];              // 全 0
int[] b = {1, 2, 3};
int[][] grid = new int[m][n];       // 二维不是指针数组，是数组的数组
Arrays.sort(a);                     // 基本类型：双轴快排，不稳定
Arrays.fill(a, -1);
Arrays.copyOf(b, 5);                // 扩容/截断
System.arraycopy(src, sp, dst, dp, len);   // 手写动态数组时用
Arrays.toString(a);                 // 打印，别直接 a.toString()
```

```java
String s = "abc";
s.length();          // 方法，不是 .length
s.charAt(0);
s.toCharArray();
s.substring(1, 3);   // [1,3)
s.equals(t);         // 必须用 equals，== 比地址
String.join(",", list);
StringBuilder sb = new StringBuilder();
sb.append('x').append(1);
sb.reverse();
sb.toString();
```

## 7. 排序与比较器

C++ 是 `sort(v.begin(), v.end(), cmp)`；Java 分两条路：

```java
// 1. 基本类型数组：只能用默认升序
int[] a = {3, 1, 2};
Arrays.sort(a);

// 2. 对象数组 / 集合：可以传比较器
String[] words = {"b", "a"};
Arrays.sort(words);                                   // 自然序
Arrays.sort(words, Comparator.reverseOrder());

List<int[]> pairs = new ArrayList<>();
pairs.sort(Comparator.comparingInt(p -> p[0]));        // 按第一列
pairs.sort(Comparator.<int[]>comparingInt(p -> p[0])
        .thenComparingInt(p -> p[1]));                 // 多级排序
```

**稳定性差异**：`Arrays.sort(基本类型[])` 是双轴快排（不稳定），`Arrays.sort(对象[])` / `List.sort` 是 TimSort（稳定）。需要稳定排序又想用基本类型，就先包成对象或自己写下标排序。

## 8. 语法糖对照

```java
for (int x : arr) { }                     // range-for，一样
var map = new HashMap<String, Integer>(); // 局部变量类型推断（Java 10+）

switch (obj) {                            // switch 模式匹配（Java 21）
    case Integer i when i > 0 -> { }
    case String s -> { }
    default -> { }
}

outer:
for (int i = 0; i < n; i++) {             // 带标签的 break，替代 goto
    for (int j = 0; j < n; j++) {
        if (ok) {
            break outer;
        }
    }
}

record Point(int x, int y) { }             // 不可变数据载体，自带 equals/hashCode/toString
```

## 9. 算法题里最高频的坑

1. **`map.get(k)` 返回 `null`**，直接赋给 `int` 会抛 NPE（拆箱失败）。用 `Integer v = map.get(k); if (v != null)`。
2. **`containsKey` 后再 `get`** 等于算两次哈希，用一个局部变量接住。
3. **`char[]` / `int[]` 不能当 `HashMap` 的 key**，要用 `String`（或 `List<Integer>`）。
4. **`List<int>` 非法**，只能 `List<Integer>`。
5. **`Math.abs(Integer.MIN_VALUE)` 仍是负数**，取绝对值前想清楚边界。
6. **`a / b` 对负数向零取整**（C++ 也是），但 `a % b` 的符号跟被除数走，取模环要用 `((a % n) + n) % n`。
7. **`Queue` 的 `offer/poll/peek`** 不抛异常，`add/remove/element` 会抛异常；刷题一般用前者。
8. **`PriorityQueue` 遍历不等于有序**，要按序弹出只能循环 `poll()`。
9. **`Arrays.asList(...)` 定长**，`add` 会抛 `UnsupportedOperationException`。
10. **字符串比较用 `equals`**，`==` 只在常量池内有偶然正确的情况。

## 10. 手写数据结构时的写法约定（本仓库遵循）

- 类名表达实现，不用 `MyXxx`：`IntArrayList`、`SinglyLinkedList`、`ChainedHashMap`。
- 每个类 Javadoc 顶部写清 **C++ 对应物 / Java 对应物 / 复杂度表**。
- 边界检查统一抛 `IndexOutOfBoundsException` / `IllegalArgumentException` / `NoSuchElementException`。
- 实现 `Iterable<T>` 以支持 for-each，顺带演示 `Iterator` 与 fail-fast（`ConcurrentModificationException`）。
- 每个结构配 JUnit 测试，覆盖：空结构、单元素、扩容/退化、下标越界、迭代。
