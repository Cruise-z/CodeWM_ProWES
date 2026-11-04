#include "Score.h"

/**
 * @brief Constructs a new Score object with zero points
 */
Score::Score()
    : score_(0) {
}

/**
 * @brief Updates the score when a tank is destroyed
 */
void Score::update() {
    score_ += 100;
}

/**
 * @brief Gets the current score
 * @return The current score value
 */
int Score::get_score() const {
    return score_;
}