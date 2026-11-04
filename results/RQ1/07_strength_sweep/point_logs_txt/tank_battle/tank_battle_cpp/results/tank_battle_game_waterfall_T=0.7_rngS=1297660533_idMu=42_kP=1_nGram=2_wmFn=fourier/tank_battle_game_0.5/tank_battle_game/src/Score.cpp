#include "Score.h"

/**
 * @brief Constructs a new Score instance.
 * 
 * Initializes the score to zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the score by adding the specified points.
 * 
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Gets the current score.
 * 
 * @return Current score value
 */
int Score::get_score() const {
    return score_;
}