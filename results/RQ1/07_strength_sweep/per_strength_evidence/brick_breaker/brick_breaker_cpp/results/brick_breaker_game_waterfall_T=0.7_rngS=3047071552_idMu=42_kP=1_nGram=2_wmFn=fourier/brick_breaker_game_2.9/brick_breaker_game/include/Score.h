#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game scoring system
 * 
 * The Score class keeps track of the player's current score and provides
 * methods to update and retrieve the score. It encapsulates the scoring
 * logic and ensures consistent point management throughout the game.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with zero points
     * 
     * Initializes the score to zero points.
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current points value
     */
    int getPoints() const;

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified number of points to the current score.
     * 
     * @param points Points to add to the current score
     */
    void update(int points);
};

#endif // SCORE_H