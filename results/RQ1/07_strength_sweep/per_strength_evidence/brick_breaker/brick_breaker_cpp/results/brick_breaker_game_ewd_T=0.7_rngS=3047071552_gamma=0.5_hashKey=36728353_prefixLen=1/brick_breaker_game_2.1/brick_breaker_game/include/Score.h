#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the player's score in the Pong game
 * 
 * The Score class handles score tracking, updating, and retrieval
 * during gameplay.
 */
class Score {
private:
    int points_; ///< Current score points

public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified number of points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score points
     */
    int getPoints() const;
};

#endif // SCORE_H