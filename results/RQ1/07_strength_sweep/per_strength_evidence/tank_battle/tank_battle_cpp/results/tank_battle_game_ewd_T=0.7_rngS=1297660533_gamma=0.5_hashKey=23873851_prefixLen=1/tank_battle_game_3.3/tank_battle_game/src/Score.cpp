/*
 * Score.cpp
 * 
 * This file implements the Score class which manages the game scoring system.
 * It encapsulates the scoring rules and keeps track of the player's score.
 */

#include "Score.h"

/**
 * Constructor for Score
 * Initializes the score to zero
 */
Score::Score() : points(0) {
    // Initialize score to zero as default value
}

/**
 * Destructor for Score
 */
Score::~Score() {
    // No dynamic allocation needed, so nothing to clean up
}

/**
 * Update method
 * Updates the score based on game events
 * 
 * @param amount The amount to add to the score
 */
void Score::update(int amount) {
    points += amount;
}

/**
 * Get points method
 * Retrieves the current score
 * 
 * @return int The current score
 */
int Score::get_points() const {
    return points;
}