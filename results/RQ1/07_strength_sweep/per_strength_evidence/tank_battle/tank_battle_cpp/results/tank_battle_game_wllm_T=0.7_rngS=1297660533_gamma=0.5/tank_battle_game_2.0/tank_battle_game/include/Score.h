#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game.
 * 
 * This class encapsulates the scoring logic, keeping track of the player's
 * current score and providing methods to update it.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with zero initial score.
     * 
     * Initializes the score to 0 points.
     */
    Score();

    /**
     * @brief Gets the current score.
     * 
     * @return The current score as an integer
     */
    int get_score() const;

    /**
     * @brief Updates the score by adding the specified points.
     * 
     * @param points The number of points to add to the current score
     */
    void update(int points);

private:
    int score_;  ///< Current score of the player
};

#endif // SCORE_H