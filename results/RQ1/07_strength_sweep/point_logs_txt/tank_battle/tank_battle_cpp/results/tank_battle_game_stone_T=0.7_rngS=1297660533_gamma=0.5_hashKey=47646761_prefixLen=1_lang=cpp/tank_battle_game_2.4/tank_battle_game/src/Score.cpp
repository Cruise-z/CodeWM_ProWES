#include "Score.h"

/**
 * @brief Constructs a new Score object with initial score of 0
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the score based on whether a hit occurred
 * @param hit true if projectile hit target, false otherwise
 */
void Score::update(bool hit) {
    if (hit) {
        score_ += kPointsPerHit;
    }
}

/**
 * @brief Gets the current score
 * @return Current score value
 */
int Score::get_score() const {
    return score_;
}