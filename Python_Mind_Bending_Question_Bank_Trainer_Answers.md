# Python Mind-Bending Question Bank — Trainer & Hands-On Edition

> A broad, high-depth, hands-on practice bank for Python training from fundamentals through OOP and multiple inheritance. Every question includes a standalone, copy-ready Python block for GitHub, and every section ends with a **Hands-On Lab** with `assert` self-checks.

**Trainer protocol:** Students must predict first, copy/run second, then explain *why* using technical vocabulary, and finally complete each section's **Hands-On Lab**. Some behaviors are explicitly implementation-dependent; teach the portable rule, not CPython quirks.

**Coverage:** print/output, escape sequences, names and object model, identity, types, operators, truthiness, input/conversion, strings, collections, mutation/aliasing, loops, comprehensions, functions, arguments, return/pass, scope/LEGB, closures, iterators/generators, exceptions, modules, files, OOP, methods, inheritance, polymorphism, encapsulation, abstraction, dunder protocols, MRO, diamond problem, conceptual quickfire demos, and 24 coding labs.

**Important:** No question bank can cover literally every edge case of Python or every implementation detail. This collection pairs 328 runnable examples with 24 hands-on coding labs through the beginner-to-OOP syllabus and flags portability traps.


## 1. Print, Output, Escape Sequences, and Formatting


### Q1.

```python
print("A", "B", "C")
print("A", "B", "C", sep="-", end="!")
print("D")
```

**Answer & explanation:**

```text
A B C
A-B-C!D
```
`sep` is inserted between positional objects; `end` is appended after the final object. The second call has no newline because `end="!"`.


### Q2.

```python
print("Python", end="")
print("rocks")
```

**Answer & explanation:**

```text
Pythonrocks
```
`print()` defaults to `end="\n"`. Here the first call suppresses the newline.


### Q3.

```python
print("A\nB")
print("A\tB")
print("A\rB")
```

**Answer & explanation:**

The first contains a line feed (`\n`), the second a tab (`\t`), and the third a carriage return (`\r`). `\r` moves the cursor to the beginning of the current line; what visibly remains depends on the terminal and subsequent output.


### Q4.

```python
x = print("Hello")
print(x)
```

**Answer & explanation:**

```text
Hello
None
```
`print()` writes to standard output and returns `None`; it is not a value-producing function for the printed text.


### Q5.

```python
print(1, 2, 3, sep=None)
print(1, 2, 3, sep="")
```

**Answer & explanation:**

```text
1 2 3
123
```
The first uses the default separator (a space); the second prints `123`. `None` means use the default separator.


### Q6.

```python
print("100%", "complete")
print(f"{25 / 100:.0%}")
```

**Answer & explanation:**

```text
100% complete
25%
```
The first is ordinary text. The second uses an f-string format specifier; `.0%` scales by 100 and displays zero decimal places.


### Q7.

```python
name = "Ada"
print(f"{name=}")
```

**Answer & explanation:**

```text
name='Ada'
```
The debug f-string syntax `name=` displays the expression text, `=`, and its representation.


### Q8.

```python
print("A", end="", flush=True)
```

**Answer & explanation:**

Prints `A` without a newline and asks Python to flush the output buffer immediately. Buffering behavior depends on the destination and environment.


### Q9.

```python
print("one\b two")
```

**Answer & explanation:**

`\b` is the backspace control character. Its visible effect is terminal-dependent; it is not simply a guaranteed deletion of a source-code character.


### Q10.

```python
print(r"C:\new\test")
print("C:\\new\\test")
```

**Answer & explanation:**

```text
C:\new\test
C:\new\test
```
Both print the path with backslashes. A raw string suppresses most escape-sequence interpretation, while the second uses escaped backslashes. Raw strings cannot end in an odd number of backslashes.


### Hands-On Lab 1: Formatted Receipt & CSV Printer

Implement `format_receipt(items)` (using f-string alignment and `.2f`) and `print_csv_row(values)` (using `print` with `sep` and `end`) so all assertions pass.

```python
import io
from contextlib import redirect_stdout


def format_receipt(items):
    # TODO: format each (name, price) line as "{name:<10} ${price:>6.2f}",
    # add a 18-dash separator, and a TOTAL line, joined by "\n"
    raise NotImplementedError


def print_csv_row(values):
    # TODO: print values separated by "," and ending with "!\n"
    raise NotImplementedError


buf = io.StringIO()
with redirect_stdout(buf):
    print_csv_row(["A", "B", "C"])
assert buf.getvalue() == "A,B,C!\n"

receipt = format_receipt([("Pen", 1.5), ("Book", 12.0)])
assert receipt.endswith("TOTAL      $ 13.50")
print("Lab 1 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def format_receipt(items):
    lines = [f"{name:<10} ${price:>6.2f}" for name, price in items]
    total = sum(price for _, price in items)
    lines.append("-" * 18)
    lines.append(f"{'TOTAL':<10} ${total:>6.2f}")
    return "\n".join(lines)


def print_csv_row(values):
    print(*values, sep=",", end="!\n")
```

</details>


## 2. Names, Assignment, Types, Identity, and Memory Model


### Q11.

```python
a = 10
b = a
a = 99
print(a, b)
```

**Answer & explanation:**

```text
99 10
```
Names are bindings to objects. Rebinding `a` does not rebind `b`. Integers are immutable.


### Q12.

```python
a = [1, 2]
b = a
a.append(3)
print(a, b)
```

**Answer & explanation:**

```text
[1, 2, 3] [1, 2, 3]
```
Both names refer to the same list. `append` mutates that object; this is aliasing.


### Q13.

```python
a = [1, 2]
b = a.copy()
a.append(3)
print(a, b, a is b, a == b)
```

**Answer & explanation:**

```text
[1, 2, 3] [1, 2] False False
```
A shallow copy creates a new outer list. `is` checks identity; `==` checks equality.


### Q14.

```python
x = 1000
y = 1000
print(x == y, x is y)
```

**Answer & explanation:**

Equality is `True`; identity is not guaranteed. Do not rely on integer interning or compiler optimizations. Use `==` for numeric value comparison.


### Q15.

```python
a = []
b = []
print(a == b)
print(a is b)
```

**Answer & explanation:**

```text
True
False
```
Two distinct empty lists have equal contents but different identities.


### Q16.

```python
print(type(True))
print(isinstance(True, int))
print(True + True)
```

**Answer & explanation:**

```text
<class 'bool'>
True
2
```
`bool` is a subclass of `int`; `True` and `False` behave numerically as 1 and 0.


### Q17.

```python
x = None
print(x == None)
print(x is None)
```

**Answer & explanation:**

```text
True
True
```
Both are `True` here, but the idiomatic and reliable singleton check is `x is None`. `None` is a singleton object.


### Q18.

```python
x = 5
print(id(x))
x = 6
print(id(x))
```

**Answer & explanation:**

The two identity values are not required to be the same. `id()` identifies an object during its lifetime; reassigning `x` binds it to another object. The numeric IDs are implementation-dependent.


### Q19.

```python
a = 1
b = True
print(a == b, hash(a) == hash(b))
d = {a: "integer", b: "boolean"}
print(d)
```

**Answer & explanation:**

```text
True True
{1: 'boolean'}
```
The equality and hash comparison are both `True`; the dictionary has one key because `1` and `True` compare equal and have equal hashes. The later value replaces the earlier value while retaining the original key object.


### Q20.

```python
x = "hello"
print(x is x)
print(x == x)
```

**Answer & explanation:**

```text
True
True
```
Both are `True`: a name compared with itself refers to the same object and has equal value. This example alone does not teach the distinction; compare separately created objects.


### Q21.

```python
a = 256
b = 256
print(a is b)
```

**Answer & explanation:**

Often `True` in CPython due to integer caching, but identity of equal integers is not a language guarantee. Never use `is` to compare numbers.


### Q22.

```python
x = 10
x = "ten"
print(x, type(x))
```

**Answer & explanation:**

```text
ten <class 'str'>
```
Python is dynamically typed: names can be rebound to objects of different types. Objects themselves have types.


### Hands-On Lab 2: Eliminate Aliasing & Check Singletons

Implement `clone_without_aliasing(nested)` so mutating inner rows of the copy never affects the original, and implement `safe_is_none(value)` using identity check.

```python
def clone_without_aliasing(nested):
    # TODO: return a list of independent row copies
    raise NotImplementedError


def safe_is_none(value):
    # TODO: return True only when value is the None singleton
    raise NotImplementedError


grid = [[1, 2], [3, 4]]
copy_grid = clone_without_aliasing(grid)
copy_grid[0].append(99)
assert grid == [[1, 2], [3, 4]]
assert copy_grid == [[1, 2, 99], [3, 4]]
assert safe_is_none(None) is True
assert safe_is_none(0) is False
print("Lab 2 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def clone_without_aliasing(nested):
    return [row[:] for row in nested]


def safe_is_none(value):
    return value is None
```

</details>


## 3. Operators, Precedence, Truthiness, and Evaluation


### Q23.

```python
print(2 + 3 * 4 ** 2)
```

**Answer & explanation:**

```text
50
```
Exponentiation binds more tightly than multiplication, which binds more tightly than addition: `2 + 3 * 16`.


### Q24.

```python
print(-2 ** 2)
print((-2) ** 2)
```

**Answer & explanation:**

```text
-4
4
```
Exponentiation binds more tightly than unary minus in this expression. Parentheses change the base.


### Q25.

```python
print(7 // 3, -7 // 3, 7 // -3, -7 // -3)
```

**Answer & explanation:**

```text
2 -3 -3 2
```
Floor division rounds toward negative infinity, not toward zero.


### Q26.

```python
print(-7 % 3)
print(7 % -3)
```

**Answer & explanation:**

```text
2
-2
```
Python's remainder has the sign of the divisor. It satisfies `a == (a // b) * b + (a % b)`.


### Q27.

```python
print(10 / 2, 10 // 2, 10 % 2, 10 ** 2)
```

**Answer & explanation:**

```text
5.0 5 0 100
```
True division, floor division, remainder, and exponentiation are distinct operators.


### Q28.

```python
print(2 ** 3 ** 2)
```

**Answer & explanation:**

```text
512
```
Exponentiation is right-associative: `2 ** (3 ** 2)`, not `(2 ** 3) ** 2`.


### Q29.

```python
print(True + True, False * 9, 10 * True)
```

**Answer & explanation:**

```text
2 0 10
```
Booleans are integer subtypes with numeric values 1 and 0.


### Q30.

```python
print(bool([]), bool({}), bool(()), bool(""))
print(bool(" "), bool([0]), bool(-1))
```

**Answer & explanation:**

```text
False False False False
True True True
```
Empty built-in containers and empty strings are falsey; nonempty containers and nonzero numbers are truthy.


### Q31.

```python
print(0 or 99)
print(7 or 99)
print(0 and 99)
print(7 and 99)
```

**Answer & explanation:**

```text
99
7
0
99
```
`and`/`or` return operands, not necessarily Boolean values. They short-circuit.


### Q32.

```python
def left():
    print("L")
    return False
def right():
    print("R")
    return True
print(left() and right())
```

**Answer & explanation:**

```text
L
False
```
`right()` is not called because `and` short-circuits after a falsey left operand.


### Q33.

```python
def left():
    print("L")
    return True
def right():
    print("R")
    return 42
print(left() or right())
```

**Answer & explanation:**

```text
L
True
```
`or` returns the first truthy operand; the second function is not evaluated.


### Q34.

```python
print(1 < 2 < 3)
print(3 < 2 < 1)
print(1 < 2 > 0)
```

**Answer & explanation:**

```text
True
False
True
```
Comparison chaining is equivalent to combined comparisons, with intermediate expressions evaluated only once.


### Q35.

```python
print(not 5 == 5)
print(not 5)
print(5 != 4)
```

**Answer & explanation:**

```text
False
False
True
```
`not` has lower precedence than comparisons. It negates truthiness.


### Q36.

```python
print(1 | 2, 1 & 2, 1 ^ 2)
print(~10)
```

**Answer & explanation:**

```text
3 0 3
-11
```
Bitwise OR, AND, XOR, and complement. Python integers conceptually use an unbounded signed representation; `~n` equals `-n-1`.


### Q37.

```python
print(10 << 1, 10 >> 1)
```

**Answer & explanation:**

```text
20 5
```
Left shift and right shift. For nonnegative integers, shifting left by one is multiplication by 2 and right shift by one is floor division by 2.


### Q38.

```python
x = 5
print(x > 2 and x < 10)
print(2 < x < 10)
```

**Answer & explanation:**

```text
True
True
```
Both are `True`. The second is comparison chaining, not a comparison of `True` with 10.


### Q39.

```python
x = 3
x += 2
print(x)
```

**Answer & explanation:**

```text
5
```
Augmented assignment. For mutable objects, an in-place operation may mutate the object rather than create/rebind as ordinary addition would; behavior depends on the type.


### Q40.

```python
print("ab" * 3)
print([1, 2] * 2)
```

**Answer & explanation:**

```text
ababab
[1, 2, 1, 2]
```
Sequence repetition is overloaded for strings and lists.


### Hands-On Lab 3: Circular Index Wrapping & Truthiness Selector

Use Python's modulo semantics and truthiness rules to implement `wrap_index` and `first_non_empty`.

```python
def wrap_index(index, length):
    # TODO: wrap any positive or negative integer index into 0 .. length-1
    raise NotImplementedError


def first_non_empty(*candidates, fallback="default"):
    # TODO: return the first truthy candidate, or fallback if all are falsey
    raise NotImplementedError


assert wrap_index(-1, 5) == 4
assert wrap_index(7, 5) == 2
assert first_non_empty("", [], 0, "ok", "later") == "ok"
assert first_non_empty("", 0, fallback="none") == "none"
print("Lab 3 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def wrap_index(index, length):
    return index % length


def first_non_empty(*candidates, fallback="default"):
    for item in candidates:
        if item:
            return item
    return fallback
```

</details>


## 4. Input, Conversion, and Numeric Edge Cases


### Q41.

```python
x = input("Number: ")
print(type(x))
```

**Answer & explanation:**

`input()` returns a string, even if the user types digits. Convert explicitly, e.g. `int(x)` or `float(x)`.


### Q42.

```python
print(int("10"))
print(float("10"))
print(str(10))
```

**Answer & explanation:**

```text
10
10.0
10
```
Explicit type conversion creates/converts values where supported.


### Q43.

```python
print(int(3.9))
print(int(-3.9))
```

**Answer & explanation:**

```text
3
-3
```
`int(float_value)` truncates toward zero; it is not floor for negative values.


### Q44.

```python
print(round(2.5), round(3.5), round(4.5))
```

**Answer & explanation:**

```text
2 4 4
```
Python uses round-half-to-even for exact halfway cases (subject to floating-point representation).


### Q45.

```python
print(0.1 + 0.2 == 0.3)
print(0.1 + 0.2)
```

**Answer & explanation:**

```text
False
0.30000000000000004
```
Typically `False` and `0.30000000000000004`. Binary floating-point cannot represent many decimal fractions exactly. Use `Decimal` for decimal arithmetic requiring exact decimal behavior.


### Q46.

```python
print(5.0 == 5)
print(type(5.0), type(5))
```

**Answer & explanation:**

```text
True
<class 'float'> <class 'int'>
```
Different numeric types can compare equal by value.


### Q47.

```python
print(1 / 0)
```

**Answer & explanation:**

Raises `ZeroDivisionError`. The exception interrupts normal flow unless handled.


### Q48.

```python
print(int("3.14"))
```

**Answer & explanation:**

Raises `ValueError`: a decimal-point string is not a valid direct integer literal for `int()`. Use `int(float("3.14"))` if truncation is intended.


### Hands-On Lab 4: Safe Numeric Parsing & Exact Decimal Money Sum

Write `parse_int_safe` (supporting whitespace and float strings like `"3.9"` by truncating) and `exact_decimal_sum` using `Decimal`.

```python
from decimal import Decimal


def parse_int_safe(text, default=None):
    # TODO: strip whitespace, handle decimal strings like "3.9" -> 3,
    # and return default on invalid input
    raise NotImplementedError


def exact_decimal_sum(strings):
    # TODO: sum a list of decimal strings accurately using Decimal
    raise NotImplementedError


assert parse_int_safe(" 42 ") == 42
assert parse_int_safe("3.9") == 3
assert parse_int_safe("abc", default=-1) == -1
assert exact_decimal_sum(["0.1", "0.2"]) == Decimal("0.3")
print("Lab 4 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
from decimal import Decimal


def parse_int_safe(text, default=None):
    try:
        return int(float(text.strip()))
    except (ValueError, AttributeError):
        return default


def exact_decimal_sum(strings):
    return sum((Decimal(s) for s in strings), Decimal("0"))
```

</details>


## 5. Strings: Indexing, Slicing, Immutability, and Methods


### Q49.

```python
s = "Python"
print(s[0], s[-1], s[-6])
```

**Answer & explanation:**

```text
P n P
```
Positive indexing begins at zero; negative indexing counts from the end.


### Q50.

```python
s = "Python"
print(s[1:4], s[:3], s[3:], s[::-1])
```

**Answer & explanation:**

```text
yth Pyt hon nohtyP
```
Slices are start-inclusive, stop-exclusive. A negative step traverses backward.


### Q51.

```python
s = "Python"
print(s[::2], s[::-2])
```

**Answer & explanation:**

```text
Pto nhy
```
The step controls stride; negative step reverses direction.


### Q52.

```python
s = "Python"
s[0] = "J"
```

**Answer & explanation:**

Raises `TypeError`. Strings are immutable. Create a new string or rebind the name instead.


### Q53.

```python
s = "python"
print(s.upper())
print(s)
```

**Answer & explanation:**

```text
PYTHON
python
```
`upper()` returns a new string; it does not mutate the original.


### Q54.

```python
print("banana".replace("a", "o", 2))
```

**Answer & explanation:**

```text
bonona
```
The third argument limits replacements to the first two occurrences.


### Q55.

```python
print("  hi  ".strip())
print("xyxhelloxy".strip("xy"))
```

**Answer & explanation:**

```text
hi
hello
```
`strip(chars)` removes any matching characters from both ends, not a literal substring.


### Q56.

```python
print("a,b,c".split(","))
print("-".join(["a", "b", "c"]))
```

**Answer & explanation:**

```text
['a', 'b', 'c']
a-b-c
```
`split` produces a list; `join` is a string method that joins an iterable of strings.


### Q57.

```python
print("Python".find("th"))
print("Python".find("z"))
```

**Answer & explanation:**

```text
2
-1
```
`find()` returns the starting index or `-1`; `index()` raises `ValueError` when not found.


### Q58.

```python
print("Python".count("P"))
print("aaaa".count("aa"))
```

**Answer & explanation:**

```text
1
2
```
`count` counts non-overlapping occurrences.


### Q59.

```python
s = "Python"
print("P" in s, "z" not in s)
```

**Answer & explanation:**

```text
True True
```
Membership operators test whether an item occurs in a sequence/string/container.


### Q60.

```python
print("5".isdigit())
print("-5".isdigit())
print("²".isdigit())
```

**Answer & explanation:**

```text
True
False
True
```
Unicode digit classifications can be surprising; `isdigit()` is not a substitute for validating a numeric string with a desired grammar.


### Q61.

```python
print("hello".capitalize())
print("hELLO wORLD".title())
```

**Answer & explanation:**

```text
Hello
Hello World
```
Capitalization methods return transformed strings; `.title()` has Unicode and apostrophe-related edge cases.


### Q62.

```python
s = "a\nb"
print(len(s))
```

**Answer & explanation:**

```text
3
```
The length is 3: `a`, newline character (`\n`), and `b`. Escape sequences are single characters after parsing, not two source characters.


### Hands-On Lab 5: Slugifier & Email Masker

Practice string methods, splitting, joining, and slicing without regex.

```python
def normalize_slug(title):
    # TODO: strip whitespace, lowercase, collapse runs of spaces into "-"
    raise NotImplementedError


def mask_email(email):
    # TODO: keep first character of local part + "***@" + domain
    raise NotImplementedError


assert normalize_slug("  Hello   Python World  ") == "hello-python-world"
assert mask_email("ada@example.com") == "a***@example.com"
print("Lab 5 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def normalize_slug(title):
    words = title.strip().lower().split()
    return "-".join(words)


def mask_email(email):
    local, domain = email.split("@", 1)
    visible = local[0] if local else ""
    return f"{visible}***@{domain}"
```

</details>


## 6. Lists, Tuples, Copying, Aliasing, and Nested Structures


### Q63.

```python
a = [1, 2, 3]
print(a[-1])
print(a[1:])
print(a[::-1])
```

**Answer & explanation:**

```text
3
[2, 3]
[3, 2, 1]
```


### Q64.

```python
a = [1, 2]
b = a
a.append(3)
print(a, b)
```

**Answer & explanation:**

```text
[1, 2, 3] [1, 2, 3]
```
Both show `[1, 2, 3]`. The names alias the same mutable object.


### Q65.

```python
a = [1, 2]
b = a + [3]
print(a, b)
```

**Answer & explanation:**

```text
[1, 2] [1, 2, 3]
```
List concatenation creates a new list; `a` is unchanged.


### Q66.

```python
a = [1, 2]
b = a
a += [3]
print(a, b)
```

**Answer & explanation:**

```text
[1, 2, 3] [1, 2, 3]
```
Both show `[1, 2, 3]` for lists: augmented assignment uses in-place addition when supported, mutating the aliased list.


### Q67.

```python
a = [1, 2]
b = a
a = a + [3]
print(a, b)
```

**Answer & explanation:**

```text
[1, 2, 3] [1, 2]
```
Ordinary concatenation creates a new list and rebinds `a`; `b` still references the old list.


### Q68.

```python
a = [[0] * 3] * 3
a[0][0] = 9
print(a)
```

**Answer & explanation:**

```text
[[9, 0, 0], [9, 0, 0], [9, 0, 0]]
```
All rows reference the same inner list. This is aliasing caused by repetition.


### Q69.

```python
a = [[0] * 3 for _ in range(3)]
a[0][0] = 9
print(a)
```

**Answer & explanation:**

```text
[[9, 0, 0], [0, 0, 0], [0, 0, 0]]
```
Each iteration constructs a separate inner list.


### Q70.

```python
a = [1, 2, 3]
print(a.append(4))
print(a)
```

**Answer & explanation:**

```text
None
[1, 2, 3, 4]
```
Mutating list methods such as `append` generally return `None`; they modify the list in place.


### Q71.

```python
a = [3, 1, 2]
b = a.sort()
print(a, b)
```

**Answer & explanation:**

```text
[1, 2, 3] None
```
`sort()` mutates the list and returns `None`; `sorted(a)` returns a new list.


### Q72.

```python
a = [1, 2, 3]
print(a.pop(), a)
```

**Answer & explanation:**

```text
3 [1, 2]
```
`pop()` removes and returns an element. Python evaluates function arguments left-to-right; the list is displayed after mutation.


### Q73.

```python
a = [1, 2, 3]
a.remove(2)
print(a)
```

**Answer & explanation:**

```text
[1, 3]
```
`remove(value)` removes the first matching value; `pop(index)` removes by position and returns it.


### Q74.

```python
t = (1)
print(type(t))
t2 = (1,)
print(type(t2))
```

**Answer & explanation:**

```text
<class 'int'>
<class 'tuple'>
```
The first is `int`; the second is `tuple`. A comma, not parentheses alone, makes a one-element tuple.


### Q75.

```python
a = (1, 2, 3)
b = a
print(a is b)
```

**Answer & explanation:**

```text
True
```
`True`, because both names refer to the same tuple object. Tuples are immutable, but may contain mutable objects.


### Q76.

```python
t = ([1, 2], 3)
t[0].append(9)
print(t)
```

**Answer & explanation:**

```text
([1, 2, 9], 3)
```
The tuple cannot replace its element reference, but the nested list is mutable and can be changed.


### Q77.

```python
a = [1, 2, 3, 4]
a[1:3] = [8, 9, 10]
print(a)
```

**Answer & explanation:**

```text
[1, 8, 9, 10, 4]
```
Slice assignment can replace a range with a different number of elements, changing list length.


### Hands-On Lab 6: Independent Grid & Non-Mutating Sort

Avoid list-repetition aliasing and in-place mutation bugs.

```python
def make_grid(rows, cols, fill=0):
    # TODO: create a rows x cols grid with NO shared row references
    raise NotImplementedError


def sort_copy_and_reverse(items):
    # TODO: return a new descending sorted list without mutating items
    raise NotImplementedError


g = make_grid(3, 3)
g[0][0] = 7
assert g == [[7, 0, 0], [0, 0, 0], [0, 0, 0]]

orig = [3, 1, 4, 2]
assert sort_copy_and_reverse(orig) == [4, 3, 2, 1]
assert orig == [3, 1, 4, 2]
print("Lab 6 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def make_grid(rows, cols, fill=0):
    return [[fill for _ in range(cols)] for _ in range(rows)]


def sort_copy_and_reverse(items):
    return sorted(items)[::-1]
```

</details>


## 7. Dictionaries, Sets, Hashing, and Membership


### Q78.

```python
d = {"a": 1, "a": 2}
print(d)
```

**Answer & explanation:**

```text
{'a': 2}
```
Dictionary keys are unique; the later assignment replaces the earlier value.


### Q79.

```python
d = {True: "T", 1: "one", 1.0: "float"}
print(len(d), d)
```

**Answer & explanation:**

```text
1 {True: 'float'}
```
The length is 1 because these keys compare equal and have equal hashes. The final value is `"float"`; the key object's displayed representation reflects the original key object.


### Q80.

```python
d = {}
d[[1, 2]] = "value"
```

**Answer & explanation:**

Raises `TypeError: unhashable type: 'list'`. Mutable lists are unhashable and cannot be dictionary keys or set elements.


### Q81.

```python
print({1, 2, 2, 3})
```

**Answer & explanation:**

```text
{1, 2, 3}
```
Sets contain unique elements; duplicate insertions are discarded.


### Q82.

```python
print(set("banana"))
```

**Answer & explanation:**

Produces a set of unique characters (`{'b', 'a', 'n'}`). Display order is not guaranteed; do not rely on a particular order.


### Q83.

```python
print(2 in [1, 2, 3])
print("x" in {"x": 10})
```

**Answer & explanation:**

```text
True
True
```
Both are `True`. List membership checks elements; dictionary membership checks keys, not values.


### Q84.

```python
d = {"a": 1}
print(d.get("missing"))
print(d.get("missing", 99))
```

**Answer & explanation:**

```text
None
99
```
`get` avoids `KeyError` and optionally returns a default.


### Q85.

```python
d = {"a": 1}
print(d.setdefault("a", 9))
print(d.setdefault("b", 9))
print(d)
```

**Answer & explanation:**

```text
1
9
{'a': 1, 'b': 9}
```
`setdefault` returns an existing value or inserts and returns the default.


### Q86.

```python
d = {"a": 1, "b": 2}
print(list(d))
print(list(d.values()))
print(list(d.items()))
```

**Answer & explanation:**

```text
['a', 'b']
[1, 2]
[('a', 1), ('b', 2)]
```
Keys, values, and key-value pairs are returned as iterable views; converting to lists shows them. Dictionaries preserve insertion order in modern Python.


### Q87.

```python
a = {1, 2, 3}
b = {3, 4}
print(a | b, a & b, a - b, a ^ b)
```

**Answer & explanation:**

Union `{1, 2, 3, 4}`, intersection `{3}`, difference `{1, 2}`, symmetric difference `{1, 2, 4}`. Set display order is not guaranteed.


### Q88.

```python
s = {1, 2, 3}
print(s.add(4))
print(s)
```

**Answer & explanation:**

```text
None
{1, 2, 3, 4}
```
`add` returns `None` and mutates the set.


### Q89.

```python
d = dict(a=1, b=2)
print(d)
```

**Answer & explanation:**

```text
{'a': 1, 'b': 2}
```
The `dict` constructor accepts keyword arguments with valid identifier names.


### Hands-On Lab 7: Dictionary Inversion & Grouping with `setdefault`

Practice dict comprehensions and safe insertion without `KeyError`.

```python
def invert_unique(mapping):
    # TODO: return a new dict mapping value -> key
    raise NotImplementedError


def group_by_first_letter(words):
    # TODO: group words by lowercase first letter using setdefault
    raise NotImplementedError


assert invert_unique({"a": 1, "b": 2}) == {1: "a", 2: "b"}
assert group_by_first_letter(["ant", "Apple", "bat"]) == {
    "a": ["ant", "Apple"],
    "b": ["bat"],
}
print("Lab 7 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def invert_unique(mapping):
    return {v: k for k, v in mapping.items()}


def group_by_first_letter(words):
    grouped = {}
    for w in words:
        key = w[0].lower()
        grouped.setdefault(key, []).append(w)
    return grouped
```

</details>


## 8. Control Flow, Loops, Loop-Else, and Comprehensions


### Q90.

```python
for i in range(3):
    print(i)
print(i)
```

**Answer & explanation:**

```text
0
1
2
2
```
A `for` loop does not introduce a separate block scope; the loop variable remains bound after iteration if the loop ran.


### Q91.

```python
for i in range(3):
    pass
print(i)
```

**Answer & explanation:**

```text
2
```
Prints `2`. `pass` is a no-op; it does not skip the loop iteration.


### Q92.

```python
for i in range(3):
    if i == 1:
        break
else:
    print("else")
print("done")
```

**Answer & explanation:**

```text
done
```
Only `done` prints. A loop's `else` runs if the loop completes without `break`; it does not mean the `if` condition was false.


### Q93.

```python
for i in range(3):
    continue
    print(i)
print("end")
```

**Answer & explanation:**

```text
end
```
Only `end` prints. `continue` jumps to the next iteration; the print is unreachable in each iteration.


### Q94.

```python
for i in range(3):
    print(i)
else:
    print("normal completion")
```

**Answer & explanation:**

```text
0
1
2
normal completion
```
Prints 0, 1, 2, then `normal completion`. The `else` is attached to the loop, not to an `if`.


### Q95.

```python
print(list(range(5)))
print(list(range(2, 5)))
print(list(range(2, 10, 3)))
print(list(range(5, 0, -1)))
```

**Answer & explanation:**

```text
[0, 1, 2, 3, 4]
[2, 3, 4]
[2, 5, 8]
[5, 4, 3, 2, 1]
```
The stop value is exclusive; step can be negative.


### Q96.

```python
print([x for x in range(5)])
print([x * x for x in range(5)])
```

**Answer & explanation:**

```text
[0, 1, 2, 3, 4]
[0, 1, 4, 9, 16]
```
List comprehensions construct lists by iterating and transforming each item.


### Q97.

```python
print([x for x in range(10) if x % 2 == 0])
```

**Answer & explanation:**

```text
[0, 2, 4, 6, 8]
```
The comprehension filters items using its trailing `if` condition.


### Q98.

```python
print([x if x % 2 == 0 else -x for x in range(5)])
```

**Answer & explanation:**

```text
[0, -1, 2, -3, 4]
```
The conditional expression is placed before the `for`; it chooses the produced value for each iteration (odd numbers like `1` and `3` are negated).


### Q99.

```python
matrix = [[1, 2], [3, 4]]
print([x for row in matrix for x in row])
```

**Answer & explanation:**

```text
[1, 2, 3, 4]
```
Comprehension clauses are nested in the same order as equivalent nested loops.


### Q100.

```python
print(sum(x for x in range(5)))
```

**Answer & explanation:**

```text
10
```
This is a generator expression passed to `sum`; values are produced lazily as consumed.


### Q101.

```python
i = 0
while i < 3:
    print(i)
    i += 1
else:
    print("done")
```

**Answer & explanation:**

```text
0
1
2
done
```
Prints 0, 1, 2, then `done`. The `while` loop's `else` runs after normal termination, not after `break`.


### Q102.

```python
for i in range(3):
    for j in range(2):
        print(i, j)
```

**Answer & explanation:**

```text
0 0
0 1
1 0
1 1
2 0
2 1
```
Six pairs. The inner loop runs fully for each outer iteration.


### Q103.

```python
for i in range(3):
    print(i)
    i = 100
```

**Answer & explanation:**

```text
0
1
2
```
Prints 0, 1, 2. The `for` loop assigns the next value from the iterator at each iteration, overwriting the loop variable's manual assignment.


### Hands-On Lab 8: Loop-Else Search & Nested Matrix Comprehension

Use `for ... else` (or early return) and nested list comprehensions.

```python
def find_first_divisible(nums, divisor):
    # TODO: return the first n in nums divisible by divisor, or None if not found
    raise NotImplementedError


def flatten_even_squares(matrix):
    # TODO: return squares of even numbers from a 2D matrix in one comprehension
    raise NotImplementedError


assert find_first_divisible([3, 5, 12, 15], 4) == 12
assert find_first_divisible([1, 3, 5], 2) is None
assert flatten_even_squares([[1, 2], [3, 4, 5]]) == [4, 16]
print("Lab 8 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def find_first_divisible(nums, divisor):
    for n in nums:
        if n % divisor == 0:
            return n
    else:
        return None


def flatten_even_squares(matrix):
    return [x * x for row in matrix for x in row if x % 2 == 0]
```

</details>


## 9. Functions, Parameters, Return, Pass, and Call Mechanics


### Q104.

```python
def f():
    pass
print(f())
```

**Answer & explanation:**

```text
None
```
A function that reaches its end without `return` implicitly returns `None`. `pass` is a placeholder/no-op.


### Q105.

```python
def f():
    print("Hi")
x = f()
print(x)
```

**Answer & explanation:**

```text
Hi
None
```
Printing and returning are different. `print` displays text; it returns `None`.


### Q106.

```python
def f():
    print("A")
    return
    print("B")
f()
```

**Answer & explanation:**

```text
A
```
Only `A` prints. A bare `return` exits immediately and implicitly returns `None`; the later print is unreachable.


### Q107.

```python
def f():
    return 1
    return 2
print(f())
```

**Answer & explanation:**

```text
1
```
The first return terminates function execution; the second is unreachable.


### Q108.

```python
def f():
    return 10, 20
x = f()
print(x, type(x))
```

**Answer & explanation:**

```text
(10, 20) <class 'tuple'>
```
Multiple comma-separated return expressions are packed into a tuple.


### Q109.

```python
def f(a, b=5):
    return a + b
print(f(2), f(2, 10))
```

**Answer & explanation:**

```text
7 12
```
Default parameters are used when an argument is omitted.


### Q110.

```python
def f(a, b):
    print(a, b)
f(b=2, a=1)
```

**Answer & explanation:**

```text
1 2
```
Keyword arguments bind by parameter name; order can differ.


### Q111.

```python
def f(a, b):
    print(a, b)
f(1, a=2)
```

**Answer & explanation:**

Raises `TypeError`: parameter `a` receives multiple values, one positionally and one by keyword.


### Q112.

```python
def f(a, b, /, c, *, d):
    print(a, b, c, d)
f(1, 2, 3, d=4)
```

**Answer & explanation:**

```text
1 2 3 4
```
Prints `1 2 3 4`. `/` marks positional-only parameters; `*` marks keyword-only parameters.


### Q113.

```python
def f(*args):
    print(args, type(args))
f(1, 2, 3)
```

**Answer & explanation:**

```text
(1, 2, 3) <class 'tuple'>
```
`*args` collects extra positional arguments into a tuple.


### Q114.

```python
def f(**kwargs):
    print(kwargs, type(kwargs))
f(name="A", age=2)
```

**Answer & explanation:**

```text
{'name': 'A', 'age': 2} <class 'dict'>
```
`**kwargs` collects extra keyword arguments into a dictionary.


### Q115.

```python
def f(a, *args, **kwargs):
    print(a, args, kwargs)
f(1, 2, 3, x=4)
```

**Answer & explanation:**

```text
1 (2, 3) {'x': 4}
```
Positional arguments bind first, extra positional values become `args`, extra keywords become `kwargs`.


### Q116.

```python
def f(x=[]):
    x.append(1)
    return x
print(f())
print(f())
print(f())
```

**Answer & explanation:**

```text
[1]
[1, 1]
[1, 1, 1]
```
Default argument objects are evaluated once when the function is defined and reused. This mutable-default trap is why `None` is commonly used as a sentinel.


### Q117.

```python
def f(x=None):
    if x is None:
        x = []
    x.append(1)
    return x
print(f(), f())
```

**Answer & explanation:**

```text
[1] [1]
```
Each call creates a fresh list, so both results are `[1]`. The `None` sentinel avoids sharing a mutable default.


### Q118.

```python
def outer():
    return
print(outer())
```

**Answer & explanation:**

```text
None
```
Bare return and implicit return both produce `None`.


### Q119.

```python
def f():
    return print("X")
print(f())
```

**Answer & explanation:**

```text
X
None
```
The return value of `print()` is returned from `f`; it is `None`.


### Q120.

```python
def f(x):
    x = x + 1
n = 10
f(n)
print(n)
```

**Answer & explanation:**

```text
10
```
Rebinding the local parameter `x` does not change the caller's integer object or name. Python passes object references (often described as call-by-sharing).


### Q121.

```python
def f(x):
    x.append(9)
a = [1]
f(a)
print(a)
```

**Answer & explanation:**

```text
[1, 9]
```
The parameter refers to the same mutable list, so mutation is visible to the caller.


### Q122.

```python
def f():
    print("inside")
print("outside")
f()
```

**Answer & explanation:**

```text
outside
inside
```
Prints `outside` then `inside`. A function body executes when called, not when its `def` statement is evaluated (the `def` creates/binds the function object).


### Hands-On Lab 9: Sentinel Defaults & Positional/Keyword-Only APIs

Fix the mutable default bug and design a clean parameter signature using `/`, `*`, and `**extra`.

```python
def append_tag(tag, tags=None):
    # TODO: safely append tag to tags (creating a new list when tags is None)
    raise NotImplementedError


def build_profile(name, /, role="student", *, active=True, **extra):
    # TODO: return dict combining name, role, active, and any extra fields
    raise NotImplementedError


a = append_tag("python")
b = append_tag("oop")
assert a == ["python"] and b == ["oop"]
assert build_profile("Ada", active=False, level=2) == {
    "name": "Ada",
    "role": "student",
    "active": False,
    "level": 2,
}
print("Lab 9 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def append_tag(tag, tags=None):
    if tags is None:
        tags = []
    tags.append(tag)
    return tags


def build_profile(name, /, role="student", *, active=True, **extra):
    return {"name": name, "role": role, "active": active, **extra}
```

</details>


## 10. Scope, LEGB, Closures, and Function Objects


### Q123.

```python
x = 10
def f():
    x = 20
    print(x)
f()
print(x)
```

**Answer & explanation:**

```text
20
10
```
The local name shadows the global name; assignments inside a function create local bindings unless declared otherwise.


### Q124.

```python
x = 10
def f():
    global x
    x = 20
f()
print(x)
```

**Answer & explanation:**

```text
20
```
`global` declares that assignment refers to the module-level binding.


### Q125.

```python
def outer():
    x = "outer"
    def inner():
        x = "inner"
        print(x)
    inner()
outer()
```

**Answer & explanation:**

```text
inner
```
The innermost local binding is found first under LEGB name resolution.


### Q126.

```python
x = "global"
def outer():
    x = "enclosing"
    def inner():
        print(x)
    inner()
outer()
```

**Answer & explanation:**

```text
enclosing
```
The `inner` function resolves `x` in the enclosing function scope before global scope.


### Q127.

```python
x = "global"
def outer():
    def inner():
        print(x)
    inner()
outer()
```

**Answer & explanation:**

```text
global
```
No local or enclosing binding is found, so Python looks in the global namespace, then built-ins.


### Q128.

```python
def outer():
    x = 10
    def inner():
        return x
    return inner
f = outer()
print(f())
```

**Answer & explanation:**

```text
10
```
The returned inner function retains access to its enclosing lexical environment: a closure.


### Q129.

```python
def outer():
    x = 10
    def inner():
        return x
    x = 99
    return inner
print(outer()())
```

**Answer & explanation:**

```text
99
```
The closure captures access to the binding, not a frozen snapshot of the value at the moment `inner` was defined.


### Q130.

```python
def make_funcs():
    return [lambda: i for i in range(3)]
fs = make_funcs()
print([f() for f in fs])
```

**Answer & explanation:**

```text
[2, 2, 2]
```
The lambdas capture the same enclosing variable `i` and look it up when called (late binding).


### Q131.

```python
def make_funcs():
    return [lambda i=i: i for i in range(3)]
fs = make_funcs()
print([f() for f in fs])
```

**Answer & explanation:**

```text
[0, 1, 2]
```
The default argument captures each current value at function creation time.


### Q132.

```python
def f():
    print(len)
f()
```

**Answer & explanation:**

```text
<built-in function len>
```
Displays the built-in `len` function object. Name lookup reaches the built-in namespace after local, enclosing, and global scopes.


### Q133.

```python
def hello():
    return "Hi"
x = hello
print(x())
print(hello is x)
```

**Answer & explanation:**

```text
Hi
True
```
Functions are first-class objects; assigning a function name to another name does not call or copy it.


### Q134.

```python
def run(func):
    return func()
def hello():
    return 42
print(run(hello))
```

**Answer & explanation:**

```text
42
```
A function is passed as an argument and invoked inside another function: higher-order function behavior.


### Hands-On Lab 10: Fixing Late Binding & Stateful Closures

Avoid the loop-closure late-binding trap and build a closure-based counter with `nonlocal`.

```python
def make_multipliers(factors):
    # TODO: return a list of functions fn(x) returning x * f for each f in factors
    raise NotImplementedError


def make_counter(start=0):
    # TODO: return a closure inc(step=1) that updates and returns count
    raise NotImplementedError


fns = make_multipliers([2, 3, 5])
assert [fn(10) for fn in fns] == [20, 30, 50]

c = make_counter(10)
assert c() == 11 and c(4) == 15
print("Lab 10 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def make_multipliers(factors):
    return [lambda x, f=f: x * f for f in factors]


def make_counter(start=0):
    count = start

    def inc(step=1):
        nonlocal count
        count += step
        return count

    return inc
```

</details>


## 11. Iterables, Iterators, Generators, and Lazy Evaluation


### Q135.

```python
r = range(1000000000)
print(type(r))
print(r[999999999])
```

**Answer & explanation:**

```text
<class 'range'>
999999999
```
The type is `range`; the indexed value is `999999999`. `range` represents a sequence compactly rather than storing a billion integers in a list.


### Q136.

```python
a = [x * x for x in range(3)]
b = (x * x for x in range(3))
print(a)
print(b)
```

**Answer & explanation:**

The list prints `[0, 1, 4]`; the generator expression prints `<generator object ...>`. The list is eager; the generator is lazy.


### Q137.

```python
g = (x for x in range(3))
print(next(g))
print(next(g))
print(next(g))
```

**Answer & explanation:**

```text
0
1
2
```
`next()` requests the next value from the iterator.


### Q138.

```python
g = (x for x in range(2))
print(list(g))
print(list(g))
```

**Answer & explanation:**

```text
[0, 1]
[]
```
An iterator is consumed. Once exhausted, it does not restart itself.


### Q139.

```python
a = [1, 2, 3]
print(iter(a) is a)
```

**Answer & explanation:**

```text
False
```
`False`. A list is iterable but is not itself its iterator. `iter(list)` creates a list iterator.


### Q140.

```python
it = iter([1, 2])
print(next(it))
print(next(it))
print(next(it))
```

**Answer & explanation:**

The first two calls return `1` and `2`; the third raises `StopIteration`, the signal that an iterator is exhausted.


### Q141.

```python
def g():
    yield 1
    yield 2
x = g()
print(type(x))
```

**Answer & explanation:**

```text
<class 'generator'>
```
A generator function call returns a generator object; its body does not run fully at call time.


### Q142.

```python
def g():
    print("A")
    yield 1
    print("B")
    yield 2
x = g()
print("created")
print(next(x))
print(next(x))
```

**Answer & explanation:**

```text
created
A
1
B
2
```
Generator execution begins when values are requested and pauses at each `yield`.


### Q143.

```python
def g():
    yield 1
    return 9
x = g()
print(next(x))
print(next(x))
```

**Answer & explanation:**

First call returns `1`; second raises `StopIteration: 9` (whose `.value` is `9`). A `return` ends a generator; it is not another yielded item.


### Q144.

```python
print(list(zip([1, 2, 3], ["a", "b"])))
```

**Answer & explanation:**

```text
[(1, 'a'), (2, 'b')]
```
`zip` stops at the shortest iterable by default. Newer Python versions provide `strict=True` to detect unequal lengths.


### Q145.

```python
print(list(enumerate(["a", "b"], start=5)))
```

**Answer & explanation:**

```text
[(5, 'a'), (6, 'b')]
```
`enumerate` yields index-item pairs.


### Q146.

```python
print(list(map(str, [1, 2, 3])))
print(list(filter(None, [0, 1, "", "x"])))
```

**Answer & explanation:**

```text
['1', '2', '3']
[1, 'x']
```
`map` applies a function; `filter` retains items whose predicate is truthy. Passing `None` uses each item itself as the predicate.


### Hands-On Lab 11: Lazy Generator `chunked`

Build a lazy generator `chunked(iterable, size)` that works on any iterable (including other generators), not just lists.

```python
def chunked(iterable, size):
    # TODO: validate size > 0, then lazily yield lists of up to `size` items
    raise NotImplementedError


assert list(chunked(range(5), 2)) == [[0, 1], [2, 3], [4]]
assert list(chunked([], 3)) == []
print("Lab 11 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def chunked(iterable, size):
    if size <= 0:
        raise ValueError("size must be positive")
    it = iter(iterable)
    while True:
        chunk = []
        for _ in range(size):
            try:
                chunk.append(next(it))
            except StopIteration:
                break
        if not chunk:
            break
        yield chunk
```

</details>


## 12. Exceptions, Error Handling, and Control Flow


### Q147.

```python
try:
    print("A")
    1 / 0
    print("B")
except ZeroDivisionError:
    print("C")
finally:
    print("D")
```

**Answer & explanation:**

```text
A
C
D
```
An exception interrupts the try block; the matching handler runs; `finally` runs as cleanup in ordinary control flow.


### Q148.

```python
try:
    int("abc")
except ValueError:
    print("bad")
except Exception:
    print("other")
```

**Answer & explanation:**

```text
bad
```
The specific matching handler is selected before the broad `Exception` handler.


### Q149.

```python
try:
    print("try")
except Exception:
    print("except")
else:
    print("else")
finally:
    print("finally")
```

**Answer & explanation:**

```text
try
else
finally
```
`else` runs if no exception occurs in the `try` suite; `finally` runs regardless of ordinary outcome.


### Q150.

```python
try:
    1 / 0
except ZeroDivisionError:
    pass
print("continues")
```

**Answer & explanation:**

```text
continues
```
The exception is handled; `pass` performs no action.


### Q151.

```python
raise ValueError("bad input")
```

**Answer & explanation:**

Raises a `ValueError` with the supplied message. `raise` explicitly initiates exception handling/control flow.


### Q152.

```python
try:
    raise ValueError("x")
except ValueError as e:
    print(type(e).__name__, str(e))
```

**Answer & explanation:**

```text
ValueError x
```
`as e` binds the exception instance; `type(e).__name__` gives the class name and `str(e)` gives its message.


### Q153.

```python
try:
    print(1)
finally:
    print(2)
```

**Answer & explanation:**

```text
1
2
```
`finally` is used for cleanup and runs when control leaves the try construct, including via return or exception, subject to process termination/system-level interruptions.


### Q154.

```python
def f():
    try:
        return "try"
    finally:
        return "finally"
print(f())
```

**Answer & explanation:**

```text
finally
```
A return in `finally` overrides a pending return. This is generally discouraged because it can suppress exceptions and confuse control flow.


### Q155.

```python
try:
    {}["x"]
except KeyError:
    print("missing")
```

**Answer & explanation:**

```text
missing
```
Dictionary indexing for a missing key raises `KeyError`; `.get()` is an alternative when a missing key is expected.


### Q156.

```python
try:
    print("x")
except Exception:
    print("caught")
else:
    print("success")
```

**Answer & explanation:**

```text
x
success
```
The `else` suite runs only if no exception was raised in the try suite.


### Hands-On Lab 12: Defensive Divider & Validator

Practice `try / except / else` and explicit `raise ValueError`.

```python
def safe_divide(a, b):
    # TODO: divide a by b; return None on ZeroDivisionError or TypeError
    raise NotImplementedError


def parse_positive_int(raw):
    # TODO: convert raw to int; raise ValueError if <= 0
    raise NotImplementedError


assert safe_divide(10, 2) == 5.0
assert safe_divide(10, 0) is None
assert safe_divide("10", 2) is None
assert parse_positive_int("7") == 7
try:
    parse_positive_int("-3")
    assert False, "Expected ValueError"
except ValueError:
    pass
print("Lab 12 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def safe_divide(a, b):
    try:
        result = a / b
    except (ZeroDivisionError, TypeError):
        return None
    else:
        return result


def parse_positive_int(raw):
    val = int(raw)
    if val <= 0:
        raise ValueError("Must be positive")
    return val
```

</details>


## 13. Modules, Imports, and Basic Runtime Introspection


### Q157.

```python
import math
print(math.sqrt(16))
```

**Answer & explanation:**

```text
4.0
```
Importing a module binds its module object to a name; `math.sqrt` accesses an attribute.


### Q158.

```python
from math import sqrt
print(sqrt(16))
```

**Answer & explanation:**

```text
4.0
```
This binds the imported function name directly in the current namespace.


### Q159.

```python
import math as m
print(m.pi)
```

**Answer & explanation:**

```text
3.141592653589793
```
Displays the value of pi using an alias. `as` binds the imported module to a different local name.


### Q160.

```python
print(__name__)
```

**Answer & explanation:**

```text
__main__
```
When run as the main script, typically `__main__`; when imported, the module's name. It is commonly used for the main guard.


### Q161.

```python
if __name__ == "__main__":
    print("run directly")
```

**Answer & explanation:**

```text
run directly
```
The block runs when the file is executed as the main program, not when imported as a module under another name.


### Q162.

```python
print(dir(str)[:5])
```

**Answer & explanation:**

The exact list and ordering are implementation-dependent. `dir()` provides a list of names/attributes; slicing its output is not a stable way to inspect a particular API.


### Q163.

```python
print(type(42))
print(type("x"))
print(isinstance(True, int))
```

**Answer & explanation:**

```text
<class 'int'>
<class 'str'>
True
```
`type` reports an object's type; `isinstance` also respects inheritance relationships.


### Q164.

```python
print(hasattr("abc", "upper"))
print(getattr("abc", "upper")())
```

**Answer & explanation:**

```text
True
ABC
```
`hasattr` checks for an attribute; `getattr` retrieves it, optionally with a default.


### Hands-On Lab 13: Geometry Module Helper & Dynamic Dispatch

Use `math` and `getattr`/`callable` safely.

```python
import math


def circle_stats(radius):
    # TODO: return {"area": ..., "circumference": ...} rounded to 2 decimals
    raise NotImplementedError


def call_if_present(obj, method_name, *args):
    # TODO: look up method_name via getattr; call it if callable, else return None
    raise NotImplementedError


assert circle_stats(1) == {"area": 3.14, "circumference": 6.28}
assert call_if_present("hello", "upper") == "HELLO"
assert call_if_present("hello", "missing_method") is None
print("Lab 13 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
import math


def circle_stats(radius):
    return {
        "area": round(math.pi * radius ** 2, 2),
        "circumference": round(2 * math.pi * radius, 2),
    }


def call_if_present(obj, method_name, *args):
    fn = getattr(obj, method_name, None)
    if callable(fn):
        return fn(*args)
    return None
```

</details>


## 14. Files, Context Managers, and Resource Handling


### Q165.

```python
f = open("demo.txt", "w", encoding="utf-8")
f.write("Hello")
f.close()
print(f.closed)
```

**Answer & explanation:**

```text
True
```
Creates/overwrites a file and writes text. `close()` flushes and releases the file resource. Prefer a `with` statement for reliable cleanup.


### Q166.

```python
with open("demo.txt", "w", encoding="utf-8") as f:
    f.write("Hi")
print(f.closed)
```

**Answer & explanation:**

```text
True
```
`True` after leaving the block. The context manager closes the file when the block exits.


### Q167.

```python
with open("demo.txt", "w", encoding="utf-8") as f:
    f.write("A")
    f.write("B")
with open("demo.txt", "r", encoding="utf-8") as f:
    print(f.read())
```

**Answer & explanation:**

```text
AB
```
The file contains `AB`, not two separate lines. `write` does not automatically append a newline.


### Q168.

```python
with open("demo.txt", "w", encoding="utf-8") as f:
    f.write("one\ntwo")
with open("demo.txt", "r", encoding="utf-8") as f:
    print(f.read())
```

**Answer & explanation:**

```text
one
two
```
Prints two lines: `one` and `two`. The `\n` newline is written and interpreted as a line break when read.


### Q169.

```python
with open("demo.txt", "w", encoding="utf-8") as f:
    f.write("one\ntwo\n")
with open("demo.txt", "r", encoding="utf-8") as f:
    print(repr(f.readline()))
```

**Answer & explanation:**

```text
'one\n'
```
Reads one line. If the file line ends with a newline, `readline()` includes it; `print(f.readline())` without `repr()` adds another newline, producing a blank line.


### Q170.

```python
with open("demo.txt", "w", encoding="utf-8") as f:
    f.write("one\ntwo\n")
with open("demo.txt", "r", encoding="utf-8") as f:
    print(list(f))
```

**Answer & explanation:**

```text
['one\n', 'two\n']
```
A list of lines, where each line string includes its trailing newline character. Iterating over a file is memory-efficient compared with reading all text at once.


### Q171.

```python
with open("demo.txt", "w", encoding="utf-8") as f:
    f.write("old-")
with open("demo.txt", "a", encoding="utf-8") as f:
    f.write("new")
with open("demo.txt", "r", encoding="utf-8") as f:
    print(f.read())
```

**Answer & explanation:**

```text
old-new
```
Append mode writes at the end of an existing file or creates it if absent. It does not truncate existing content.


### Q172.

```python
with open("demo.txt", "w", encoding="utf-8") as f:
    f.write("important data")
with open("demo.txt", "w", encoding="utf-8") as f:
    pass
with open("demo.txt", "r", encoding="utf-8") as f:
    print(repr(f.read()))
```

**Answer & explanation:**

```text
''
```
Opening in `"w"` mode truncates an existing file immediately, even if no data is written. This is a common destructive-file-operation trap.


### Hands-On Lab 14: Log Appender & Non-Empty Line Counter

Use `with open(...)` and `tempfile.TemporaryDirectory` to practice safe file appending and streaming reads.

```python
from pathlib import Path
import tempfile


def count_nonempty_lines(filepath):
    # TODO: count lines that are not empty/whitespace-only using a with block
    raise NotImplementedError


def append_log_entry(filepath, message):
    # TODO: append message + "\n" without erasing existing file contents
    raise NotImplementedError


with tempfile.TemporaryDirectory() as tmp:
    p = Path(tmp) / "lab.log"
    append_log_entry(p, "started")
    append_log_entry(p, "   ")
    append_log_entry(p, "finished")
    assert count_nonempty_lines(p) == 2
print("Lab 14 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def count_nonempty_lines(filepath):
    with open(filepath, "r", encoding="utf-8") as f:
        return sum(1 for line in f if line.strip())


def append_log_entry(filepath, message):
    with open(filepath, "a", encoding="utf-8") as f:
        f.write(message + "\n")
```

</details>


## 15. OOP Foundations: Classes, Objects, Attributes, and Methods


### Q173.

```python
class Dog:
    pass
d = Dog()
print(type(d))
```

**Answer & explanation:**

The object is an instance of `Dog`; `type(d)` reports `<class '__main__.Dog'>`. A class defines a type/blueprint; calling it creates an instance.


### Q174.

```python
class A:
    x = 10
a = A()
b = A()
print(a.x, b.x, A.x)
```

**Answer & explanation:**

```text
10 10 10
```
`x` is a class attribute accessible through the class or instances.


### Q175.

```python
class A:
    x = 10
a = A()
a.x = 20
print(a.x, A.x)
```

**Answer & explanation:**

```text
20 10
```
Assigning `a.x` creates/sets an instance attribute that shadows the class attribute; it does not modify `A.x`.


### Q176.

```python
class A:
    x = []
a = A()
b = A()
a.x.append(1)
print(a.x, b.x)
```

**Answer & explanation:**

```text
[1] [1]
```
Both display `[1]`. The class attribute is one shared mutable object accessed by both instances. Avoid mutable class attributes when per-instance state is intended.


### Q177.

```python
class A:
    def __init__(self, x):
        self.x = x
a = A(5)
print(a.x)
```

**Answer & explanation:**

```text
5
```
`__init__` initializes an instance after it is created. `self` conventionally refers to the current instance.


### Q178.

```python
class A:
    def __init__(self):
        print("init")
a = A()
```

**Answer & explanation:**

```text
init
```
Calling the class creates an instance and initialization is invoked as part of that process. Technically `__new__` creates the object and `__init__` initializes it.


### Q179.

```python
class A:
    def hello(self):
        print("hi")
A.hello()
```

**Answer & explanation:**

Raises `TypeError` because the instance method expects its instance argument (`self`) and no instance was supplied. Calling `A().hello()` works.


### Q180.

```python
class A:
    def hello(self):
        print(self)
a = A()
a.hello()
```

**Answer & explanation:**

Prints a representation of the instance. Accessing a function through an instance creates a bound method that supplies the instance as the first argument automatically.


### Q181.

```python
class A:
    def f(self):
        return "instance"
    @classmethod
    def g(cls):
        return "class"
    @staticmethod
    def h():
        return "static"
print(A().f(), A.g(), A.h())
```

**Answer & explanation:**

```text
instance class static
```
Instance methods receive the instance; class methods receive the class; static methods receive neither automatically.


### Q182.

```python
class A:
    x = 1
a = A()
print(a.__dict__)
```

**Answer & explanation:**

```text
{}
```
Typically `{}` before instance attributes are assigned. Instance `__dict__` stores attributes on that instance; class attributes live in the class namespace.


### Q183.

```python
class A:
    def __init__(self):
        self.x = 1
a = A()
print(a.__dict__, A.__dict__.get("x"))
```

**Answer & explanation:**

```text
{'x': 1} None
```
The instance dictionary contains `'x': 1`; the class does not have a class attribute named `x`, so lookup returns `None` from `.get`.


### Q184.

```python
class A:
    pass
a = A()
b = A()
print(a == b, a is b)
```

**Answer & explanation:**

```text
False False
```
Both are `False` by default. Unless a class customizes equality, object equality behaves like identity comparison.


### Q185.

```python
class A:
    pass
a = A()
print(isinstance(a, A), issubclass(A, object))
```

**Answer & explanation:**

```text
True True
```
Both are `True` in modern Python: `isinstance` checks an instance relationship; `issubclass` checks class inheritance.


### Hands-On Lab 15: Build a `BankAccount` Class (No Shared Mutable State)

Design `BankAccount` with a class attribute `bank_name = "PyBank"`, per-instance `balance` and `history`, and `deposit(amount)` validation.

```python
class BankAccount:
    # TODO: add class attribute bank_name = "PyBank",
    # __init__(self, owner, balance=0) with independent self.history = [],
    # and deposit(self, amount) validating amount > 0
    pass


a1 = BankAccount("Ada", 100)
a2 = BankAccount("Bob")
a1.deposit(50)
assert a1.balance == 150 and a2.balance == 0
assert len(a1.history) == 1 and len(a2.history) == 0
print("Lab 15 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
class BankAccount:
    bank_name = "PyBank"

    def __init__(self, owner, balance=0):
        self.owner = owner
        self.balance = balance
        self.history = []

    def deposit(self, amount):
        if amount <= 0:
            raise ValueError("Deposit must be positive")
        self.balance += amount
        self.history.append(("deposit", amount))
        return self.balance
```

</details>


## 16. OOP: Inheritance, Overriding, Polymorphism, and super()


### Q186.

```python
class Parent:
    def hello(self):
        print("parent")
class Child(Parent):
    pass
Child().hello()
```

**Answer & explanation:**

```text
parent
```
Child inherits the parent's method.


### Q187.

```python
class Parent:
    def show(self):
        print("P")
class Child(Parent):
    def show(self):
        print("C")
Child().show()
```

**Answer & explanation:**

```text
C
```
The child overrides the inherited method; attribute lookup finds the child implementation first.


### Q188.

```python
class P:
    def show(self):
        print("P")
class C(P):
    def show(self):
        super().show()
        print("C")
C().show()
```

**Answer & explanation:**

```text
P
C
```
`super()` delegates method lookup to the next class in the MRO, rather than simply hard-coding the parent class.


### Q189.

```python
class A:
    def f(self):
        print("A")
class B(A):
    def f(self):
        print("B")
class C(B):
    pass
C().f()
```

**Answer & explanation:**

```text
B
```
Method lookup follows the class's MRO: C, B, A, object.


### Q190.

```python
class A: pass
class B: pass
class C(A, B): pass
print(C.__mro__)
```

**Answer & explanation:**

The MRO is `C, A, B, object`. Multiple inheritance lookup follows Python's C3 linearization algorithm.


### Q191.

```python
class A:
    def f(self): print("A")
class B(A):
    def f(self): print("B")
class C(A):
    def f(self): print("C")
class D(B, C):
    pass
D().f()
print(D.__mro__)
```

**Answer & explanation:**

`D().f()` prints `B`. MRO is `D, B, C, A, object`. The shared ancestor `A` is visited once in the linearized order.


### Q192.

```python
class A:
    def f(self): print("A")
class B(A):
    def f(self): print("B"); super().f()
class C(A):
    def f(self): print("C"); super().f()
class D(B, C):
    def f(self): print("D"); super().f()
D().f()
```

**Answer & explanation:**

```text
D
B
C
A
```
Cooperative `super()` calls follow the MRO: D -> B -> C -> A, not a simple fixed-parent path.


### Q193.

```python
class A: pass
class B(A): pass
class C(A): pass
class D(B, C): pass
print(D.mro())
```

**Answer & explanation:**

MRO: `D, B, C, A, object`. This is the classic diamond inheritance shape; Python's MRO avoids visiting the shared base multiple times.


### Q194.

```python
class A: pass
class B: pass
class X(A, B): pass
class Y(B, A): pass
class Z(X, Y): pass
```

**Answer & explanation:**

Raises `TypeError` due to an inconsistent MRO. `X` requires `A` before `B` while `Y` requires `B` before `A`; no valid linearization can satisfy both constraints.


### Q195.

```python
class Animal:
    def speak(self): return "..."
class Dog(Animal):
    def speak(self): return "woof"
class Cat(Animal):
    def speak(self): return "meow"
for animal in [Dog(), Cat()]:
    print(animal.speak())
```

**Answer & explanation:**

```text
woof
meow
```
Polymorphism lets code call the same interface while objects provide different implementations.


### Q196.

```python
class A:
    def __init__(self):
        print("A")
class B(A):
    def __init__(self):
        print("B")
B()
```

**Answer & explanation:**

```text
B
```
Prints only `B`. An overridden initializer does not automatically call the parent's initializer. Add `super().__init__()` when parent initialization is required.


### Q197.

```python
class A:
    def __init__(self):
        self.x = 1
class B(A):
    def __init__(self):
        super().__init__()
        self.y = 2
b = B()
print(b.x, b.y)
```

**Answer & explanation:**

```text
1 2
```
`super().__init__()` invokes the next initializer in the MRO and establishes the parent's instance state.


### Q198.

```python
class A:
    def f(self): return "A"
class B(A):
    pass
b = B()
print(B.f(b))
print(b.f())
```

**Answer & explanation:**

```text
A
A
```
Both return `A`. Explicit class invocation supplies the instance manually; bound-method access supplies it automatically.


### Q199.

```python
class A:
    def f(self): return "A"
class B(A):
    def f(self): return "B"
print(super(B, B()).f())
```

**Answer & explanation:**

```text
A
```
Returns `A`. `super(B, instance)` starts lookup after `B` in the MRO of that instance's type. This syntax is valid, though zero-argument `super()` inside methods is generally clearer.


### Hands-On Lab 16: Mixin Inheritance & Cooperative `super()`

Implement `LoggerMixin`, `Service`, and `CachedService` using inheritance and `super().run()`.

```python
class LoggerMixin:
    def log(self, msg):
        # TODO: return f"[{type(self).__name__}] {msg}"
        raise NotImplementedError


class Service(LoggerMixin):
    def __init__(self, name):
        self.name = name

    def run(self):
        # TODO: return self.log(f"{self.name} running")
        raise NotImplementedError


class CachedService(Service):
    def run(self):
        # TODO: delegate to super().run() and append " (cached)"
        raise NotImplementedError


cs = CachedService("Auth")
assert cs.run() == "[CachedService] Auth running (cached)"
print("Lab 16 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
class LoggerMixin:
    def log(self, msg):
        return f"[{type(self).__name__}] {msg}"


class Service(LoggerMixin):
    def __init__(self, name):
        self.name = name

    def run(self):
        return self.log(f"{self.name} running")


class CachedService(Service):
    def run(self):
        return super().run() + " (cached)"
```

</details>


## 17. OOP: Encapsulation, Abstraction, and Naming Conventions


### Q200.

```python
class A:
    def __init__(self):
        self.x = 10
a = A()
a.x = 99
print(a.x)
```

**Answer & explanation:**

```text
99
```
Python does not enforce traditional private fields by default. This is a public attribute and can be changed directly.


### Q201.

```python
class A:
    def __init__(self):
        self._x = 10
a = A()
print(a._x)
```

**Answer & explanation:**

```text
10
```
Prints `10`. A single leading underscore is a convention meaning internal/non-public, not access control.


### Q202.

```python
class A:
    def __init__(self):
        self.__x = 10
a = A()
print(a.__x)
```

**Answer & explanation:**

Raises `AttributeError`. Double-leading-underscore names are name-mangled, approximately to `_A__x`; this is not true security/privacy.


### Q203.

```python
class A:
    def __init__(self):
        self.__x = 10
a = A()
print(a._A__x)
```

**Answer & explanation:**

```text
10
```
Prints `10`. Name mangling helps avoid accidental name collisions in subclasses; it does not make data inaccessible.


### Q204.

```python
class A:
    @property
    def x(self):
        return 10
a = A()
print(a.x)
```

**Answer & explanation:**

```text
10
```
Prints `10`. A property exposes a method through attribute syntax and supports controlled access/validation.


### Q205.

```python
class A:
    @property
    def x(self):
        return 10
a = A()
a.x = 5
```

**Answer & explanation:**

Raises `AttributeError` because the property has no setter. A property can define `@x.setter` to permit validated assignment.


### Q206.

```python
class A:
    @property
    def x(self):
        return self._x
    @x.setter
    def x(self, value):
        if value < 0:
            raise ValueError
        self._x = value
a = A()
a.x = 5
print(a.x)
```

**Answer & explanation:**

```text
5
```
Prints `5`. Assignment invokes the property setter, allowing validation and encapsulation of the underlying `_x` attribute.


### Q207.

```python
from abc import ABC, abstractmethod
class Shape(ABC):
    @abstractmethod
    def area(self):
        pass
class Square(Shape):
    def area(self):
        return 4
print(Square().area())
```

**Answer & explanation:**

```text
4
```
Prints `4`. Abstract base classes define required interfaces. A concrete subclass must implement abstract methods to be instantiable.


### Q208.

```python
from abc import ABC, abstractmethod
class Shape(ABC):
    @abstractmethod
    def area(self): pass
Shape()
```

**Answer & explanation:**

Raises `TypeError`: an abstract class with unimplemented abstract methods cannot be instantiated.


### Q209.

```python
class A:
    def __str__(self):
        return "friendly"
    def __repr__(self):
        return "debug"
a = A()
print(a)
print(repr(a))
```

**Answer & explanation:**

```text
friendly
debug
```
Prints `friendly` then `debug`. `str` is user-facing; `repr` aims for an informative/debug representation.


### Hands-On Lab 17: Abstract Discount Rule & Validated Property

Combine `ABC`/`@abstractmethod` with `@property` and `@percent.setter` validation.

```python
from abc import ABC, abstractmethod


class DiscountRule(ABC):
    @abstractmethod
    def apply(self, price):
        pass


class PercentDiscount(DiscountRule):
    # TODO: store _percent, validate 0 <= value <= 100 in a @percent.setter,
    # and implement apply(self, price)
    pass


rule = PercentDiscount(20)
assert rule.apply(100) == 80.0
try:
    rule.percent = 150
    assert False, "Expected ValueError"
except ValueError:
    pass
print("Lab 17 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
class DiscountRule(ABC):
    @abstractmethod
    def apply(self, price):
        pass


class PercentDiscount(DiscountRule):
    def __init__(self, percent):
        self._percent = 0
        self.percent = percent

    @property
    def percent(self):
        return self._percent

    @percent.setter
    def percent(self, value):
        if not 0 <= value <= 100:
            raise ValueError("percent must be 0..100")
        self._percent = value

    def apply(self, price):
        return price * (1 - self._percent / 100)
```

</details>


## 18. OOP: Dunder Methods, Operator Overloading, and Object Protocols


### Q210.

```python
class Box:
    def __init__(self, x):
        self.x = x
    def __add__(self, other):
        return Box(self.x + other.x)
a = Box(2)
b = Box(3)
print((a + b).x)
```

**Answer & explanation:**

```text
5
```
Prints `5`. The `+` expression dispatches to the special method `__add__` for the left operand, subject to Python's operator dispatch rules.


### Q211.

```python
class A:
    def __len__(self):
        return 0
a = A()
print(bool(a))
```

**Answer & explanation:**

```text
False
```
`False`. When available, `__bool__` determines truth; otherwise `__len__` is used, and zero means false.


### Q212.

```python
class A:
    def __bool__(self):
        return True
    def __len__(self):
        return 0
print(bool(A()))
```

**Answer & explanation:**

```text
True
```
`True`. `__bool__` takes precedence over `__len__` for truth testing.


### Q213.

```python
class A:
    def __len__(self):
        return -1
len(A())
```

**Answer & explanation:**

Raises `ValueError`: `__len__` must return a non-negative integer.


### Q214.

```python
class A:
    def __getitem__(self, i):
        return i * 2
a = A()
print(a[3])
```

**Answer & explanation:**

```text
6
```
Prints `6`. Subscription syntax dispatches to `__getitem__` for this object.


### Q215.

```python
class A:
    def __contains__(self, item):
        return item == 7
a = A()
print(7 in a, 2 in a)
```

**Answer & explanation:**

```text
True False
```
Membership can use `__contains__`; otherwise Python may fall back to iteration or sequence-style indexing behavior.


### Q216.

```python
class A:
    def __iter__(self):
        return iter([1, 2, 3])
print(list(A()))
```

**Answer & explanation:**

```text
[1, 2, 3]
```
`__iter__` makes the object iterable by returning an iterator.


### Q217.

```python
class A:
    def __init__(self):
        self.x = 1
    def __call__(self, y):
        return self.x + y
a = A()
print(a(5))
```

**Answer & explanation:**

```text
6
```
Prints `6`. `__call__` makes an instance callable using function-call syntax.


### Q218.

```python
class A:
    def __init__(self, x):
        self.x = x
    def __eq__(self, other):
        return self.x == other.x
a = A(1)
b = A(1)
print(a == b, a is b)
```

**Answer & explanation:**

```text
True False
```
Custom equality can make distinct objects compare equal. Identity remains distinct.


### Q219.

```python
class A:
    def __eq__(self, other):
        return True
a = A()
print(a == 5)
```

**Answer & explanation:**

```text
True
```
Prints `True` because the class defines equality broadly. Well-designed `__eq__` implementations should return `NotImplemented` for unrelated types.


### Q220.

```python
class A:
    def __init__(self, x):
        self.x = x
    def __lt__(self, other):
        return self.x < other.x
    def __repr__(self):
        return f"A({self.x})"
print(sorted([A(3), A(1), A(2)]))
```

**Answer & explanation:**

```text
[A(1), A(2), A(3)]
```
`sorted()` uses `__lt__` directly to compare `A` instances, and `__repr__` formats the items cleanly inside the list.


### Q221.

```python
class A:
    def __init__(self):
        self.x = 3
    def __repr__(self):
        return f"A(x={self.x})"
print(A())
```

**Answer & explanation:**

```text
A(x=3)
```
Prints `A(x=3)`. `__repr__` customizes the representation used by `repr()` and by containers/interactive display.


### Q222.

```python
class A:
    def __init__(self, x):
        self.x = x
    def __del__(self):
        print("destroy")
a = A(1)
del a
```

**Answer & explanation:**

In CPython it will often print `destroy` promptly after the final reference is removed, but timing of finalization is not guaranteed across implementations or circumstances. `del` removes a name/reference; it is not a direct guaranteed destructor call.


### Hands-On Lab 18: `Vector2D` Protocol Implementation

Implement `__add__`, `__eq__`, `__bool__`, and `__repr__` on `Vector2D`.

```python
class Vector2D:
    def __init__(self, x, y):
        self.x = x
        self.y = y

    # TODO: implement __add__, __eq__, __bool__ (False only at (0, 0)), and __repr__


v = Vector2D(1, 2) + Vector2D(3, 4)
assert v == Vector2D(4, 6)
assert bool(Vector2D(0, 0)) is False
assert bool(v) is True
assert repr(v) == "Vector2D(4, 6)"
print("Lab 18 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
class Vector2D:
    def __init__(self, x, y):
        self.x = x
        self.y = y

    def __add__(self, other):
        if not isinstance(other, Vector2D):
            return NotImplemented
        return Vector2D(self.x + other.x, self.y + other.y)

    def __eq__(self, other):
        if not isinstance(other, Vector2D):
            return NotImplemented
        return self.x == other.x and self.y == other.y

    def __bool__(self):
        return self.x != 0 or self.y != 0

    def __repr__(self):
        return f"Vector2D({self.x}, {self.y})"
```

</details>


## 19. OOP: Class/Static Methods, Inheritance Nuances, and Composition


### Q223.

```python
class A:
    count = 0
    def __init__(self):
        A.count += 1
a = A()
b = A()
print(A.count)
```

**Answer & explanation:**

```text
2
```
Prints `2`. The class attribute is shared and updated by each initializer. This example intentionally updates through `A`; subclasses may behave differently depending on whether `A.count` or `type(self).count` is used.


### Q224.

```python
class A:
    count = 0
    def __init__(self):
        self.count += 1
a = A()
b = A()
print(A.count, a.count, b.count)
```

**Answer & explanation:**

```text
0 1 1
```
Prints `0 1 1`. `self.count += 1` reads the class value, then assigns an instance attribute on each object, shadowing the class attribute.


### Q225.

```python
class A:
    @classmethod
    def make(cls):
        return cls()
class B(A):
    pass
print(type(B.make()).__name__)
```

**Answer & explanation:**

```text
B
```
Prints `B`. Class methods receive the actual class used for attribute access, enabling subclass-aware factory methods.


### Q226.

```python
class A:
    @staticmethod
    def f(x):
        return x * 2
print(A.f(3), A().f(3))
```

**Answer & explanation:**

```text
6 6
```
A static method is callable through the class or instance and receives no implicit `self`/`cls`.


### Q227.

```python
class Engine:
    def start(self): return "started"
class Car:
    def __init__(self):
        self.engine = Engine()
c = Car()
print(c.engine.start())
```

**Answer & explanation:**

```text
started
```
Prints `started`. Composition: a `Car` contains/uses an `Engine` rather than inheriting from `Engine`. It models a has-a relationship.


### Q228.

```python
class A:
    def f(self): return "A"
class B(A):
    pass
class C(A):
    pass
print(B().f(), C().f())
```

**Answer & explanation:**

```text
A A
```
Prints `A A`. Both subclasses inherit the same implementation; polymorphism does not require overriding every method.


### Q229.

```python
class A:
    x = 1
class B(A):
    x = 2
class C(B):
    pass
print(C.x)
```

**Answer & explanation:**

```text
2
```
Prints `2`. Attribute lookup finds `B`'s class attribute before reaching `A`.


### Q230.

```python
class A:
    def f(self): return "A"
class B:
    def f(self): return "B"
class C(A, B):
    pass
print(C().f())
```

**Answer & explanation:**

```text
A
```
Prints `A`. The first base class in the MRO has priority for this method lookup.


### Q231.

```python
class A:
    def f(self): return "A"
class B:
    def f(self): return "B"
class C(A, B):
    def f(self): return super().f()
print(C().f())
```

**Answer & explanation:**

```text
A
```
Prints `A`. `super()` starts after `C` in `C`'s MRO, which is `A` then `B`.


### Q232.

```python
class A:
    def f(self): return "A"
class B:
    def f(self): return "B"
class C(A, B):
    def f(self): return super().f() + "C"
print(C().f())
```

**Answer & explanation:**

```text
AC
```
Prints `AC`. The next implementation is `A`'s `f` according to `C`'s MRO, then `C` appends its string.


### Hands-On Lab 19: Factory `@classmethod`, `@staticmethod`, and Composition

Combine composition (`UserRepo` has a `Connection`), a `@classmethod` factory `in_memory()`, and a `@staticmethod` sanitizer.

```python
class Connection:
    def query(self, sql):
        return f"RAN:{sql}"


class UserRepo:
    # TODO: __init__(self, conn), @classmethod in_memory(cls),
    # @staticmethod sanitize(name) -> strip & lowercase,
    # and find_user(self, name) calling self.conn.query(f"SELECT {clean}")
    pass


repo = UserRepo.in_memory()
assert repo.find_user("  Ada  ") == "RAN:SELECT ada"
print("Lab 19 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
class Connection:
    def query(self, sql):
        return f"RAN:{sql}"


class UserRepo:
    def __init__(self, conn):
        self.conn = conn

    @classmethod
    def in_memory(cls):
        return cls(Connection())

    @staticmethod
    def sanitize(name):
        return name.strip().lower()

    def find_user(self, name):
        clean = self.sanitize(name)
        return self.conn.query(f"SELECT {clean}")
```

</details>


## 20. OOP: Diamond Problem and C3 MRO Deep Dive


### Q233.

```python
class A:
    def speak(self): print("A")
class B(A):
    def speak(self): print("B"); super().speak()
class C(A):
    def speak(self): print("C"); super().speak()
class D(B, C):
    def speak(self): print("D"); super().speak()
D().speak()
```

**Answer & explanation:**

```text
D
B
C
A
```
The MRO is `D -> B -> C -> A -> object`. Cooperative `super()` follows the linearized MRO; `B` does not jump directly to `A`.


### Q234.

```python
class A: pass
class B(A): pass
class C(A): pass
class D(B, C): pass
print([c.__name__ for c in D.__mro__])
```

**Answer & explanation:**

```text
['D', 'B', 'C', 'A', 'object']
```
This is the diamond pattern. C3 linearization preserves local precedence and monotonicity while avoiding duplicate `A` entries.


### Q235.

```python
class A: pass
class B(A): pass
class C(A): pass
class D(C, B): pass
print([c.__name__ for c in D.__mro__])
```

**Answer & explanation:**

```text
['D', 'C', 'B', 'A', 'object']
```
Reversing the base order changes the lookup precedence between `C` and `B`.


### Q236.

```python
class A:
    def f(self): print("A")
class B(A):
    def f(self): print("B")
class C(A):
    def f(self): print("C")
class D(B, C):
    pass
D().f()
```

**Answer & explanation:**

```text
B
```
Prints `B`. `D`'s MRO places `B` before `C`; `B` overrides `f`, so lookup stops there.


### Q237.

```python
class A:
    def f(self): print("A")
class B(A):
    def f(self): print("B"); super().f()
class C(A):
    def f(self): print("C"); super().f()
class D(B, C):
    pass
D().f()
```

**Answer & explanation:**

```text
B
C
A
```
Prints B, C, A. MRO: `D -> B -> C -> A -> object`. `super()` in `B` calls `C`'s implementation, not `A` directly.


### Q238.

```python
class A:
    def __init__(self): print("A")
class B(A):
    def __init__(self): print("B"); super().__init__()
class C(A):
    def __init__(self): print("C"); super().__init__()
class D(B, C):
    def __init__(self): print("D"); super().__init__()
D()
```

**Answer & explanation:**

```text
D
B
C
A
```
Prints D, B, C, A. Cooperative constructors can chain through the diamond exactly once when each uses `super()` and compatible signatures.


### Q239.

```python
class A: pass
class B(A): pass
class X(A, B): pass
```

**Answer & explanation:**

Raises `TypeError` because `B` is already a subclass of `A`, so the declared base order `A` before `B` conflicts with the required `B` before `A` precedence.


### Q240.

```python
class A: pass
class B: pass
class X(A, B): pass
class Y(B, A): pass
class Z(X, Y): pass
```

**Answer & explanation:**

Raises `TypeError` for inconsistent MRO. `X` and `Y` impose conflicting orderings of `A` and `B`, and C3 cannot create a consistent sequence.


### Q241.

```python
class A: pass
class B: pass
class C(A, B): pass
print(C.__bases__)
print(C.__mro__)
```

**Answer & explanation:**

`__bases__` contains direct base classes `(A, B)`; `__mro__` contains the full method lookup order `(C, A, B, object)`. These answer different questions.


### Q242.

```python
class A:
    def f(self): return "A"
class B(A):
    def f(self): return "B"
class C(A):
    def f(self): return "C"
class D(B, C):
    pass
print(super(B, D()).f())
```

**Answer & explanation:**

```text
C
```
Returns `"C"`: `super(B, D-instance)` begins after `B` in `D`'s MRO, which is `C`. This is a targeted MRO demonstration; ordinary zero-argument `super()` is preferred inside methods.


### Hands-On Lab 20: Cooperative Diamond Pipeline

Implement a cooperative diamond hierarchy where `SecurePlugin(AuthPlugin, AuditPlugin)` collects every pipeline stage in C3 MRO order.

```python
class BasePlugin:
    def steps(self):
        return ["Base"]


class AuthPlugin(BasePlugin):
    # TODO: return ["Auth"] + super().steps()
    pass


class AuditPlugin(BasePlugin):
    # TODO: return ["Audit"] + super().steps()
    pass


class SecurePlugin(AuthPlugin, AuditPlugin):
    # TODO: return ["Secure"] + super().steps()
    pass


sp = SecurePlugin()
assert [c.__name__ for c in SecurePlugin.__mro__[:4]] == [
    "SecurePlugin", "AuthPlugin", "AuditPlugin", "BasePlugin"
]
assert sp.steps() == ["Secure", "Auth", "Audit", "Base"]
print("Lab 20 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
class BasePlugin:
    def steps(self):
        return ["Base"]


class AuthPlugin(BasePlugin):
    def steps(self):
        return ["Auth"] + super().steps()


class AuditPlugin(BasePlugin):
    def steps(self):
        return ["Audit"] + super().steps()


class SecurePlugin(AuthPlugin, AuditPlugin):
    def steps(self):
        return ["Secure"] + super().steps()
```

</details>


## 21. OOP: Attribute Lookup, Class Objects, and Tricky Details


### Q243.

```python
class A:
    x = 1
a = A()
print(a.x)
a.x = 2
print(a.x, A.x)
del a.x
print(a.x)
```

**Answer & explanation:**

```text
1
2 1
1
```
The instance attribute shadows the class attribute; deleting the instance attribute reveals the class attribute again.


### Q244.

```python
class A:
    x = 1
a = A()
print("x" in a.__dict__, "x" in A.__dict__)
```

**Answer & explanation:**

```text
False True
```
`False True`. The attribute is defined on the class, not stored in this instance's dictionary.


### Q245.

```python
class A:
    pass
print(A.__name__)
print(A.__module__)
```

**Answer & explanation:**

The class name (`A`) and module where it was defined (`__main__` when run directly) are displayed. These are metadata attributes.


### Q246.

```python
class A:
    pass
a = A()
print(type(A), type(a), isinstance(A, type))
```

**Answer & explanation:**

`type`, `A`, and `True`. Classes are objects too; ordinary classes are instances of the metaclass `type`.


### Q247.

```python
class A:
    pass
class B(A):
    pass
print(type(B), isinstance(B, A), issubclass(B, A))
```

**Answer & explanation:**

`type`, `False`, `True`. `B` is a subclass of `A`, but the class object `B` is not an instance of `A`.


### Q248.

```python
class A:
    def __init__(self):
        self.x = 1
a = A()
print(hasattr(a, "x"), getattr(a, "missing", 99))
```

**Answer & explanation:**

```text
True 99
```
`hasattr` checks attribute availability; `getattr` can provide a fallback for a missing attribute.


### Q249.

```python
class A:
    x = 1
a = A()
print(a.x)
A.x = 5
print(a.x)
```

**Answer & explanation:**

```text
1
5
```
Prints 1 then 5. Since the instance has no `x` of its own, lookup reads the class attribute, whose value was updated.


### Q250.

```python
class A:
    x = 1
a = A()
a.x = 2
A.x = 3
print(a.x)
```

**Answer & explanation:**

```text
2
```
Prints `2`. The instance's own `x` shadows the class attribute, so changing `A.x` does not change `a.x`.


### Q251.

```python
class A:
    def f(self): return 1
a = A()
print(a.f is a.f)
```

**Answer & explanation:**

Typically `False`: each attribute access creates a new bound-method object, although both are bound to the same function and instance. Do not rely on bound-method identity.


### Q252.

```python
class A:
    def f(self): return 1
a = A()
m = a.f
print(m.__self__ is a, m.__func__ is A.f)
```

**Answer & explanation:**

```text
True True
```
Both are `True`. A bound method exposes its bound instance via `__self__` and underlying function via `__func__`.


### Hands-On Lab 21: Attribute Shadowing Inspector

Inspect `__dict__` on both instance and class to trace where attributes live.

```python
class Config:
    env = "dev"

    def __init__(self, **overrides):
        for k, v in overrides.items():
            setattr(self, k, v)


def inspect_lookup(obj, attr):
    # TODO: return {"in_instance": bool, "in_class": bool, "value": getattr(obj, attr, None)}
    raise NotImplementedError


c = Config(env="prod")
assert inspect_lookup(c, "env") == {"in_instance": True, "in_class": True, "value": "prod"}
del c.env
assert inspect_lookup(c, "env") == {"in_instance": False, "in_class": True, "value": "dev"}
print("Lab 21 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def inspect_lookup(obj, attr):
    return {
        "in_instance": attr in obj.__dict__,
        "in_class": attr in type(obj).__dict__,
        "value": getattr(obj, attr, None),
    }
```

</details>


## 22. Mixed Challenge Problems and Common Bug Traps


### Q253.

```python
x = [1, 2, 3]
print(x[10])
```

**Answer & explanation:**

Raises `IndexError`; list index is out of range.


### Q254.

```python
x = {"a": 1}
print(x["b"])
```

**Answer & explanation:**

Raises `KeyError`. Use `x.get("b")` if missing keys are expected.


### Q255.

```python
x = "10"
y = 2
print(x * y)
```

**Answer & explanation:**

```text
1010
```
String repetition, not arithmetic multiplication. Types determine operator behavior.


### Q256.

```python
x = "10"
y = 2
print(x + y)
```

**Answer & explanation:**

Raises `TypeError`; string concatenation requires another string. Convert explicitly if intended.


### Q257.

```python
a = [1, 2, 3]
print(a == (1, 2, 3))
```

**Answer & explanation:**

```text
False
```
`False`. List and tuple types differ; equality does not equate sequences of different types, even with matching elements.


### Q258.

```python
print("10" < "2")
```

**Answer & explanation:**

```text
True
```
`True`. Strings compare lexicographically by Unicode code points; they are not converted to numbers.


### Q259.

```python
print("apple" < "banana")
print("A" < "a")
```

**Answer & explanation:**

```text
True
True
```
Both are `True` in Unicode code-point ordering; uppercase/lowercase ordering is not linguistic collation.


### Q260.

```python
print([1, 2] < [1, 3])
print([1, 2] < [1, 2, 0])
```

**Answer & explanation:**

```text
True
True
```
Both are `True`. Sequence comparison is lexicographic: compare corresponding items, then lengths if the shared prefix is equal.


### Q261.

```python
x = [1, 2, 3]
print(x[1:1])
```

**Answer & explanation:**

```text
[]
```
A slice with equal start and stop is empty; slices are forgiving and do not raise index errors for out-of-range bounds.


### Q262.

```python
x = [1, 2, 3]
print(x[100:200])
```

**Answer & explanation:**

```text
[]
```
Slice bounds beyond the sequence are clipped; ordinary indexing would raise `IndexError`.


### Q263.

```python
print(0.0 == -0.0)
print(0.0 is -0.0)
```

**Answer & explanation:**

Equality is `True`; identity is not a useful/guaranteed comparison here. Use numeric equality for values. Floating-point signed zero can have distinct sign behavior in some operations despite comparing equal.


### Q264.

```python
print(float("nan") == float("nan"))
```

**Answer & explanation:**

```text
False
```
`False`. NaN is not equal to itself under IEEE floating-point semantics. Use `math.isnan()` to test for NaN.


### Q265.

```python
x = float("nan")
print(x < 1, x > 1, x == 1, x != 1)
```

**Answer & explanation:**

```text
False False False True
```
NaN comparisons are unordered; this can break assumptions in sorting/comparison logic.


### Q266.

```python
print(3 * "ab" + "c")
```

**Answer & explanation:**

```text
abababc
```
Sequence repetition followed by concatenation.


### Q267.

```python
a = [1, 2, 3]
print(a[::-1])
print(a)
```

**Answer & explanation:**

```text
[3, 2, 1]
[1, 2, 3]
```
Prints the reversed copy then the original list. Slicing creates a new outer list; it does not mutate the original.


### Q268.

```python
a = [1, 2, 3]
a.reverse()
print(a)
```

**Answer & explanation:**

```text
[3, 2, 1]
```
`reverse()` mutates in place and returns `None`. Contrast with `a[::-1]` and `reversed(a)`.


### Q269.

```python
print(list(reversed([1, 2, 3])))
```

**Answer & explanation:**

```text
[3, 2, 1]
```
`reversed` returns an iterator, which is materialized here with `list`.


### Q270.

```python
print(3 in range(3))
print(3 in range(4))
```

**Answer & explanation:**

```text
False
True
```
`False` then `True`. Range's stop is exclusive.


### Q271.

```python
a = [1, 2, 3]
print(a.clear())
print(a)
```

**Answer & explanation:**

```text
None
[]
```
`clear()` mutates the list and returns `None`.


### Q272.

```python
x = [1, 2, 3]
y = x
x.clear()
print(y)
```

**Answer & explanation:**

```text
[]
```
`y` aliases the same list; `clear()` mutates that object.


### Hands-On Lab 22: Clean Dirty Sensor Readings (Bool & NaN Traps)

Remember `isinstance(True, int)` is `True`, and `float("nan")` breaks naive sorting!

```python
import math


def clean_scores(raw_scores):
    # TODO: keep only real ints/floats (exclude bools, strings, and NaN),
    # convert to float, and return sorted ascending
    raise NotImplementedError


assert clean_scores([10, True, float("nan"), 3.5, "bad", 7]) == [3.5, 7.0, 10.0]
print("Lab 22 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
import math


def clean_scores(raw_scores):
    valid = []
    for item in raw_scores:
        if isinstance(item, bool):
            continue
        if isinstance(item, (int, float)) and not math.isnan(item):
            valid.append(float(item))
    return sorted(valid)
```

</details>


## 23. OOP Mini Design and Debugging Challenges


### Q273. What is the output?

```python
class Counter:
    count = 0
    def __init__(self):
        Counter.count += 1
a = Counter()
b = Counter()
c = Counter()
print(a.count)
```

**Answer & explanation:**

```text
3
```
`3`. All instances access the shared class attribute. The initializer increments it through the class name.


### Q274. What is the output?

```python
class Counter:
    count = 0
    def __init__(self):
        self.count += 1
a = Counter()
b = Counter()
print(Counter.count, a.count, b.count)
```

**Answer & explanation:**

```text
0 1 1
```
`0 1 1`. Augmented assignment reads the inherited/class value and writes an instance attribute for each object, shadowing the class value.


### Q275. What is the output?

```python
class A:
    def __init__(self, x):
        self.x = x
    def show(self):
        return self.x
class B(A):
    pass
print(B(7).show())
```

**Answer & explanation:**

```text
7
```
`7`. `B` inherits `A`'s initializer and method.


### Q276. What is the bug?

```python
class Student:
    marks = []
    def add_mark(self, mark):
        self.marks.append(mark)
s1 = Student()
s2 = Student()
s1.add_mark(90)
print(s2.marks)
```

**Answer & explanation:**

```text
[90]
```
The output is `[90]`. `marks` is a shared mutable class attribute. Initialize `self.marks = []` in `__init__` for independent per-student lists.


### Q277. What is the output?

```python
class A:
    def __init__(self):
        self.x = 1
class B(A):
    def __init__(self):
        self.y = 2
b = B()
print(hasattr(b, "x"), b.y)
```

**Answer & explanation:**

```text
False 2
```
`False 2`. `B` overrides `A`'s initializer and does not call it, so `A`'s initialization of `x` never happens.


### Q278. Fix the initialization bug:

```python
class A:
    def __init__(self):
        self.x = 1

class B(A):
    def __init__(self):
        self.y = 2

b = B()
print(hasattr(b, "x"), b.y)
```

**Answer & explanation:**

Use `super().__init__()`:
```python
class A:
    def __init__(self):
        self.x = 1

class B(A):
    def __init__(self):
        super().__init__()
        self.y = 2

b = B()
print(b.x, b.y)
```
This cooperatively invokes the next initializer in the MRO and prints `1 2`.


### Q279. What does this print?

```python
class A:
    def who(self): return "A"
class B(A):
    def who(self): return "B"
class C(A):
    def who(self): return "C"
class D(B, C):
    pass
print(D().who())
```

**Answer & explanation:**

```text
B
```
`B`. `D`'s MRO places `B` before `C`; `B`'s method overrides `A`'s inherited implementation.


### Q280. What is the MRO?

```python
class O: pass
class A(O): pass
class B(O): pass
class C(A, B): pass
print([cls.__name__ for cls in C.__mro__])
```

**Answer & explanation:**

```text
['C', 'A', 'B', 'O', 'object']
```
`C, A, B, O, object`. This is a diamond-like inheritance graph and C3 linearization ensures `O` appears once.


### Q281. Why does this fail?

```python
class A: pass
class B: pass
class X(A, B): pass
class Y(B, A): pass
class Z(X, Y): pass
```

**Answer & explanation:**

The inheritance constraints conflict: `X` requires `A` before `B`, while `Y` requires `B` before `A`. Python cannot compute a consistent MRO and raises `TypeError`.


### Q282. What is the output?

```python
class A:
    def f(self): print("A")
class B(A):
    def f(self): print("B"); super().f()
class C(A):
    def f(self): print("C"); super().f()
class D(B, C):
    def f(self): print("D"); super().f()
D().f()
```

**Answer & explanation:**

```text
D
B
C
A
```
D, B, C, A each print on separate lines. MRO: `D -> B -> C -> A -> object`. This demonstrates cooperative multiple inheritance.


### Hands-On Lab 23: Fix the Broken OOP Hierarchy

Fix `TrackedBase` and `SpecialItem` so `total_created` counts instances, `tags` are never shared across instances, and `SpecialItem` inherits `label` properly.

```python
class TrackedBase:
    total_created = 0
    tags = []  # BUG: shared mutable class attribute!

    def __init__(self, label):
        self.label = label


class SpecialItem(TrackedBase):
    def __init__(self, label, priority=1):
        # BUG: forgot super().__init__(label)
        self.priority = priority


# TODO: fix both classes above so the asserts below pass
i1 = SpecialItem("bug", priority=2)
i2 = SpecialItem("feat")
i1.tags.append("urgent")
assert TrackedBase.total_created == 2
assert i1.label == "bug" and i1.priority == 2
assert i2.tags == []
print("Lab 23 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
class TrackedBase:
    total_created = 0

    def __init__(self, label):
        TrackedBase.total_created += 1
        self.label = label
        self.tags = []


class SpecialItem(TrackedBase):
    def __init__(self, label, priority=1):
        super().__init__(label)
        self.priority = priority
```

</details>


## 24. Conceptual Quickfire: Know the Difference (with Runnable Demos)


### Q283. What is the difference between `=` and `==`?

```python
x = 10          # '=' binds name x to 10
print(x == 10)  # '==' compares values -> True
print(x == 20)  # False
```

**Answer & explanation:**

`=` binds/assigns a name; `==` compares values for equality.


### Q284. What is the difference between `==` and `is`?

```python
a = [1, 2]
b = [1, 2]
c = a
print(a == b, a is b)  # equal values, different objects -> True False
print(a == c, a is c)  # same object -> True True
```

**Answer & explanation:**

`==` tests equality; `is` tests whether both references point to the same object.


### Q285. What is the difference between `append()` and `extend()`?

```python
a = [1, 2]
a.append([3, 4])
print("append:", a)

b = [1, 2]
b.extend([3, 4])
print("extend:", b)
```

**Answer & explanation:**

`append(x)` adds `x` as one element (`[1, 2, [3, 4]]`); `extend(iterable)` adds each item from the iterable (`[1, 2, 3, 4]`).


### Q286. What is the difference between `remove()` and `pop()`?

```python
nums = [10, 20, 30, 20]
nums.remove(20)      # removes first 20, returns None
last = nums.pop()    # removes & returns last item (20)
print(nums, last)
```

**Answer & explanation:**

`remove(value)` removes the first matching value and returns `None`; `pop(index)` removes and returns an item by index (default last).


### Q287. What is the difference between `sort()` and `sorted()`?

```python
a = [3, 1, 2]
b = sorted(a)        # returns a new sorted list
print("original:", a, "sorted():", b)

ret = a.sort()       # mutates in place, returns None
print("after sort():", a, "return:", ret)
```

**Answer & explanation:**

`list.sort()` mutates the list and returns `None`; `sorted(iterable)` returns a new sorted list.


### Q288. What is the difference between `break` and `continue`?

```python
for i in range(5):
    if i == 2:
        continue     # skip 2
    if i == 4:
        break        # stop loop at 4
    print(i, end=" ")
print()
```

**Answer & explanation:**

`break` exits the nearest loop; `continue` skips to its next iteration (prints `0 1 3`).


### Q289. What is the difference between `pass` and `continue`?

```python
for i in range(3):
    if i == 1:
        pass         # does nothing; print(i) still runs
    print("pass loop:", i)

for i in range(3):
    if i == 1:
        continue     # skips print(i) for i == 1
    print("continue loop:", i)
```

**Answer & explanation:**

`pass` is a no-op; `continue` changes loop control flow.


### Q290. What is the difference between `return` and `yield`?

```python
def make_list():
    return [1, 2, 3]

def gen_nums():
    yield 1
    yield 2
    yield 3

print(make_list())
g = gen_nums()
print(next(g), next(g), list(g))
```

**Answer & explanation:**

`return` exits a function; `yield` produces a value and suspends a generator, allowing it to resume later.


### Q291. What is the difference between iterable and iterator?

```python
nums = [10, 20]      # iterable, NOT an iterator
it = iter(nums)      # iterator
print("is same object:", it is nums)
print(next(it), next(it))
```

**Answer & explanation:**

An iterable can provide an iterator via `iter()`; an iterator supplies values via `next()` and is stateful/consumable.


### Q292. What is the difference between list comprehension and generator expression?

```python
eager = [x * x for x in range(4)]
lazy = (x * x for x in range(4))
print("list:", eager)
print("gen:", lazy)
print("consumed:", list(lazy), list(lazy))
```

**Answer & explanation:**

A list comprehension builds a list eagerly; a generator expression produces values lazily as consumed (and is exhausted once consumed).


### Q293. What is the difference between shallow copy and deep copy?

```python
import copy

original = [[1, 2], [3, 4]]
shallow = copy.copy(original)
deep = copy.deepcopy(original)

original[0].append(99)
print("original:", original)
print("shallow :", shallow)
print("deep    :", deep)
```

**Answer & explanation:**

Shallow copy duplicates the outer container but shares nested references; deep copy recursively copies nested objects where supported.


### Q294. What is the difference between local, global, and nonlocal?

```python
x = "global"

def outer():
    x = "enclosing"
    def inner():
        nonlocal x
        x = "modified enclosing"
    inner()
    print("in outer:", x)

outer()
print("in global:", x)
```

**Answer & explanation:**

Local is function scope; `global` refers to module-level binding; `nonlocal` targets a binding in an enclosing function scope (not global).


### Q295. What is the difference between instance method, class method, and static method?

```python
class Demo:
    tag = "DemoClass"

    def inst(self):
        return f"instance of {self.tag}"

    @classmethod
    def cls_m(cls):
        return f"class {cls.__name__}"

    @staticmethod
    def stat_m(n):
        return n * 2

d = Demo()
print(d.inst())
print(Demo.cls_m())
print(Demo.stat_m(5))
```

**Answer & explanation:**

Instance method receives `self`; class method receives `cls`; static method receives no automatic first argument.


### Q296. What is the difference between inheritance and composition?

```python
class Engine:
    def start(self):
        return "Engine running"

class Vehicle:
    def move(self):
        return "Moving"

class ElectricCar(Vehicle):       # Inheritance (is-a Vehicle)
    def __init__(self):
        self.engine = Engine()    # Composition (has-an Engine)

car = ElectricCar()
print(car.move(), "|", car.engine.start())
```

**Answer & explanation:**

Inheritance models an is-a relationship; composition models a has-a/uses-a relationship by containing or delegating to another object.


### Q297. What is the difference between overriding and overloading?

```python
from functools import singledispatch

class Base:
    def greet(self):
        return "Hello from Base"

class Sub(Base):
    def greet(self):              # Method overriding
        return "Hello from Sub"

@singledispatch
def describe(val):
    return f"other: {val}"

@describe.register(int)
def _(val):
    return f"int: {val * 2}"

print(Sub().greet())
print(describe(5), "|", describe("hi"))
```

**Answer & explanation:**

Overriding replaces an inherited implementation in a subclass. Traditional signature-based overloading is not built into Python in the same way as Java; techniques such as defaults, dispatch, or `singledispatch` provide alternatives.


### Q298. What is polymorphism?

```python
class Circle:
    def draw(self): return "Drawing Circle"

class Square:
    def draw(self): return "Drawing Square"

for shape in (Circle(), Square()):
    print(shape.draw())
```

**Answer & explanation:**

Different object types can respond to the same operation/interface in their own way; code can work with them without needing type-specific branches.


### Q299. What is encapsulation?

```python
class BankAccount:
    def __init__(self, balance):
        self._balance = 0
        self.balance = balance

    @property
    def balance(self):
        return self._balance

    @balance.setter
    def balance(self, value):
        if value < 0:
            raise ValueError("Balance cannot be negative")
        self._balance = value

acc = BankAccount(100)
print(acc.balance)
```

**Answer & explanation:**

Bundling state and behavior and controlling access through a designed interface. Python uses conventions, properties, and name mangling rather than strict private access controls.


### Q300. What is abstraction?

```python
from abc import ABC, abstractmethod

class Payment(ABC):
    @abstractmethod
    def pay(self, amount):
        pass

class CardPayment(Payment):
    def pay(self, amount):
        return f"Paid {amount} by card"

print(CardPayment().pay(50))
```

**Answer & explanation:**

Expose essential behavior while hiding implementation details; abstract classes/protocols can formalize interfaces.


### Q301. What is a constructor in Python?

```python
class Item:
    def __new__(cls, name):
        print("1. __new__ creates instance")
        return super().__new__(cls)

    def __init__(self, name):
        print("2. __init__ initializes instance")
        self.name = name

obj = Item("Book")
print(obj.name)
```

**Answer & explanation:**

Informally `__init__` is called an initializer/constructor, but technically `__new__` creates the instance and `__init__` initializes it.


### Q302. What is `self`?

```python
class Box:
    def __init__(self, value):
        self.value = value

    def get(self):
        return self.value

b = Box(42)
print(b.get(), Box.get(b))
```

**Answer & explanation:**

Conventionally the reference to the current instance passed to an instance method. It is a parameter name, not a reserved keyword.


### Q303. What is `cls`?

```python
class User:
    role = "member"

    @classmethod
    def with_role(cls, new_role):
        obj = cls()
        obj.role = new_role
        return obj

u = User.with_role("admin")
print(User.role, u.role)
```

**Answer & explanation:**

Conventionally the class object passed to a class method. It is also just a parameter name, not a reserved keyword.


### Q304. What does `super()` do?

```python
class A:
    def info(self):
        return ["A"]

class B(A):
    def info(self):
        return ["B"] + super().info()

print(B().info())
```

**Answer & explanation:**

Returns a proxy that performs method lookup after the specified/current class in the instance's MRO. It supports cooperative inheritance.


### Q305. What is MRO?

```python
class A: pass
class B(A): pass
class C(A): pass
class D(B, C): pass

print([cls.__name__ for cls in D.__mro__])
```

**Answer & explanation:**

Method Resolution Order: the sequence Python follows to search for attributes/methods on a class and its bases (`['D', 'B', 'C', 'A', 'object']`).


### Q306. What is the diamond problem?

```python
class A:
    calls = 0
    def ping(self):
        A.calls += 1
        return "A"

class B(A):
    def ping(self):
        return "B->" + super().ping()

class C(A):
    def ping(self):
        return "C->" + super().ping()

class D(B, C):
    def ping(self):
        return "D->" + super().ping()

print(D().ping(), "A.calls =", A.calls)
```

**Answer & explanation:**

A multiple-inheritance graph where two branches inherit from a shared ancestor. Python's C3 MRO linearizes the graph to establish consistent lookup and avoid duplicate ancestor visits (`A.calls = 1`).


### Q307. What is duck typing?

```python
class Duck:
    def quack(self): return "Quack!"

class Robot:
    def quack(self): return "Beep-Quack!"

def make_it_quack(thing):
    return thing.quack()

print(make_it_quack(Duck()), make_it_quack(Robot()))
```

**Answer & explanation:**

Code relies on an object's supported behavior rather than requiring its exact class: if it provides the needed operations, it can be used.


### Q308. What is a dunder method?

```python
class Playlist:
    def __init__(self, songs):
        self.songs = songs

    def __len__(self):
        return len(self.songs)

    def __getitem__(self, idx):
        return self.songs[idx]

p = Playlist(["Track 1", "Track 2"])
print(len(p), p[1])
```

**Answer & explanation:**

A special method with double underscores, such as `__len__` or `__add__`, which participates in Python language protocols. Avoid inventing arbitrary dunder names.


### Q309. What is a property?

```python
class Celsius:
    def __init__(self, temp=0):
        self._temp = temp

    @property
    def fahrenheit(self):
        return self._temp * 9 / 5 + 32

c = Celsius(25)
print(c.fahrenheit)
```

**Answer & explanation:**

A descriptor that allows methods to be accessed using attribute syntax, often to validate or compute values (`77.0`).


### Q310. What is a descriptor?

```python
class Positive:
    def __set_name__(self, owner, name):
        self.name = name

    def __get__(self, instance, owner):
        return instance.__dict__[self.name]

    def __set__(self, instance, value):
        if value <= 0:
            raise ValueError(f"{self.name} must be > 0")
        instance.__dict__[self.name] = value

class Product:
    price = Positive()
    def __init__(self, price):
        self.price = price

p = Product(15)
print(p.price)
```

**Answer & explanation:**

An object defining methods such as `__get__`, `__set__`, or `__delete__` that participates in attribute access. Properties, methods, and many Python features use descriptors.


### Q311. What is a class attribute versus instance attribute?

```python
class Team:
    league = "Premier"     # class attribute

    def __init__(self, name):
        self.name = name   # instance attribute

t1 = Team("Alpha")
t2 = Team("Beta")
print(t1.league, t1.name, "|", t2.league, t2.name)
```

**Answer & explanation:**

Class attributes are stored on the class and commonly shared; instance attributes are stored per instance and can shadow class attributes.


### Q312. What is a namespace?

```python
x = "module_global"

class Box:
    x = "class_namespace"

def show():
    x = "local_namespace"
    print("function:", x)

show()
print("class:", Box.x)
print("global:", x)
```

**Answer & explanation:**

A mapping from names to objects, such as local, global, built-in, or class namespaces.


### Q313. What is a closure?

```python
def make_multiplier(factor):
    def multiply(n):
        return n * factor
    return multiply

times3 = make_multiplier(3)
print(times3(10), times3(4))
```

**Answer & explanation:**

A function that retains access to variables from its enclosing lexical scope after that scope has finished executing.


### Q314. What is a decorator?

```python
def log_calls(fn):
    def wrapper(*args, **kwargs):
        print(f"Calling {fn.__name__}")
        return fn(*args, **kwargs)
    return wrapper

@log_calls
def add(a, b):
    return a + b

print(add(2, 3))
```

**Answer & explanation:**

A callable that takes another callable/object and returns a replacement or wrapped callable/object; `@decorator` syntax applies it during definition.


### Q315. What is a context manager?

```python
class TimerBanner:
    def __enter__(self):
        print("Entering block")
        return "resource"

    def __exit__(self, exc_type, exc_val, exc_tb):
        print("Exiting block")
        return False

with TimerBanner() as res:
    print("Using:", res)
```

**Answer & explanation:**

An object managing setup and cleanup around a block, typically via `__enter__` and `__exit__`, used with `with`.


### Q316. What is exception propagation?

```python
def level_2():
    raise RuntimeError("boom at level 2")

def level_1():
    level_2()

try:
    level_1()
except RuntimeError as e:
    print("Caught in top level:", e)
```

**Answer & explanation:**

An exception travels outward through the call stack until a matching handler is found; if none is found, it terminates the program with a traceback.


### Q317. What is a traceback?

```python
import traceback

def inner():
    return 1 / 0

def outer():
    return inner()

try:
    outer()
except ZeroDivisionError:
    tb = traceback.format_exc()
    print(tb.strip().splitlines()[-1])
    print("Frames mentioned:", "outer" in tb and "inner" in tb)
```

**Answer & explanation:**

A report of the call stack and locations involved when an exception occurs.


### Q318. What is the difference between syntax error and exception?

```python
try:
    compile("if True print('hi')", "<demo>", "exec")
except SyntaxError as e:
    print("SyntaxError before run:", e.msg)

try:
    1 / 0
except ZeroDivisionError as e:
    print("Runtime Exception:", type(e).__name__)
```

**Answer & explanation:**

Syntax errors prevent parsing/compilation of invalid source; exceptions occur during execution (though some exceptions can arise during parsing/compilation too).


### Q319. What is the difference between mutable and immutable?

```python
num = 10
num_id = id(num)
num += 1
print("int rebound same id?", id(num) == num_id)

lst = [1, 2]
lst_id = id(lst)
lst.append(3)
print("list mutated same id?", id(lst) == lst_id)
```

**Answer & explanation:**

Mutable objects can change their contents in place; immutable objects cannot be modified after creation, though names can be rebound.


### Q320. Why must dictionary keys be hashable?

```python
print("tuple hashable:", hash((1, "a")))
try:
    hash([1, 2])
except TypeError as e:
    print("list hash error:", e)
```

**Answer & explanation:**

Dictionaries use hashes to locate entries and equality to resolve matches. Keys must have stable hash/equality behavior while stored; mutable containers such as lists are unhashable.


### Q321. What is a side effect?

```python
log = []

def add_item(item):
    log.append(item)       # side effect: mutates external list
    print("Added:", item)  # side effect: prints to stdout

add_item("task1")
print("log:", log)
```

**Answer & explanation:**

An observable change outside a function's returned value, such as mutating a list, printing, writing a file, or changing global state.


### Q322. What is a pure function?

```python
def pure_square(n):
    return n * n

print(pure_square(4), pure_square(4))
```

**Answer & explanation:**

A function whose result depends only on inputs and which has no observable side effects; this is a useful functional-programming ideal.


### Q323. What is dynamic typing?

```python
val = 42
print(val, type(val).__name__)
val = "forty-two"
print(val, type(val).__name__)
val = [1, 2]
print(val, type(val).__name__)
```

**Answer & explanation:**

The runtime objects have types; a name can be rebound to objects of different types without a static declaration.


### Q324. What is garbage collection?

```python
import sys

obj = [1, 2, 3]
# CPython refcount demo (implementation-dependent)
print("refcount >= 1:", sys.getrefcount(obj) >= 1)
alias = obj
print("after alias, refcount increased:", sys.getrefcount(obj) > 2)
del alias
del obj
```

**Answer & explanation:**

Memory reclamation for objects no longer reachable; CPython primarily uses reference counting plus cyclic garbage collection, while other implementations may differ.


### Q325. What does `del x` do?

```python
a = [10, 20, 30]
b = a
del a              # removes name 'a', object still alive via 'b'
print("b still has:", b)
del b[0]           # removes element 0 from the list
print("after del b[0]:", b)
```

**Answer & explanation:**

Deletes the name/binding (or an item/attribute, depending on syntax); it does not guarantee immediate destruction of the referenced object.


### Q326. What is `__name__ == "__main__"` for?

```python
def greet():
    return "Hello from module"

if __name__ == "__main__":
    print("Running directly:", greet())
```

**Answer & explanation:**

It detects execution as the main script and allows code to run only in that mode rather than during import.


### Q327. What is a sentinel value?

```python
MISSING = object()

def lookup(d, key):
    val = d.get(key, MISSING)
    if val is MISSING:
        return "Key absent"
    return f"Found: {val!r}"

data = {"a": None}
print(lookup(data, "a"))
print(lookup(data, "b"))
```

**Answer & explanation:**

A special value used to indicate missing/stop/exceptional state, often `None` or a unique `object()` when `None` is valid data.


### Q328. What is late binding in closures?

```python
late = [lambda: i for i in range(3)]
fixed = [lambda i=i: i for i in range(3)]
print("late :", [f() for f in late])
print("fixed:", [f() for f in fixed])
```

**Answer & explanation:**

A captured variable is looked up when the closure is called, so loop-created lambdas may all observe the final loop value unless captured with a default argument or another technique.


### Hands-On Lab 24: Retry Decorator & Context Manager Flag

Combine decorators and context managers (`__enter__` / `__exit__`) in one runnable exercise.

```python
def retry_once(fn):
    # TODO: return a wrapper that calls fn(*args, **kwargs),
    # and if it raises Exception once, retries fn(*args, **kwargs) once more
    raise NotImplementedError


class TempFlag:
    def __init__(self, state):
        self.state = state

    # TODO: implement __enter__ (sets state["active"] = True, returns state)
    # and __exit__ (sets state["active"] = False, returns False)


attempts = 0


@retry_once
def flaky():
    global attempts
    attempts += 1
    if attempts == 1:
        raise RuntimeError("transient")
    return "ok"


state = {"active": False}
with TempFlag(state) as s:
    assert s["active"] is True
    assert flaky() == "ok"
assert state["active"] is False
print("Lab 24 passed!")
```

<details>
<summary>Trainer Solution</summary>

```python
def retry_once(fn):
    def wrapper(*args, **kwargs):
        try:
            return fn(*args, **kwargs)
        except Exception:
            return fn(*args, **kwargs)
    return wrapper


class TempFlag:
    def __init__(self, state):
        self.state = state

    def __enter__(self):
        self.state["active"] = True
        return self.state

    def __exit__(self, exc_type, exc_val, exc_tb):
        self.state["active"] = False
        return False
```

</details>


---

## Suggested Trainer Use

1. Run a **prediction-first** round: students write answers silently before discussion.
2. Copy and run each standalone block in class to verify predictions immediately.
3. Ask for the technical explanation, not only the output, and flag implementation-dependent behavior.
4. After each section, assign the **Hands-On Lab** (`# TODO` + `assert` checks) before revealing the `<details>` Trainer Solution.
5. For OOP, draw object references, class attributes, instance attributes, and the MRO on the board.

## Suggested Score

- 1 point: correct output/error
- 1 point: correct reasoning
- 1 point: correct technical term
- Bonus: identify portability/implementation caveat
- Lab credit: all `assert` checks pass in the section's Hands-On Lab

**Bank size:** 328 runnable questions + 24 hands-on coding labs.
