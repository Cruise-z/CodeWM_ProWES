/*
 * Score.cpp
 *
 * Implementation of the Score class that manages the game score.
 * This file implements the logic for updating and retrieving the player's score.
 */

#include "Score.h"

/**
 * Construct a new Score object with initial score of zero.
 */
Score::Score() : points_(0) {}

/**
 * Update the score by adding points.
 *
 * Increases the current score by the specified number of points.
 *
 * @param points Number of points to add to the score
 * @return void
 */
void Score::update(int points) {
    points_ += points;
}

/**
 * Get the current score.
 *
 * @return int The current score points
 */
int Score::get_score() const {
    return points_;
}