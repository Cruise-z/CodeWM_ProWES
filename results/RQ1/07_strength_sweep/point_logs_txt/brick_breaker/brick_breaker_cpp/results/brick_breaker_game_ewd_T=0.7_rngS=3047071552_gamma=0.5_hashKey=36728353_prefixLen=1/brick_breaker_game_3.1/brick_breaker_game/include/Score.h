#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the player's score in the Pong game
 * 
 * The Score class handles score tracking, updating, and retrieval
 * for the player's performance in the game.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Get the current score
     * 
     * @return int The current points scored by the player
     */
    int getPoints() const;

    /**
     * @brief Update the score by adding points
     * 
     * Increases the current score by the specified amount
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

private:
    // Current score value
    int points_;  ///< The player's current score
};

#endif // SCORE_H