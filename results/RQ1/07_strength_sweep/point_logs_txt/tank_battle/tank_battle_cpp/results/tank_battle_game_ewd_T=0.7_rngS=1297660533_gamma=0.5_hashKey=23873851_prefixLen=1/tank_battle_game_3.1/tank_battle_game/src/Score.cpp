/*
 * Score.cpp
 * 
 * This file implements the Score class which manages the scoring system in the game.
 * It keeps track of the player's score and the number of tanks destroyed.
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
 * 
 * @param points The number of points to add to the score
 */
void Score::update(int points) {
    score_ += points;
    tanks_destroyed_++;
}

/**
 * Get the current score
 * 
 * This method returns the current score of the player.
 * 
 * @return The current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * Get the number of tanks destroyed
 * 
 * This method returns the number of enemy tanks that have been destroyed.
 * 
 * @return The number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}