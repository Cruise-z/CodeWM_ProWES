#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class encapsulates the properties and behaviors of the game score,
 * including tracking the current score value and updating it.
 */
class Score {
private:
    int score_; ///< Current score value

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
     * @brief Get the current score value
     * 
     * @return Current score as an integer
     */
    int getValue() const;

    /**
     * @brief Update the score
     * 
     * Adds the specified points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H