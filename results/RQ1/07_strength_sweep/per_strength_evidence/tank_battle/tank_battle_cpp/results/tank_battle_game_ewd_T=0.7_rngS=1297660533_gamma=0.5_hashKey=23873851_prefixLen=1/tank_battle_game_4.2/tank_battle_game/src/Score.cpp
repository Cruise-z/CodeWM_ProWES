/*
 * Score.cpp
 *
 * This file implements the Score class which manages the scoring system
 * in the TankGame. It keeps track of the player's score and the number of
 * tanks destroyed.
 */

#include "Score.h"

/**
 * Constructor for Score
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {
}

/**
 * Destructor for Score
 */
Score::~Score() {
    // No dynamic memory allocation in this implementation,
    // so nothing needs to be explicitly deleted
}

/**
 * Updates the score
 *
 * This method updates the player's score based on game events,
 * such as destroying enemy tanks.
 */
void Score::update() {
    // For now, we'll just increment the score and tanks destroyed count
    // In a more complete implementation, this would be based on game events
    score_ += 100;  // Add 100 points for each event
    tanks_destroyed_++;
}

/**
 * Gets the current score
 *
 * @return int the current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * Gets the number of tanks destroyed
 *
 * @return int the number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}