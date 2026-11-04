#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero
 */
Score::Score() : score_(0) {
    // Initialize score to zero as per design
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {
    // No dynamic memory allocation, so nothing to clean up
}

/**
 * @brief Update the score by adding points
 * 
 * This method adds the specified points to the current score.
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