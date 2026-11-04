#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero.
 */
Score::Score()
    : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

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