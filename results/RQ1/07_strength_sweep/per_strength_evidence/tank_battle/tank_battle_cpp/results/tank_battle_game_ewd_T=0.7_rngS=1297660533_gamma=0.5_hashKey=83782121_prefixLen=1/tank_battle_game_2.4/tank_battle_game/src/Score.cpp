#include "Score.h"
#include <cmath>

/**
 * @brief Constructs a new Score instance.
 * 
 * Initializes the score to zero and sets the destroyed tanks count to zero.
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Updates the score based on game events.
 * 
 * This method should be called whenever a tank is destroyed to increment
 * the score and destroyed tanks counter.
 */
void Score::update() {
    score_ += 100;  // Award 100 points for each tank destroyed
    tanks_destroyed_++;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score value.
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed.
 * 
 * @return The number of tanks destroyed so far.
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}