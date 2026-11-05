#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class encapsulates the score tracking functionality,
 * allowing points to be added and retrieved.
 */
class Score {
private:
    int points_;     ///< Current score points

public:
    /**
     * @brief Construct a new Score object with default value
     * 
     * Creates a score object initialized to 0 points.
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
     * Returns the total points accumulated so far.
     * 
     * @return int Current score
     */
    int getPoints() const;
};

#endif // SCORE_H