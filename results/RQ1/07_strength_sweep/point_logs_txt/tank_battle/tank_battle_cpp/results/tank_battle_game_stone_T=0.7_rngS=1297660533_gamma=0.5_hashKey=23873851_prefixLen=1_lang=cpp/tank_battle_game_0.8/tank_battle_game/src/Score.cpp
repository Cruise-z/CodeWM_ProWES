#include "Score.h"

/**
 * @brief Constructs a new Score instance.
 * 
 * Initializes the score to zero and the destroyed tanks count to zero.
 */
Score::Score()
    : score_(0),
      destroyed_tanks_(0) {}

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
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}

/**
 * @brief Updates the score when a tank is destroyed.
 * 
 * Increases the score by the specified amount and increments the
 * destroyed tanks counter.
 * 
 * @param points The points to add to the score
 */
void Score::update(int points) {
    score_ += points;
    destroyed_tanks_++;
}