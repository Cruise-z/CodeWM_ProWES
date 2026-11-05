#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and provides methods
 * to update the score based on game events such as destroying tanks.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with initial score of zero.
     */
    Score();

    /**
     * @brief Updates the player's score.
     * 
     * Adds the specified points to the current score.
     * 
     * @param points The number of points to add to the score.
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value.
     */
    int get_score() const;

private:
    int score_;  ///< The current score value
};

#endif // SCORE_H