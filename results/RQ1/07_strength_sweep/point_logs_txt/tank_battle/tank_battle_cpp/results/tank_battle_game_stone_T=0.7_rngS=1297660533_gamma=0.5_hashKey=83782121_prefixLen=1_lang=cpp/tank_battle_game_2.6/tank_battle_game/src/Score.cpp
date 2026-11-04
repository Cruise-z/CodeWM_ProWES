#include "Score.h"

/**
 * @brief Constructs a new Score object
 * 
 * Initializes the score to zero and sets the destroyed tanks count to zero.
 */
Score::Score() : score_(0), destroyed_tanks_(0) {}

/**
 * @brief Updates the score
 * 
 * Increments the score by a predefined amount and increases the count
 * of destroyed tanks. This method should be called when a tank is destroyed.
 */
void Score::update() {
    score_ += 100;  // Increment score by 100 points
    destroyed_tanks_++;  // Increment destroyed tanks counter
}

/**
 * @brief Gets the current score
 * 
 * @return int The current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of destroyed tanks
 * 
 * @return int The number of tanks destroyed
 */
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}