#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and provides
 * methods to update and retrieve the current score.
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
     * @brief Updates the current score.
     * 
     * Adds the specified points to the current score.
     * @param points The points to add to the score.
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * Returns the current score value.
     * @return The current score.
     */
    int get_score() const;

private:
    int score_; ///< The current score value.
};

#endif // SCORE_H