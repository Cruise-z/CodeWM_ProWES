#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the player's score in the Pong game
 * 
 * This class encapsulates the score tracking functionality,
 * allowing points to be added and retrieved.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified number of points to the current score.
     * 
     * @param points The number of points to add
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int getPoints() const;

private:
    // Current score value
    int points_;  ///< Total points accumulated by the player
};

#endif // SCORE_H