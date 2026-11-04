#include "Score.h"

/**
 * @brief Constructs a new Score object with zero initial score.
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {}

/**
 * @brief Updates the score when a tank is destroyed.
 * 
 * This method increases the score by a fixed amount when a tank is destroyed.
 */
void Score::update() {
    score_ += 100;  // Fixed points for destroying a tank
    tanks_destroyed_++;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score as an integer.
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed.
 * 
 * @return The number of tanks destroyed as an integer.
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}