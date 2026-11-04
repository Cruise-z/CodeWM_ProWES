#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero
 */
Score::Score()
    : score_(0) {}

/**
 * @brief Update the score when a tank is destroyed
 * 
 * Increases the score by one point each time this method is called
 */
void Score::update() {
    score_ += 1;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::getScore() const {
    return score_;
}