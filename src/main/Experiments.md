# K-D Tree vs. Brute Force Nearest Neighbor


This report evaluates the performance of a K-D tree implementation compared to brute-force nearest-neighbor search. This experiment was run for dimensions (k = 2, 4, 8, 16) and dataset sizes (n = 10, 100, 1000, 10000).

## Results

### **k = 2**
| n | Build Time | KD-Tree Query | Brute Force Query |
|---|------------|----------------|------------------|
| 10 | 4.093 ms | 4.483 ms | 2.914 ms |
| 100 | 0.657 ms | 4.797 ms | 6.747 ms |
| 1000 | 4.491 ms | 5.634 ms | 30.436 ms |
| 10000 | 27.988 ms | 22.712 ms | 258.725 ms |

---

### **k = 4**
| n | Build Time | KD-Tree Query | Brute Force Query |
|---|------------|----------------|------------------|
| 10 | 0.060 ms | 0.444 ms | 0.313 ms |
| 100 | 0.093 ms | 2.952 ms | 2.481 ms |
| 1000 | 1.133 ms | 10.588 ms | 25.026 ms |
| 10000 | 17.952 ms | 50.486 ms | 293.033 ms |

---

### **k = 8**
| n | Build Time | KD-Tree Query | Brute Force Query |
|---|------------|----------------|------------------|
| 10 | 0.012 ms | 0.645 ms | 0.452 ms |
| 100 | 0.090 ms | 7.012 ms | 9.015 ms |
| 1000 | 1.074 ms | 65.781 ms | 42.694 ms |
| 10000 | 20.842 ms | 474.745 ms | 444.485 ms |

---

### **k = 16**
| n | Build Time | KD-Tree Query | Brute Force Query |
|---|------------|----------------|------------------|
| 10 | 0.011 ms | 1.116 ms | 0.681 ms |
| 100 | 0.066 ms | 10.692 ms | 6.819 ms |
| 1000 | 1.111 ms | 108.579 ms | 71.111 ms |
| 10000 | 19.009 ms | 1144.631 ms | 779.460 ms |

---

# Findings

## Low Dimensions (k = 2, 4)
For points with fewer dimensions (k = 2 and k = 4), KD-tree performance is better than brute force once the number of points becomes moderately large.

For k = 2:

- At n = 10: brute force is slightly faster
- At n = 100: KD-tree becomes slightly faster
- At n = 1000 and 10000: KD-tree wins by a large margin

A similar pattern follows for the results for k = 4.

**Conclusion for small k:**  
KD-trees outperform brute force for large datasets.

## Medium Dimensions (k = 8)
At k = 8:

- KD-tree faster than brute force at n = 100
- Comparable at n = 10,000
- KD-tree slower at n = 10 and n = 1,000

**Conclusion for moderate k:**  
- KD-trees still help, but mainly for large datasets.  
- The advantage is smaller than for low dimensions.

## High Dimensions (k = 16)
KD-trees were slower than brute force for points with a high number of dimensions (k = 16) for all the n values tested.

**Conclusion for high k:**  
KD-trees lose efficiency and brute force becomes faster for points with a high number of dimensions.

# Overall Conclusions

### **KD-Tree Advantages**
KD-trees are preferred over brute force when:

- Dimensionality is low (k ≤ 4)
- Datasets are moderately large (n ≥ 1000)

### **KD-Tree Disadvantages**

KD-trees are nto preferred to brute force when:

- Dimensionality is high (k ≥ 8–16)
- Datasets are small

# Final Summary
KD-trees excel in low-dimensional, large-scale nearest-neighbor searches. Brute force becomes competitive or superior in higher dimensions.

