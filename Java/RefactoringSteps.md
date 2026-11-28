# Gilded Rose Refactoring Kata
## Overview Checklist

| # | Refactoring / Step | Code Smell / Motivation | Done |
|---|---|---|---|
| 1 | **Primitive Obsession — Replace Primitive (`int i`) with Object (`Item`)** | Primitive Obsession / Data Clump Indexing | ✅ |
| 2 | **Extract Variable / Constant** | Hard-to-read expressions & Magic Strings/Numbers | ✅ |
| 3 | **Replace Temp with Query** | Long Function & Local Variable Clutter | ✅ |
| 4 | **Rename Method (`updateQuality` -> `passTimeForItem`)** | Confusing / Incomplete Name | ✅ |
| 5 | **Extract Method** | Long Method & Low-Level Mutation Details | ✅ |
| 6 | **Pull Up / Move Method (`decreaseSellIn` before `updateQuality`)** | Temporal Coupling & Split Phase | ✅ |
| 7 | **Consolidate Duplicated Conditionals** | Duplicated Boundary Checks (`< 50`, `> 0`) | ✅ |
| 8 | **Cleanup (`Math.max`)** | Verbose / Cumulative Quality Checks | ✅ |
| 9 | **Replace Nested Conditional with Guard Clause (`Sulfuras`)** | Deeply Nested Conditionals / Special Case | ✅ |
| 10 | **Extract `Aged Brie` Branch** | Interleaved Item-Type Logic | ✅ |
| 11 | **Extract `Backstage Pass` Branch** | Interleaved Item-Type Logic | ✅ |
| 12 | **Replace Conditional with Strategy Pattern** | Switch / Type-Dispatch Proliferation | ✅ |
| 13 | **Add Change (`ConjuredItem`)** | Open-Closed Principle Verification | ✅ |


---
✅
