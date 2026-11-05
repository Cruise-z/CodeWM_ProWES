#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score tracking system class
 * 
 * This class handles the scoring logic for the game, allowing
 * points to be added and retrieved.
 */
class Score {
private:
    int score_; ///< Current score value

public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int getScore() const;

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified number of points to the current score.
     * 
     * @param points Number of points to add
     */
    void update(int points);
};

#endif // SCORE_H