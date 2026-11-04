#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class encapsulates the scoring system, allowing points to be added
 * and retrieved. It provides a simple interface for updating and querying
 * the current score.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero points.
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
     * Returns the total points accumulated so far.
     * 
     * @return int The current score
     */
    int getPoints() const;

private:
    // Current score
    int points_;
};

#endif // SCORE_H