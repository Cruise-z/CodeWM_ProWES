#include "Score.h"

/**
 * @brief Construct a new Score object with initial values
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score when a tank is destroyed
 * 
 * This method increments the score and the destroyed tank counter
 * when a tank is successfully destroyed in the game.
 */
void Score::update() {
    score_ += 100;  // Award 100 points per tank destroyed
    tanks_destroyed_++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int The count of destroyed tanks
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}