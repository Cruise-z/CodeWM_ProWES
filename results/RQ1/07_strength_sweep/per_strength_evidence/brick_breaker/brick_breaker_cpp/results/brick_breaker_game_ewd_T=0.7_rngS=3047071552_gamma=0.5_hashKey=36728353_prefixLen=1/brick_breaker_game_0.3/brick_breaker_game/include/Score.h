#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the player's score in the Pong game
 * 
 * This class handles score tracking, updating, and retrieval for the game
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified points to the current score
     * 
     * @param points The number of points to add to the score
     * @return void
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * Returns the total points accumulated so far
     * 
     * @return int The current score
     */
    int getPoints() const;

private:
    // Current score value
    int points_;
};

#endif // SCORE_H