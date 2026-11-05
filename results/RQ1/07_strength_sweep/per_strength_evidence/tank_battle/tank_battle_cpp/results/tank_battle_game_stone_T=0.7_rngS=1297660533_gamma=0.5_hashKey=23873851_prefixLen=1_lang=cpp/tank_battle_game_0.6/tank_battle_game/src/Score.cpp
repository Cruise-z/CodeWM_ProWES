#include "Score.h"

/**
 * @brief Constructs a new Score instance with zero score and destroyed tanks count.
 */
Score::Score()
    : score_(0),
      destroyed_tanks_(0) {
}

/**
 * @brief Destroys the Score instance.
 */
Score::~Score() = default;

/**
 * @brief Updates the score when a tank is destroyed.
 * 
 * Increases the score by a fixed amount and increments the count of destroyed tanks.
 */
void Score::update() {
    score_ += 100;  // Fixed score increase per tank destroyed
    destroyed_tanks_++;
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
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}