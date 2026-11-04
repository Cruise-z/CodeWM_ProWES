#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class encapsulates the game's scoring logic, allowing
 * for updating and retrieving the current score.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with an initial score of 0.
     */
    Score();

    /**
     * @brief Updates the current score by adding the specified points.
     * 
     * @param points The points to add to the current score
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score as an integer
     */
    int get_score() const;

private:
    int score_;  ///< Current score of the game
};

#endif // SCORE_H