#include "Score.h"

/**
 * @brief Constructs a new Score object with an initial score of zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the current score by adding the specified points.
 * 
 * @param points The points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score
 */
int Score::get_score() const {
    return score_;
}