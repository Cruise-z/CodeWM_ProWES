#include "Score.h"

/**
 * @brief Constructs a new Score instance.
 * 
 * Initializes the score to zero and sets the number of destroyed tanks to zero.
 */
Score::Score() : score_(0), destroyed_tanks_(0) {}

/**
 * @brief Updates the score when a tank is destroyed.
 * 
 * Increments the score by one point and increases the count of destroyed tanks.
 */
void Score::update() {
    score_ += 1;
    destroyed_tanks_ += 1;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed.
 * 
 * @return The number of tanks destroyed
 */
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}