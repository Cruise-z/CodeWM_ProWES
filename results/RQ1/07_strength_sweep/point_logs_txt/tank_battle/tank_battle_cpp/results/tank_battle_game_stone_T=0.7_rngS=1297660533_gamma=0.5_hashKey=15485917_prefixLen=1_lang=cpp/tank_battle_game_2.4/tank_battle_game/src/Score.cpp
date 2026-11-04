/*
 * Score.cpp
 * 
 * This file implements the Score class which manages the scoring system in the game.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score() : score_(0), tanks_destroyed_(0) {
    // Initialize score tracking with default values
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {
    // Destructor implementation
}

/**
 * @brief Update the score
 * 
 * This method increments the score when a tank is destroyed.
 */
void Score::update() {
    score_ += 100;  // Example scoring: 100 points per tank destroyed
    tanks_destroyed_++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int The number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}