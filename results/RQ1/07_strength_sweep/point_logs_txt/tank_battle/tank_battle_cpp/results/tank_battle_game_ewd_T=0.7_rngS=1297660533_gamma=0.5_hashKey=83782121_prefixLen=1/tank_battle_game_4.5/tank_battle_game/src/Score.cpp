#include "Score.h"

/**
 * @brief Constructs a new Score instance with initial score of zero.
 */
Score::Score()
    : score_(0) {}

/**
 * @brief Updates the score when a tank is destroyed.
 * 
 * Increments the score by one point.
 */
void Score::update() {
    score_++;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score value.
 */
int Score::get_score() const {
    return score_;
}