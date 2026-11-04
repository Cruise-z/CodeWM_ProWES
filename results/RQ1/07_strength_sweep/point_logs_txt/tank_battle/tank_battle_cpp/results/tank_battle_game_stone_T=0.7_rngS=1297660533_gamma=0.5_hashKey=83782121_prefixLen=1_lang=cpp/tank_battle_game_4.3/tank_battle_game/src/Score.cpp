#include "Score.h"

/**
 * @brief Constructs a new Score object with zero initial points
 * 
 * Initializes the score to zero points.
 */
Score::Score()
    : points_(0) {
}

/**
 * @brief Updates the score by adding the specified points
 * 
 * Adds the given points to the current score. Points can be negative
 * to decrease the score.
 * 
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    points_ += points;
}

/**
 * @brief Gets the current score
 * 
 * @return Current score value
 */
int Score::get_points() const {
    return points_;
}