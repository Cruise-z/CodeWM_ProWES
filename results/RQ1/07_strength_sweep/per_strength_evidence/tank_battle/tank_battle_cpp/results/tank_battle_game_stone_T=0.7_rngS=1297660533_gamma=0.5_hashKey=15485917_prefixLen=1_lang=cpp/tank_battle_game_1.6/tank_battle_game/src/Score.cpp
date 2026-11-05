/*
 * Score.cpp
 * 
 * This file implements the Score class which manages the scoring system
 * in the TankGame application.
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
    // Destructor implementation (empty in this simple case)
}

/**
 * @brief Update the score
 * 
 * This method handles the logic for updating the score when a tank is destroyed.
 */
void Score::update() {
    // Increment the number of tanks destroyed
    tanks_destroyed_++;
    
    // Increase the score by 100 points for each tank destroyed
    score_ += 100;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int The count of destroyed tanks
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}