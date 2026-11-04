#include "Score.h"

/**
 * @brief Constructs a new Score instance.
 * 
 * Initializes the score to zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the current score.
 * 
 * Adds the specified points to the current score.
 * @param points The points to add to the score.
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Gets the current score.
 * 
 * Returns the current score value.
 * @return The current score.
 */
int Score::get_score() const {
    return score_;
}