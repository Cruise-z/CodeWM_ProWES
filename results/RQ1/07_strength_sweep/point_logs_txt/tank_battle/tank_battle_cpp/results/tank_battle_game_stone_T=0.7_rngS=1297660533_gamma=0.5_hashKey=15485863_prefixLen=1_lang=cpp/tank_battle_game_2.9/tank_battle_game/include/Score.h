#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class handles the tracking and updating of the player's score
 * including methods to retrieve the current score and update it.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Updates the current score
     * 
     * Adds the specified points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);

    /**
     * @brief Gets the current score
     * 
     * @return Current score value
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H