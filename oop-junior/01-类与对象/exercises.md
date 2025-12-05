# 编码练习（类与对象）
1) `Person`：字段 `name/age/sex`，必填构造与可选默认值，`toString()`。创建两个对象、修改并打印，观察互不影响。
2) NPE 演练：`Person p = null`，直接访问触发 NPE，再加非空判断修复。
3) 方法与参数：实现 `int sum(int a, int b)` 与 `void rename(Person p, String newName)`，演示基本类型不变、引用类型可改到同一对象。
4) `this` 与重载：`setName(String)`、`setName(String prefix, String name)`；在构造器中用 `this(...)` 复用初始化。
5) 静态成员：`Counter` 静态字段统计实例创建次数，静态方法返回计数；连续 `new` 多个对象验证。
6) 构造必填：去掉无参构造，仅保留必填字段构造；若仍需默认值，提供工厂方法创建默认对象，体会无法直接 `new Person()` 的编译/设计意义。
