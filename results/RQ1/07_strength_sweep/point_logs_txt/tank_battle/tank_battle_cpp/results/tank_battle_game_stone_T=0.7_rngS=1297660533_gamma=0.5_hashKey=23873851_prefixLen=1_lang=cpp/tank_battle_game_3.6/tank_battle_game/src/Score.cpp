/*
 * Score.cpp
 * 
 * This file implements the Score class which represents the scoring system in the game.
 * It keeps track of the player's score and the number of tanks destroyed.
 */

#include "Score.h"

/**
 * Default constructor for Score
 * Initializes score to zero and tanks destroyed to zero
 */
Score::Score() : points(0), tanks_destroyed(0) {
    // Initialize score and tanks destroyed counters
}

/**
 * Default destructor for Score
 */
Score::~Score() {
    // Clean up score resources if needed
}

/**
 * Updates the score
 * 
 * This method updates the score based on game events.
 * For example, when a tank is destroyed, the score increases.
 */
void Score::update() {
    // In a more complete implementation, this would contain logic
    // to update the score based on game events
    // For now, this is a placeholder implementation
    points += 100;  // Example: add 100 points for each update
    tanks_destroyed++;  // Increment tanks destroyed counter
}

/**
 * Gets the current score
 * 
 * @return int the current score
 */
int Score::get_points() const {
    return points;
}

/**
 * Gets the number of tanks destroyed
 * 
 * @return int the number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed;
}