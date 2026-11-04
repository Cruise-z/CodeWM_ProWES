#include "Score.h"

/**
 * @brief Constructs a new Score instance.
 * 
 * Initializes the score to zero and sets the destroyed tanks count to zero.
 */
Score::Score()
    : score_(0),
      destroyed_tanks_(0) {}

/**
 * @brief Updates the score when a tank is destroyed.
 * 
 * Increases the score by a fixed amount and increments the destroyed tanks count.
 */
void Score::update() {
    score_ += 100;  // Fixed score increase per tank destroyed
    destroyed_tanks_++;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score value
 */
int Score::getScore() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed.
 * 
 * @return The count of destroyed tanks
 */
int Score::getDestroyedTanks() const {
    return destroyed_tanks_;
}