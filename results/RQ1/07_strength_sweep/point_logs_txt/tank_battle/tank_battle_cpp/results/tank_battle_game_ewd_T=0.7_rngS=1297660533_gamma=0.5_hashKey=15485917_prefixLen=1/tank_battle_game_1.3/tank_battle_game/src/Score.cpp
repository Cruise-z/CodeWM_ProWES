#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero
 */
Score::Score() : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {}

/**
 * @brief Update the score by adding the specified points
 * 
 * This method increases the current score by the given amount.
 * 
 * @param points The number of points to add to the score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Get the current score
 * 
 * This method returns the current score value.
 * 
 * @return int The current score
 */
int Score::get_score() const {
    return score_;
}