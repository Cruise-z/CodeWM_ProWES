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
    // Initialize score and tanks destroyed count to zero
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {
    // Destructor implementation - nothing to do for this simple class
}

/**
 * @brief Update the score
 * 
 * This method updates the score based on game events such as destroying tanks.
 */
void Score::update() {
    // Increment the number of tanks destroyed
    ++tanks_destroyed_;
    
    // Increase score by 100 points for each tank destroyed
    score_ += 100;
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