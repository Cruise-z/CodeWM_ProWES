#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and the number of
 * tanks destroyed. It provides methods to update the score and retrieve
 * the current score value.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with initial score of 0.
     */
    Score();

    /**
     * @brief Updates the score by the specified amount.
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value
     */
    int get_score() const;

private:
    int score_;  ///< The current score value
};

#endif // SCORE_H