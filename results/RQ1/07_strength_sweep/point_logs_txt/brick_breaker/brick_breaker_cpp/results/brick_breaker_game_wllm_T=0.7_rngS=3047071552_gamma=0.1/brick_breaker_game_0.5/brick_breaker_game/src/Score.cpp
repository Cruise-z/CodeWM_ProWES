#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero
 */
Score::Score()
    : points_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the player's score
 * 
 * Adds the specified points to the current score.
 * 
 * @param points The number of points to add to the score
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