/*
 * Score.cpp
 * 
 * Implementation of the Score class that keeps track of the player's score
 * and the number of tanks destroyed.
 */

#include "Score.h"

/**
 * Constructor for Score class
 * 
 * Initializes the score to zero and tanks destroyed to zero.
 */
Score::Score() : points(0), tanks_destroyed(0) {
    // Constructor body intentionally left empty
    // All initialization is done via member initializer list
}

/**
 * Update the score
 * 
 * Increases the score by the specified amount.
 * 
 * @param amount The amount to add to the score
 */
void Score::update(int amount) {
    points += amount;
}

/**
 * Get the current score
 * 
 * @return The current score points
 */
int Score::get_points() const {
    return points;
}

/**
 * Increment the tanks destroyed counter
 * 
 * Increases the number of tanks destroyed by one.
 */
void Score::increment_tanks_destroyed() {
    tanks_destroyed++;
}

/**
 * Get the number of tanks destroyed
 * 
 * @return The number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed;
}