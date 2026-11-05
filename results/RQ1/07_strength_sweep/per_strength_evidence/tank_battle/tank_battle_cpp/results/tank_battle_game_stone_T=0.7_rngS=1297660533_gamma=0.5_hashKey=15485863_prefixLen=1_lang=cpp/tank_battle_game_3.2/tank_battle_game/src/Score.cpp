#include "Score.h"

/**
 * @brief Constructs a new Score object with initial score of zero
 * 
 * Initializes the score to zero when the object is created.
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the score by adding the specified points
 * 
 * Adds the given points to the current score.
 * 
 * @param points Points to be added to the score
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Gets the current score
 * 
 * Returns the accumulated score so far.
 * 
 * @return Current score value
 */
int Score::get_score() const {
    return score_;
}