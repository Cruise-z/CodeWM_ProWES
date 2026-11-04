/*
 * Score.cpp
 *
 * Implementation of the Score class that manages the game score.
 * This file contains the state and behavior of the score management,
 * including updating and retrieving the current score.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0.
 *
 * Initializes the score to zero points.
 */
Score::Score() : points_(0) {}

/**
 * @brief Update the score by adding points.
 *
 * Adds the specified number of points to the current score.
 *
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    points_ += points;
}

/**
 * @brief Get the current score.
 *
 * @return int The current score points
 */
int Score::getPoints() const {
    return points_;
}

/**
 * @brief Reset the score to zero.
 *
 * Sets the current score back to zero.
 */
void Score::reset() {
    points_ = 0;
}