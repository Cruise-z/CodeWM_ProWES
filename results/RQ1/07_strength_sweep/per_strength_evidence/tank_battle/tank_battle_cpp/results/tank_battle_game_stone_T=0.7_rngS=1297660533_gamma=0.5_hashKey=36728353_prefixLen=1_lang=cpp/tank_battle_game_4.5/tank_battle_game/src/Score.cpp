#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score() : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score based on the number of tanks destroyed
 * 
 * Each tank destroyed gives 100 points to the player's score.
 * 
 * @param tanks_destroyed Number of tanks destroyed
 */
void Score::update(int tanks_destroyed) {
    score_ += tanks_destroyed * 100;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::get_score() const {
    return score_;
}