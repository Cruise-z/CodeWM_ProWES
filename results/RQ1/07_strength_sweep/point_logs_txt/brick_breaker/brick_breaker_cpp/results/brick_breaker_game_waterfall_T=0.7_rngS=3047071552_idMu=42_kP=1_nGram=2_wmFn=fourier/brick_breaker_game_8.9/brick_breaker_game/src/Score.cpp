/*
 * Score.cpp
 *
 * Implementation file for the Score class which manages the game score.
 * This file contains the methods to update and retrieve the current score.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object with zero points.
 */
Score::Score() : points_(0) {}

/**
 * @brief Update the score by adding points.
 *
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    points_ += points;
}

/**
 * @brief Get the current score.
 *
 * @return int Current score points
 */
int Score::getPoints() const {
    return points_;
}