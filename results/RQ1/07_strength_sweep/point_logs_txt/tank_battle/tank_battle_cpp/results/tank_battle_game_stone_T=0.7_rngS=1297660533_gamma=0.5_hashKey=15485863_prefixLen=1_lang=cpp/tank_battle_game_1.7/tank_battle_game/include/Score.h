#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * This class encapsulates the scoring logic, allowing for score updates
 * and retrieval. It provides a simple interface for managing the player's
 * score throughout the game.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of 0.
     */
    Score();

    /**
     * @brief Destroys the Score object.
     */
    ~Score();

    /**
     * @brief Updates the current score by adding the specified points.
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return Current score as an integer
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H