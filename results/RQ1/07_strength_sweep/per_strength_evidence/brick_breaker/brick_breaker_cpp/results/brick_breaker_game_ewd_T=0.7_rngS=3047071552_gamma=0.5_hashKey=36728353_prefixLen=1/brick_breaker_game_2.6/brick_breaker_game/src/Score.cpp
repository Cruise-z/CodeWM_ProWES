#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score()
    : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::getScore() const {
    return score_;
}

/**
 * @brief Update the score by adding points
 * 
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}