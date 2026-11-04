#include "Score.h"

/**
 * @brief Constructs a new Score object with an initial score of zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Destroys the Score object.
 */
Score::~Score() = default;

/**
 * @brief Updates the current score by adding the specified points.
 * 
 * @param points The number of points to add to the current score.
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score as an integer.
 */
int Score::get_score() const {
    return score_;
}