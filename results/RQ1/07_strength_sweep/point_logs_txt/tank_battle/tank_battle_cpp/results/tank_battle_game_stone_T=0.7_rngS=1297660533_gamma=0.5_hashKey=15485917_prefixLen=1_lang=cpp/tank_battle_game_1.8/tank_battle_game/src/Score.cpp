/*
 * Score.cpp
 * 
 * This file implements the Score class, which manages the scoring system in the game.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score() : score_(0) {
    // Initialize score to zero
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {
    // Destructor implementation
}

/**
 * @brief Update the score based on game events
 * 
 * This method increments the score when a tank is destroyed.
 */
void Score::update() {
    score_++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}