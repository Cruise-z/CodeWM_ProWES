/*
 * Score.cpp
 * 
 * This file implements the Score class which keeps track of the player's score
 * and the number of tanks destroyed.
 */

#include "Score.h"

/**
 * Default constructor for Score
 * Initializes score to zero and tanks destroyed to zero
 */
Score::Score() : points(0), tanks_destroyed(0) {
    // Initialize score to zero and tanks destroyed to zero
}

/**
 * Default destructor for Score
 */
Score::~Score() {
    // Clean up any resources if needed
}

/**
 * Update the score
 * This method updates the score based on game events
 */
void Score::update() {
    // For now, this is a placeholder implementation
    // In a more complex implementation, this would update the score
    // based on game events like destroying tanks
    points += 10;  // Example: add 10 points for each update
    tanks_destroyed++;  // Example: increment tanks destroyed counter
}

/**
 * Get current points
 * 
 * @return int current score points
 */
int Score::get_points() const {
    return points;
}

/**
 * Get number of tanks destroyed
 * 
 * @return int number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed;
}