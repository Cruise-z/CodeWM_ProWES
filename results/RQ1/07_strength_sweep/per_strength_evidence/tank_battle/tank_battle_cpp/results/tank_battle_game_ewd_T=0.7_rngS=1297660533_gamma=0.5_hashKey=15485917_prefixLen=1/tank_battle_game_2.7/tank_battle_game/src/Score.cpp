/*
 * Score.cpp
 *
 * This file implements the Score class which keeps track of the player's score
 * and the number of tanks destroyed.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score() : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score by adding the specified points
 *
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Get the current score
 *
 * @return int Current score value
 */
int Score::get_score() const {
    return score_;
}