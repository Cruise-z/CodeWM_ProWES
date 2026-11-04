#include "Score.h"

/**
 * @brief Constructs a new Score instance.
 * 
 * Initializes the score to zero and sets the destroyed tanks count to zero.
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Updates the score when a tank is destroyed.
 * 
 * This method increments the score by a fixed amount and increases
 * the count of destroyed tanks.
 */
void Score::update() {
    score_ += 100;  // Fixed score increment for destroying a tank
    tanks_destroyed_++;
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
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}