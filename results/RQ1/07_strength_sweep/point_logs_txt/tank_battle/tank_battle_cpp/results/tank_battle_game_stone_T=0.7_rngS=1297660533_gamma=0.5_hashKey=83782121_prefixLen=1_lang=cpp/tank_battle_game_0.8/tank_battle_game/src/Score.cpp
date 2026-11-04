#include "Score.h"

/**
 * @brief Constructs a new Score instance.
 * 
 * Initializes the score to zero and the number of destroyed tanks to zero.
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Updates the score when a tank is destroyed.
 * 
 * Increases the score by the points awarded for destroying a tank
 * and increments the count of destroyed tanks.
 */
void Score::update() {
    score_ += 100;  // Award 100 points for each tank destroyed
    tanks_destroyed_++;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score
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