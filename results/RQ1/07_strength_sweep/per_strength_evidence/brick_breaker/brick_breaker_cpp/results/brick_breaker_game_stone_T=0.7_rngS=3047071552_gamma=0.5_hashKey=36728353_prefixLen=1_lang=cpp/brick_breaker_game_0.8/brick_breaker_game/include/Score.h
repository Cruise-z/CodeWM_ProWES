#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the score tracking in the Pong game
 * 
 * This class handles the scoring logic for the game, including
 * updating the score when bricks are destroyed and retrieving
 * the current score.
 */
class Score {
private:
    int score_;  ///< Current score value

public:
    /**
     * @brief Construct a new Score object with initial score of 0
     * 
     * Initializes the score tracker with a starting score of zero.
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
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