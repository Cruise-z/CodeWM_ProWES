#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score()
    : score_(0),
      destroyed_tanks_(0) {
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score when a tank is destroyed
 * 
 * This method increments the score and the destroyed tank count.
 */
void Score::update() {
    score_ += 100;  // Arbitrary points for destroying a tank
    destroyed_tanks_ += 1;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int The number of tanks destroyed
 */
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}