#include "Score.h"

/**
 * @brief Constructs a new Score object
 * 
 * Initializes the score to zero and sets the destroyed tanks count to zero.
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Updates the score based on game events
 * 
 * This method should be called whenever a scoring event occurs,
 * such as destroying an enemy tank. It increases the score by a
 * predetermined amount.
 */
void Score::update() {
    score_ += 100;  // Award 100 points for each destroyed tank
    tanks_destroyed_++;
}

/**
 * @brief Gets the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed
 * 
 * @return int The number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}