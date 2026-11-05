#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score()
    : score_(0) {
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score
 * 
 * This method increments the score by one each time it's called.
 */
void Score::update() {
    score_++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::getScore() const {
    return score_;
}