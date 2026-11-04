#include "Score.h"

/**
 * @brief Constructs a new Score instance with initial score of 0
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the current score by adding the specified points
 * 
 * @param points The number of points to add to the score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Gets the current score
 * 
 * @return The current score value
 */
int Score::get_score() const {
    return score_;
}