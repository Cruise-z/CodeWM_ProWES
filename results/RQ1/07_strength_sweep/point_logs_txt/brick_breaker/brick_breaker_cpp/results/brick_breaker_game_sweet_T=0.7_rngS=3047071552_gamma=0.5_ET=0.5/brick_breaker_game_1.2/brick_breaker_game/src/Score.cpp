#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero points.
 */
Score::Score()
    : points_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score by adding points
 * 
 * Adds the specified number of points to the current score.
 * 
 * @param points The number of points to add
 */
void Score::update(int points) {
    points_ += points;
}

/**
 * @brief Get the current score
 * 
 * Returns the total points accumulated so far.
 * 
 * @return int The current score
 */
int Score::getPoints() const {
    return points_;
}