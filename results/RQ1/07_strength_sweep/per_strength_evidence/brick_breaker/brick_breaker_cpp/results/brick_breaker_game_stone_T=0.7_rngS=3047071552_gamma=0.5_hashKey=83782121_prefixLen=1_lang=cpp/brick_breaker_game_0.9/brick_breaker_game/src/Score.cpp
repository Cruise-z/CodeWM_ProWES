/*
 * Implementation of the Score class for the Pong game.
 * This file contains the implementation of all Score member functions.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object with default value
 */
Score::Score() : score_(0) {}

/**
 * @brief Get the current score
 * 
 * @return int Current score
 */
int Score::getScore() const {
    return score_;
}

/**
 * @brief Update the score by adding points
 * 
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}