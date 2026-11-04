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
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Update the score by adding the specified points
 * 
 * This method adds the given points to the current score.
 * 
 * @param points The points to add to the score
 */
void Score::update(int points) {
    score_ += points;
}