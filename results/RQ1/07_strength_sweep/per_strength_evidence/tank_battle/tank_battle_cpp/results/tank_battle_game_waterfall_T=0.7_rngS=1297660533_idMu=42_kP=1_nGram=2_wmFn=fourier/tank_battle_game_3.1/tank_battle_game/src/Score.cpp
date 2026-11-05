#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score() : score_(0) {}

/**
 * @brief Get the current score
 * 
 * @return Current score as an integer
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Update the score by incrementing it by 1
 */
void Score::update() {
    score_++;
}