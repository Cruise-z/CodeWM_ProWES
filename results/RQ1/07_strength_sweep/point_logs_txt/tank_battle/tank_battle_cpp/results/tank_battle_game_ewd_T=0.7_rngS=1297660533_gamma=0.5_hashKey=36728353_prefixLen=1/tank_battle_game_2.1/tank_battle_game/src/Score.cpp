#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score by adding points
 * 
 * @param points The number of points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}