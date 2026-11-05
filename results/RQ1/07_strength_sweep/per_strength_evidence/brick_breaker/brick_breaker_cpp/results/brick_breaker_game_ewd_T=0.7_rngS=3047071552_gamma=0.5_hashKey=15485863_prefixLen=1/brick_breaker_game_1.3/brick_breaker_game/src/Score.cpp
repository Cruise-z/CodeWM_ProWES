#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero.
 */
Score::Score() : points_(0) {}

/**
 * @brief Get the current score
 * 
 * @return int The current score points
 */
int Score::getPoints() const {
    return points_;
}

/**
 * @brief Update the score
 * 
 * Adds the specified points to the current score.
 * 
 * @param points Points to add to the score
 */
void Score::update(int points) {
    points_ += points;
}