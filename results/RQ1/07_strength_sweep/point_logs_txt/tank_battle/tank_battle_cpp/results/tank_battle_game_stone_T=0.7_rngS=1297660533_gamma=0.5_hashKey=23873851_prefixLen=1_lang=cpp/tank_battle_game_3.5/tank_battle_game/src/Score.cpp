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
    // Initialize score to zero and tanks destroyed to zero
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
    // Increment the score by 100 points for each tank destroyed
    // This is a simple scoring rule for demonstration purposes
    points += 100;
    
    // Increment the number of tanks destroyed
    tanks_destroyed++;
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