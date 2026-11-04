#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and the number of
 * tanks destroyed during the game.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance.
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Updates the score.
     * 
     * Increments the score by one. This method is typically called
     * when a tank is destroyed.
     */
    void update();

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value.
     */
    int get_score() const;

private:
    int score_;  ///< The current score value.
};

#endif // SCORE_H