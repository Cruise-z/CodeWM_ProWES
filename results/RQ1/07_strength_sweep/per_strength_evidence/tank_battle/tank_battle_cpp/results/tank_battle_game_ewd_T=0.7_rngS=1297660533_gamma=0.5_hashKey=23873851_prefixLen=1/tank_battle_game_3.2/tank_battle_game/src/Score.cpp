/*
 * Score.cpp
 * 
 * This file implements the Score class which manages the scoring system
 * for the TankGame. It keeps track of the player's score and the number of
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
 * Updates the score
 * 
 * This method updates the player's score when a tank is destroyed.
 */
void Score::update() {
    // Increment the number of tanks destroyed
    tanks_destroyed_++;
    
    // Increment the score by a fixed amount (e.g., 100 points per tank)
    score_ += 100;
}

/**
 * Gets the current score
 * 
 * This method returns the current score of the player.
 * 
 * @return int the current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * Gets the number of tanks destroyed
 * 
 * This method returns the number of tanks that have been destroyed.
 * 
 * @return int the number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}