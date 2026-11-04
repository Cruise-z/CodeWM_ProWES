/*
 * Score.cpp
 *
 * This file implements the Score class, which manages the scoring system
 * in the TankGame.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score()
    : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Get the current score
 *
 * @return Current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Update the score by adding the specified points
 *
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}