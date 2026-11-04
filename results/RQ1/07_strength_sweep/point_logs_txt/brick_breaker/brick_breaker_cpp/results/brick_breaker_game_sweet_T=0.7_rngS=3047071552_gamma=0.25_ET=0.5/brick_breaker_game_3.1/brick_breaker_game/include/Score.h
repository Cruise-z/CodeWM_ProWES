#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the score in the Pong game.
 * 
 * This class encapsulates the current score and provides methods for updating
 * and retrieving the score.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with default score of 0.
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Update the score by adding points.
     * 
     * Increases the current score by the specified number of points.
     * 
     * @param points Number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score.
     * 
     * @return int The current score
     */
    int getScore() const;

private:
    int score_; ///< Current score
};

#endif // SCORE_H