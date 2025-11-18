package org.example

import kotlin.math.pow
import kotlin.math.sqrt

/**
 * Represents a node in the KD-tree.
 *
 * @property point The k-dimensional point stored at this node
 * @property left The left subtree
 * @property right The right subtree
 * @property axis The dimension used to split the data at this node
 */
data class KDNode(
    val point: List<Double>,
    val left: KDNode? = null,
    val right: KDNode? = null,
    val axis: Int = 0
)

/**
 * K-D Tree implementation
 *
 * @property k The number of dimensions of each point
 */
class KDTree(private val k: Int) {
    private var root: KDNode? = null

    /**
     * Builds a KD-tree from a list of points
     *
     * @param points A list of points, each represented as a list of Double values.
     */
    fun build(points: List<List<Double>>) {
        root = buildRecursive(points, depth = 0)
    }

    /**
     * Recursively builds a KD-tree.
     *
     * @param points The points to construct the subtree from
     * @param depth The current depth of the tree
     * @return The root node of the subtree
     */
    private fun buildRecursive(points: List<List<Double>>, depth: Int): KDNode? {
        if (points.isEmpty()) return null // subtree is empty

        val axis = depth % k // determine which dimension to split on

        // Sort the points along the chosen axis, find the median
        val sorted = points.sortedBy { it[axis] }
        val medianIndex = sorted.size / 2

        // Create a node for the median point
        return KDNode(
            point = sorted[medianIndex], // median point
            axis = axis, // dimension used to split
            left = buildRecursive(sorted.subList(0, medianIndex), depth + 1), // pts to left of median
            right = buildRecursive(sorted.subList(medianIndex + 1, sorted.size), depth + 1) // pts to right of median
        )
    }

    /**
     * Finds the nearest neighbor to the given query point using the KD-tree.
     *
     * @param query The k-dimensional query point
     * @return The point in the KD-tree closest to the query
     */
    fun nearestNeighbor(query: List<Double>): List<Double> {
        return nearestRecursive(root, query, root?.point ?: query, Double.MAX_VALUE).first // first = nearest point
    }

    /**
     * Recursively searches for the nearest neighbor.
     *
     * @param node The current node being examined
     * @param query The query point
     * @param bestPoint The best point found so far
     * @param bestDist The distance to the best point found so far
     * @return A Pair containing the nearest point and its distance
     */
    private fun nearestRecursive(
        node: KDNode?,
        query: List<Double>,
        bestPoint: List<Double>,
        bestDist: Double
        ): Pair<List<Double>, Double> {
        if (node == null) return bestPoint to bestDist

        val nodeDist = euclideanDistance(query, node.point)
        var currentBest = bestPoint
        var currentBestDist = bestDist

        // Update best if this node is closer
        if (nodeDist < currentBestDist) {
            currentBest = node.point
            currentBestDist = nodeDist
        }

        // Determine which side of the splitting axis the query is on
        val axis = node.axis
        val diff = query[axis] - node.point[axis] // distance from the query to the splitting plane

        // Choose which side to explore first, left or right
        val (near, far) = if (diff < 0) node.left to node.right else node.right to node.left

        // Recursively search the near subtree.
        val (bestAfterNear, distAfterNear) = nearestRecursive(near, query, currentBest, currentBestDist)

        // Check if we need to explore the far side
        return if (diff.pow(2) < distAfterNear) { // if diff is smaller than the best distance
            nearestRecursive(far, query, bestAfterNear, distAfterNear) // checking far side
        } else {
            bestAfterNear to distAfterNear // return pair of best point and best distance
        }
    }

    /**
     * Computes the Euclidean distance between two k-dimensional points.
     *
     * @param p1 The first k-dimensional point
     * @param p2 The second k-dimensional point
     * @return The Euclidean distance between the two points
     */
    private fun euclideanDistance(p1: List<Double>, p2: List<Double>): Double {
        return sqrt(p1.zip(p2).sumOf { (a, b) -> (a - b).pow(2) })
    }

    /**
     * Brute-force nearest neighbor search.
     *
     * Finds the nearest neighbor by checking every single point in the dataset
     * and calculating its distance to the query point
     *
     * @param points The list of all points to search through.
     * @param query The query point.
     * @return The closest point to the query.
     */
    fun bruteForceNearest(points: List<List<Double>>, query: List<Double>): List<Double> {
        // Initialize the best point as the first point in the list
        var bestPoint = points[0]
        var bestDist = euclideanDistance(bestPoint, query)

        // Check every other point in the dataset
        for (i in 1 until points.size) {
            val dist = euclideanDistance(points[i], query)

            // Update bestDist if a closer point is found
            if (dist < bestDist) {
                bestDist = dist
                bestPoint = points[i]
            }
        }
        return bestPoint
    }
}
