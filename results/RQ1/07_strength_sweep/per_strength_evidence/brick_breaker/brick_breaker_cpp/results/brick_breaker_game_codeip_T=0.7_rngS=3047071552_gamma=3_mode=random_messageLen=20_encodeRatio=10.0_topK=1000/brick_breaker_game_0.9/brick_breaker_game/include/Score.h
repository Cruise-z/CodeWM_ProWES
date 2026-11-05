#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * The Score class handles updating and tracking the player's score
 * throughout the game session.
 */
class Score {
private:
    int points_;  ///< Current score points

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
     * Increases the current score by the specified amount.
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score points
     */
    int getPoints() const;
};

#endif // SCORE_H