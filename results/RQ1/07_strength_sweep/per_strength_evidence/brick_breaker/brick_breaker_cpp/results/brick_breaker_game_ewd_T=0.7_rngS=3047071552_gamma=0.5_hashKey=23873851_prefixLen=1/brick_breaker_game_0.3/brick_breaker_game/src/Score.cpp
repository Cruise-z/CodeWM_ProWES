#include "Score.h"

/**
 * @brief Construct a new Score object with default score of 0
 */
Score::Score() : points_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score by adding points
 * 
 * Increases the current score by the specified number of points.
 * 
 * @param points Number of points to add to the score
 */
void Score::update(int points) {
    points_ += points;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::getPoints() const {
    return points_;
}