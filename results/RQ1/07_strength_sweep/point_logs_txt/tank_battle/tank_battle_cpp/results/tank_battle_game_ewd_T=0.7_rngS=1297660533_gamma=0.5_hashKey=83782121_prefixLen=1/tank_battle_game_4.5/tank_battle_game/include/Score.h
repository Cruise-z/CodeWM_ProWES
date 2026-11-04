#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Implements the scoring system for the tank game.
 * 
 * This class keeps track of the player's score and the number of tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with initial score of zero.
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed.
     * 
     * Increments the score by one point.
     */
    void update();

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value.
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H