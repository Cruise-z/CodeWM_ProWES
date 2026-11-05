#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class encapsulates the scoring functionality of the game,
 * allowing points to be added and retrieved.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with zero points
     */
    Score();

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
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