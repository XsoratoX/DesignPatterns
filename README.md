# Design Patterns

『Head First デザインパターン』（Eric Freeman 他著）で学んだ内容をもとに、各パターンを Java で実装したサンプル集です。

- `src/` : パターンごとのソースコード（Java）
- `class/` : コンパイル済みの `.class` ファイル
- `architectures/` : パターンの構造図（draw.io 形式の `.drawio`）

このREADMEの図は Mermaid で書いているため、GitHub 上でそのまま表示されます。元の draw.io ファイルは各節にリンクしています。

## 目次

| # | パターン | 分類 | ソース | 構造図 |
|---|---------|------|--------|--------|
| 1 | [Observer](#1-observer) | 振る舞い | `src/observer` | 本READMEのみ |
| 2 | [Decorator](#2-decorator) | 構造 | `src/decorator` | 本READMEのみ |
| 3 | [Factory Method / Abstract Factory](#3-factory-method--abstract-factory) | 生成 | `src/factory` | 本READMEのみ |
| 4 | [Singleton](#4-singleton) | 生成 | `src/singleton` | 本READMEのみ |
| 5 | [Command](#5-command) | 振る舞い | `src/command` | [command_arc](architectures/command/command_arc.drawio) |
| 6 | [Adapter](#6-adapter) | 構造 | `src/adapter` | [object](architectures/adapter/object_adapter_arc.drawio) / [class](architectures/adapter/class_adapter_arc.drawio) |
| 7 | [Facade](#7-facade) | 構造 | `src/facade` | [facade_arc](architectures/facade/facade_arc.drawio) |
| 8 | [Template Method](#8-template-method) | 振る舞い | `src/templatemethod` | [template_method_arc](architectures/templatemethod/template_method_arc.drawio) |
| 9 | [Iterator](#9-iterator) | 振る舞い | `src/iterator` | [iterator_arc](architectures/iterator/iterator_arc.drawio) |
| 10 | [Composite](#10-composite) | 構造 | `src/composite` | [composite_arc](architectures/composite/composite_arc.drawio) |
| 11 | [State](#11-state) | 振る舞い | `src/state` | [state_arc](architectures/state/state_arc.drawio) |
| 12 | [Proxy](#12-proxy) | 構造 | `src/proxy` | [proxy](architectures/proxy/proxy_arc.drawio) / [dynamic proxy](architectures/proxy/dynamic_proxy_arc.drawio) |
| 13 | [複合パターン（Compound）](#13-複合パターンcompound) | 複合 | `src/compound` | [duck_simulator_arc](architectures/compound/combining/duck_simulator_arc.drawio) |

---

## 1. Observer

**意図**: オブジェクト間に1対多の依存関係を定義し、あるオブジェクトの状態が変わったとき、依存するオブジェクトすべてに自動で通知・更新する。

- ソース: `src/observer/weather`（気象ステーション）、`src/observer/swing`（Swing のリスナー）

```mermaid
classDiagram
    class Subject {
        <<interface>>
        +registerObserver(Observer)
        +removeObserver(Observer)
        +notifyObservers()
    }
    class Observer {
        <<interface>>
        +update()
    }
    class ConcreteSubject {
        +registerObserver(Observer)
        +removeObserver(Observer)
        +notifyObservers()
        +getState()
        +setState()
    }
    class ConcreteObserver {
        +update()
    }
    Subject <|.. ConcreteSubject
    Observer <|.. ConcreteObserver
    Subject --> Observer : observers
    ConcreteObserver --> ConcreteSubject : subject
```

## 2. Decorator

**意図**: オブジェクトに動的に責務を追加する。サブクラス化よりも柔軟な拡張手段になる。

- ソース: `src/decorator/starbuzz`（コーヒーのトッピング）、`src/decorator/io`（Java I/O）

```mermaid
classDiagram
    class Component {
        <<abstract>>
        +methodA()
        +methodB()
    }
    class ConcreteComponent {
        +methodA()
        +methodB()
    }
    class Decorator {
        <<abstract>>
        +methodA()
        +methodB()
    }
    class ConcreteDecoratorA {
        -wrappedObj: Component
        +methodA()
        +methodB()
    }
    class ConcreteDecoratorB {
        -wrappedObj: Component
        Object newState
        +methodA()
        +methodB()
        +newBehavior()
    }
    Component <|-- ConcreteComponent
    Component <|-- Decorator
    Decorator <|-- ConcreteDecoratorA
    Decorator <|-- ConcreteDecoratorB
    Decorator o--> Component : wraps
```

## 3. Factory Method / Abstract Factory

**意図**
- Factory Method: オブジェクト生成のインターフェースを定め、どのクラスをインスタンス化するかはサブクラスに決めさせる。
- Abstract Factory: 互いに関連するオブジェクトの一群を、具象クラスを指定せずに生成するインターフェースを提供する。

- ソース: `src/factory/pizza_firm`（Factory Method）、`src/factory/pizza_firm2`（Abstract Factory）

```mermaid
classDiagram
    class Creator {
        <<abstract>>
        +factoryMethod()*  Product
        +anOperation()
    }
    class ConcreteCreator {
        +factoryMethod() Product
    }
    class Product {
        <<interface>>
    }
    class ConcreteProduct
    Creator <|-- ConcreteCreator
    Product <|.. ConcreteProduct
    ConcreteCreator ..> ConcreteProduct : creates
```

```mermaid
classDiagram
    class Client
    class AbstractFactory {
        <<interface>>
        +createProductA() AbstractProductA
        +createProductB() AbstractProductB
    }
    class ConcreteFactory1 {
        +createProductA()
        +createProductB()
    }
    class ConcreteFactory2 {
        +createProductA()
        +createProductB()
    }
    class AbstractProductA {
        <<interface>>
    }
    class AbstractProductB {
        <<interface>>
    }
    Client --> AbstractFactory
    Client --> AbstractProductA
    Client --> AbstractProductB
    AbstractFactory <|.. ConcreteFactory1
    AbstractFactory <|.. ConcreteFactory2
    AbstractProductA <|.. ProductA1
    AbstractProductA <|.. ProductA2
    AbstractProductB <|.. ProductB1
    AbstractProductB <|.. ProductB2
    ConcreteFactory1 ..> ProductA1
    ConcreteFactory1 ..> ProductB1
    ConcreteFactory2 ..> ProductA2
    ConcreteFactory2 ..> ProductB2
```

## 4. Singleton

**意図**: クラスのインスタンスが1つだけであることを保証し、そのインスタンスへのグローバルなアクセス点を提供する。

- ソース: `src/singleton/`
  - `classic` : 古典的な実装（スレッドセーフではない）
  - `threadsafe` : `synchronized` によるスレッドセーフ版
  - `stat` : static 初期化による先行生成
  - `dcl` : ダブルチェック・ロッキング（`volatile`）
  - `enums` : enum による実装
  - `chocolate`, `chocolate2` : チョコレートボイラーの例

```mermaid
classDiagram
    class Singleton {
        -uniqueInstance: Singleton$
        -Singleton()
        +getInstance() Singleton$
        +otherMethod()
    }
    Singleton --> Singleton : uniqueInstance
```

## 5. Command

**意図**: リクエストをオブジェクトとしてカプセル化し、異なるリクエストでクライアントをパラメータ化する。キューイング、ログ、取り消し（undo）もできる。

- ソース: `src/command/`
  - `simpleremote` : 最小構成のリモコン
  - `remote` : スロット付きのリモコン（`NoCommand` で null チェックを不要に）
  - `undo` : undo 対応
  - `party` : `MacroCommand` によるパーティーモード
- 構造図: [`architectures/command/command_arc.drawio`](architectures/command/command_arc.drawio)

```mermaid
classDiagram
    class Client
    class Invoker {
        -command: Command
        +setCommand(Command) void
    }
    class Command {
        <<interface>>
        +execute() void
        +undo() void
    }
    class ConcreteCommand {
        +execute() void
        +undo() void
    }
    class Receiver {
        +action() void
    }
    Invoker --> Command
    Command <|.. ConcreteCommand
    ConcreteCommand --> Receiver
    Client ..> ConcreteCommand : creates
    Client ..> Receiver
```

## 6. Adapter

**意図**: あるクラスのインターフェースを、クライアントが期待する別のインターフェースに変換する。

- ソース: `src/adapter/ducks`（`Turkey` を `Duck` に見せる）、`src/adapter/iterenum`（`Enumeration` と `Iterator` の相互変換）
- 構造図: [object adapter](architectures/adapter/object_adapter_arc.drawio) / [class adapter](architectures/adapter/class_adapter_arc.drawio)

### オブジェクトアダプタ（委譲を使う）

```mermaid
classDiagram
    class Client
    class Target {
        <<interface>>
        +request()
    }
    class Adapter {
        +request()
    }
    class Adaptee {
        +specificRequest()
    }
    Client --> Target
    Target <|.. Adapter
    Adapter --> Adaptee : adaptee
```

### クラスアダプタ（多重継承を使う）

Java は多重継承できないため、`Target` をインターフェースにして、`Adaptee` を継承しつつ `Target` を実装する形で表します。

```mermaid
classDiagram
    class Client
    class Target {
        <<interface>>
        +request()
    }
    class Adaptee {
        +specificRequest()
    }
    class Adapter {
        +request()
    }
    Client --> Target
    Target <|.. Adapter
    Adaptee <|-- Adapter
```

## 7. Facade

**意図**: サブシステム内の一連のインターフェースに対して、統一された高水準のインターフェースを提供する。サブシステムを使いやすくする。

- ソース: `src/facade/hometheater`（ホームシアターを `watchMovie()` / `endMovie()` で操作）
- 構造図: [`architectures/facade/facade_arc.drawio`](architectures/facade/facade_arc.drawio)

```mermaid
classDiagram
    class Client
    class Facade
    namespace サブシステム {
        class ClassA
        class ClassB
        class ClassC
        class ClassD
    }
    Client --> Facade
    Facade --> ClassA
    Facade --> ClassB
    ClassA --> ClassC
    ClassB --> ClassA
    ClassB --> ClassD
```

## 8. Template Method

**意図**: アルゴリズムの骨組みをスーパークラスで定義し、一部のステップをサブクラスに任せる。アルゴリズムの構造を変えずに、特定のステップだけを再定義できる。

- ソース: `src/templatemethod/`
  - `simplebarista`, `barista` : コーヒーと紅茶の作り方（`CaffeinBeverage`、フック付きもあり）
  - `sort` : `Arrays.sort()` と `Comparable`
  - `frame` : `JFrame` の `paint()`
  - `list` : `AbstractList`
- 構造図: [`architectures/templatemethod/template_method_arc.drawio`](architectures/templatemethod/template_method_arc.drawio)

```mermaid
classDiagram
    class AbstractClass {
        <<abstract>>
        +templateMethod()
        #primitiveOperation1()*
        #primitiveOperation2()*
    }
    class ConcreteClass {
        #primitiveOperation1()
        #primitiveOperation2()
    }
    AbstractClass <|-- ConcreteClass
    note for AbstractClass "templateMethod() {\n  primitiveOperation1();\n  primitiveOperation2();\n}"
```

## 9. Iterator

**意図**: 集約オブジェクトの内部表現を公開せずに、その要素へ順にアクセスする方法を提供する。

- ソース: `src/iterator/`
  - `dinermerger`, `dinermergercafe`, `dinermergerjavaiterator` : 食堂とパンケーキハウスのメニュー統合
  - `transition` : `Enumeration` からの移行
- 構造図: [`architectures/iterator/iterator_arc.drawio`](architectures/iterator/iterator_arc.drawio)

```mermaid
classDiagram
    class Client
    class Aggregate {
        <<interface>>
        +createIterator()
    }
    class ConcreteAggregate {
        +createIterator()
    }
    class Iterator {
        <<interface>>
        +hasNext()
        +next()
        +remove()
    }
    class ConcreteIterator {
        +hasNext()
        +next()
        +remove()
    }
    Client ..> Aggregate
    Client ..> Iterator
    Aggregate <|.. ConcreteAggregate
    Iterator <|.. ConcreteIterator
    ConcreteAggregate --> ConcreteIterator : creates
```

## 10. Composite

**意図**: オブジェクトを木構造に組み立てて、部分と全体の階層を表現する。クライアントは個々のオブジェクトと複合オブジェクトを同じように扱える。

- ソース: `src/composite/menu`（メニューとサブメニュー）
- 構造図: [`architectures/composite/composite_arc.drawio`](architectures/composite/composite_arc.drawio)

```mermaid
classDiagram
    class Client
    class Component {
        <<abstract>>
        +operation()
        +add(Component)
        +remove(Component)
        +getChild(int)
    }
    class Leaf {
        +operation()
    }
    class Composite {
        +operation()
        +add(Component)
        +remove(Component)
        +getChild(int)
    }
    Client ..> Component
    Component <|-- Leaf
    Component <|-- Composite
    Composite o--> Component : children
```

## 11. State

**意図**: オブジェクトの内部状態が変化したときに、振る舞いを変える。まるでクラスが変わったように見える。

- ソース: `src/state/`
  - `gumball` : 状態を `if` 文で管理する最初の実装
  - `gumballstate` : State パターンでリファクタリング
  - `gumballstatewinner` : 「当たり」の状態を追加
- 構造図: [`architectures/state/state_arc.drawio`](architectures/state/state_arc.drawio)

```mermaid
classDiagram
    class Context {
        +request()
    }
    class State {
        <<interface>>
        +handle()
    }
    class ConcreteStateA {
        +handle()
    }
    class ConcreteStateB {
        +handle()
    }
    Context --> State : state
    State <|.. ConcreteStateA
    State <|.. ConcreteStateB
    note for Context "request() {\n  state.handle();\n}"
```

## 12. Proxy

**意図**: 他のオブジェクトへのアクセスを制御するために、そのオブジェクトの代理（プレースホルダ）を提供する。

- ソース: `src/proxy/`
  - `gumball` : リモートプロキシ（RMI）
  - `virtualproxy` : 仮想プロキシ（画像の遅延ロード）
  - `javaproxy` : 動的プロキシ（`java.lang.reflect.Proxy`）
- 構造図: [proxy](architectures/proxy/proxy_arc.drawio) / [dynamic proxy](architectures/proxy/dynamic_proxy_arc.drawio)

```mermaid
classDiagram
    class Subject {
        <<interface>>
        +request()
    }
    class RealSubject {
        +request()
    }
    class Proxy {
        +request()
    }
    Subject <|.. RealSubject
    Subject <|.. Proxy
    Proxy --> RealSubject : subject
```

### 動的プロキシ

`Proxy` クラスは Java が実行時に生成し、`Subject` インターフェースの全メソッドを実装します。開発者は `InvocationHandler` を実装し、`Proxy` で呼び出されたメソッドがすべてそこへ渡されます。`InvocationHandler` が `RealSubject` へのアクセスを制御します。

```mermaid
classDiagram
    class Subject {
        <<interface>>
        +request()
    }
    class RealSubject {
        +request()
    }
    class Proxy {
        Java が生成
        +request()
    }
    class InvocationHandler {
        <<interface>>
        +invoke()
    }
    class MyInvocationHandler {
        +invoke()
    }
    Subject <|.. RealSubject
    Subject <|.. Proxy
    InvocationHandler <|.. MyInvocationHandler
    Proxy --> InvocationHandler
    MyInvocationHandler --> RealSubject
```

## 13. 複合パターン（Compound）

複数のパターンを組み合わせた例です。

- ソース: `src/compound/`
  - `combining` : アヒルシミュレータに、Adapter → Decorator → Composite → Abstract Factory → Observer を順に追加していく（段階ごとにサブディレクトリを分けています）
  - `combined/djmvc` : DJ ビートボックス。Model-View-Controller（Observer + Strategy + Composite）
- 構造図: [`architectures/compound/combining/duck_simulator_arc.drawio`](architectures/compound/combining/duck_simulator_arc.drawio)

| パターン | 登場するクラス |
|---------|---------------|
| Adapter | `GooseAdapter`（`Goose` を `Quackable` に適合） |
| Decorator | `QuackCounter`（鳴いた回数を数える） |
| Composite | `Flock`（アヒルの群れ） |
| Abstract Factory | `AbstractDuckFactory`, `DuckFactory`, `CountingDuckFactory` |
| Observer | `Observer`, `QuackObservable`, `Observable`, `Quackologist` |

```mermaid
classDiagram
    class QuackObservable {
        <<interface>>
        +registerObserver(Observer)
        +notifyObservers()
    }
    class Quackable {
        <<interface>>
        +quack()
    }
    class Observer {
        <<interface>>
        +update(QuackObservable)
    }
    class Observable {
        -observers: List
        -duck: QuackObservable
        +registerObserver(Observer)
        +notifyObservers()
    }
    class MallardDuck
    class RedheadDuck
    class DuckCall
    class RubberDuck
    class GooseAdapter {
        -goose: Goose
        +quack()
    }
    class Flock {
        -ducks: List
        +add(Quackable)
        +quack()
    }
    class QuackCounter {
        -duck: Quackable
        +getQuacks()$
        +quack()
    }
    class Quackologist {
        +update(QuackObservable)
    }
    class AbstractDuckFactory {
        <<abstract>>
        +createMallardDuck()*
        +createRedheadDuck()*
        +createDuckCall()*
        +createRubberDuck()*
    }
    class DuckFactory
    class CountingDuckFactory
    class DuckSimulator

    QuackObservable <|-- Quackable
    QuackObservable <|.. Observable
    Observable --> QuackObservable
    Observer <|.. Quackologist
    Quackable <|.. MallardDuck
    Quackable <|.. RedheadDuck
    Quackable <|.. DuckCall
    Quackable <|.. RubberDuck
    Quackable <|.. GooseAdapter
    Quackable <|.. Flock
    Quackable <|.. QuackCounter
    Flock o--> Quackable
    QuackCounter --> Quackable
    AbstractDuckFactory <|-- DuckFactory
    AbstractDuckFactory <|-- CountingDuckFactory
    CountingDuckFactory ..> QuackCounter : creates
    DuckFactory ..> MallardDuck : creates
    DuckSimulator ..> AbstractDuckFactory
    DuckSimulator ..> Quackable
    DuckSimulator ..> Quackologist
```

---

## 構造図（draw.io）について

`architectures/` の `.drawio` ファイルは [draw.io (diagrams.net)](https://app.diagrams.net/) や VS Code の拡張機能「Draw.io Integration」で開けます。

```text
architectures/
├── adapter/      class_adapter_arc, object_adapter_arc
├── command/      command_arc
├── composite/    composite_arc
├── compound/     combining/duck_simulator_arc
├── facade/       facade_arc
├── iterator/     iterator_arc
├── proxy/        proxy_arc, dynamic_proxy_arc
├── state/        state_arc
└── templatemethod/  template_method_arc
```

## 参考文献

- Eric Freeman, Elisabeth Robson, Bert Bates, Kathy Sierra 著『Head First デザインパターン』オライリー・ジャパン
