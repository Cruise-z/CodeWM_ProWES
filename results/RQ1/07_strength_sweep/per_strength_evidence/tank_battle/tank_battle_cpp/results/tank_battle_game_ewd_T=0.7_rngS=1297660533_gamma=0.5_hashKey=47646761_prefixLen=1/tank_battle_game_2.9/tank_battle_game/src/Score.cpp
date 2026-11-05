#include "Score.h"

/**
 * @brief Constructs a new Score instance with an initial score of zero.
 * 
 * Initializes the score tracking system with a starting score of 0.
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the score based on the number of tanks destroyed.
 * 
 * Increases the current score by the specified number of tanks multiplied
 * by the points per tank (assumed to be 100 points per tank).
 * 
 * @param tanks_destroyed Number of tanks destroyed to add to the score
 */
void Score::update(int tanks_destroyed) {
    score_ += tanks_destroyed * 100;  // 100 points per tank
}

/**
 * @brief Gets the current score.
 * 
 * Returns the accumulated score since the start of the game.
 * 
 * @return Current score value
 */
int Score::get_score() const {
    return score_;
}