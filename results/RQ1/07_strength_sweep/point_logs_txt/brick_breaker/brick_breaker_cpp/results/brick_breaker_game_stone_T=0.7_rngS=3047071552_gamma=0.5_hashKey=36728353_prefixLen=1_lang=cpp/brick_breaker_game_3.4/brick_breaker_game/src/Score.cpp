#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero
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
 * Increases the current score by the specified amount
 * 
 * @param points The number of points to add to the score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::getScore() const {
    return score_;
}