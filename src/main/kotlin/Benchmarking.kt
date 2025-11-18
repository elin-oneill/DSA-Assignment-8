package org.example

import kotlin.random.Random
import kotlin.time.Duration
import kotlin.time.measureTime

/**
 * Benchmark [KDTree] against brute force nearest neighbor.
 * 1000 test points will be generated to test against the training
 * points.
 *
 * @param k: the dimensionality of the dataset to create
 * @param numPoints: the number of points to use to match against
 *   (1000 test points will be used)
 * @return the triple of [Duration] objects where the first specifies
 * the time to build the tree, the second specifies the time it takes
 * to query the tree with 1,000 points, and the third is the time it
 * takes to find the nearest neighbor to these points using the brute
 * force approach.
 */
fun runExperiment(k: Int, numPoints: Int): Triple<Duration, Duration, Duration> {
    // Generate training points
    val trainingPoints = List(numPoints) {
        List(k) { Random.nextDouble(0.0, 1.0) }
    }

    // Generate 1,000 test points
    val testPoints = List(1000) {
        List(k) { Random.nextDouble(0.0, 1.0) }
    }

    val tree = KDTree(k) // Create the K-D Tree

    // Measure K-D Tree build time
    val buildTime = measureTime {
        tree.build(trainingPoints)
    }

    // Measure K-D Tree nearest neighbor query time
    val kdQueryTime = measureTime {
        for (p in testPoints) {
            tree.nearestNeighbor(p)
        }
    }

    // Measure brute force search time
    val bruteTime = measureTime {
        for (p in testPoints) {
            tree.bruteForceNearest(trainingPoints, p)
        }
    }

    return Triple(buildTime, kdQueryTime, bruteTime)
}

fun main() {
    val ks = listOf(2, 4, 8, 16) // dimensions to test
    val pointCounts = listOf(10, 100, 1000, 10000) // dataset sizes to test

    for (k in ks) {
        for (n in pointCounts) {
            println("Running experiment: k=$k, number of points=$n")

            val (build, kdTime, bruteTime) = runExperiment(k, n)

            println("Build time: $build")
            println("KD-tree time: $kdTime")
            println("Brute force time: $bruteTime")
            println()
        }
    }
}
