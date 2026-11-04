#include "Score.h"

/**
 * @brief Construct a new Score object with default value
 */
Score::Score()
    : points(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score by adding points
 * 
 * Increases the current score by the specified amount
 * 
 * @param points_to_add Number of points to add to the score
 */
void Score::update(int points_to_add) {
    points += points_to_add;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score points
 */
int Score::getPoints() const {
    return points;
}