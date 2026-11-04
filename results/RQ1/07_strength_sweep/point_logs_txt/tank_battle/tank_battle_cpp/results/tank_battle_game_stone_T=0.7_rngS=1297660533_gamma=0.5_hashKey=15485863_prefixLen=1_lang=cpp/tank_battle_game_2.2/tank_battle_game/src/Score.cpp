#include "Score.h"

/**
 * @brief Constructs a new Score object with initial score of zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the current score by adding points.
 * 
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Gets the current score.
 * 
 * @return Current score as an integer
 */
int Score::get_score() const {
    return score_;
}