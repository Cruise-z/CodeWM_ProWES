/*
 * Score.cpp
 * 
 * This file implements the Score class, which manages the scoring system in the game.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero.
 */
Score::Score()
    : score_(0) {
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {
    // Destructor implementation - nothing to do for simple integer
}

/**
 * @brief Update the score
 * 
 * This method handles the logic for updating the score,
 * typically when a tank is destroyed.
 */
void Score::update() {
    // Increment the score by 10 points for each tank destroyed
    score_ += 10;
}

/**
 * @brief Get the current score
 * 
 * @return The current score value
 */
int Score::get_score() const {
    return score_;
}