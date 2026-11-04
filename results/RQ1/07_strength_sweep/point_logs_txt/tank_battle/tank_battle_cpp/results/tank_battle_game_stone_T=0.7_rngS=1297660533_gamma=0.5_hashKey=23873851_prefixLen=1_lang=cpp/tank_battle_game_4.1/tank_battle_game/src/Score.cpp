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
 *
 * Initializes the score system with default values.
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {
}

/**
 * Destructor for Score
 *
 * Cleans up any resources used by the score system.
 */
Score::~Score() {
    // No dynamic memory allocation in this simple implementation
    // But kept for consistency and future extensibility
}

/**
 * Update the score
 *
 * This method updates the player's score based on the action performed,
 * such as destroying a tank.
 */
void Score::update() {
    // In a more complete implementation, this would contain logic to
    // update the score based on game events
    // For now, we'll just increment the tanks destroyed counter
    // and assume a fixed point value per tank destroyed
    ++tanks_destroyed_;
    score_ += 100; // Example scoring: 100 points per tank destroyed
}

/**
 * Get the current score
 *
 * @return int The current score of the player
 */
int Score::get_score() const {
    return score_;
}

/**
 * Get the number of tanks destroyed
 *
 * @return int The number of tanks destroyed by the player
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}