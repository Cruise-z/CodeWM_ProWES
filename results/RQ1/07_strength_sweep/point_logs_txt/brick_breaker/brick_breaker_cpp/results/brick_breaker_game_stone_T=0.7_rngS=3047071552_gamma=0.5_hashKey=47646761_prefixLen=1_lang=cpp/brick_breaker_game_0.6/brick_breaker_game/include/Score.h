#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Handles score tracking and updating logic
 * 
 * The Score class manages the player's score, providing functionality
 * to increment the score and retrieve the current score value.
 */
class Score {
private:
    int score_; ///< Current score value

public:
    /**
     * @brief Construct a new Score object with default initial score
     * 
     * Creates a score tracker with an initial score of 0.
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
     * Increases the current score by the specified number of points.
     * 
     * @param points Number of points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H