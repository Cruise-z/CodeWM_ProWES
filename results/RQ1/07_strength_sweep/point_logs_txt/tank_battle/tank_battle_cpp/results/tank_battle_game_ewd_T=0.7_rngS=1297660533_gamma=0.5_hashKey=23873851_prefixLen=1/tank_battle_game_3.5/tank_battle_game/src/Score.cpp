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
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * Destructor for Score
 */
Score::~Score() {}

/**
 * Update the score
 *
 * This method updates the player's score when a tank is destroyed.
 */
void Score::update() {
    score_ += 100;  // Add 100 points for each tank destroyed
    tanks_destroyed_++;
}

/**
 * Get the current score
 *
 * @return the current score as an integer
 */
int Score::get_score() const {
    return score_;
}

/**
 * Get the number of tanks destroyed
 *
 * @return the number of tanks destroyed as an integer
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}