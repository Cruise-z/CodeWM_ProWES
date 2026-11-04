/*
 * Score.cpp
 * 
 * This file implements the Score class which manages the scoring system in the game.
 * It encapsulates the behavior of updating and tracking the player's score.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero.
 */
Score::Score() : score_(0) {
    // Constructor implementation
    // Initialize score to zero as default value
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {
    // Destructor implementation
    // No dynamic memory to clean up in this simple implementation
}

/**
 * @brief Update the score
 * 
 * This method updates the score based on game events.
 * For example, when a tank is destroyed, the score might increase.
 * Implementation details are left to the concrete implementation.
 */
void Score::update() {
    // Increment the score by 10 points for each update
    // This is a simple implementation - in a real game this might be more complex
    score_ += 10;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}