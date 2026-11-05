#include "Score.h"

/**
 * @brief Constructs a new Score object with initial score of 0
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the score by adding points
 * 
 * @param points The points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Gets the current score
 * 
 * @return The current score
 */
int Score::get_score() const {
    return score_;
}