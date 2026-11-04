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
     * @brief Constructs a new Score instance with initial score of 0
     */
    Score();

    /**
     * @brief Updates the current score by adding the specified points
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Gets the current score
     * 
     * @return The current score value
     */
    int get_score() const;

private:
    int score_;  ///< The current score value
};

#endif // SCORE_H