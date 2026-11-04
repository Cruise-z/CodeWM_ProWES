#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system class
 * 
 * This class manages the game score, tracking how many tanks have been destroyed
 * and calculating the total score based on predefined point values.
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
     * @brief Update the score based on destroyed tanks
     * 
     * Adds points to the score for each tank destroyed. Each tank destroyed
     * awards 100 points.
     * 
     * @param tanks_destroyed Number of tanks destroyed (default is 1)
     */
    void update(int tanks_destroyed = 1);

    /**
     * @brief Reset the score to zero
     * 
     * Sets the current score back to zero.
     */
    void reset();

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H