#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score() : points_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the current score by adding points
 * 
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    points_ += points;
}

/**
 * @brief Get the current score
 * 
 * @return int Current score value
 */
int Score::get_points() const {
    return points_;
}