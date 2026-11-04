#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score() : points_(0) {}

/**
 * @brief Get the current score
 * @return Current score value
 */
int Score::get_points() const {
    return points_;
}

/**
 * @brief Update the score by adding points
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    points_ += points;
}