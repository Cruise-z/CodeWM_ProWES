#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system class
 * 
 * This class keeps track of the player's score and the number of tanks destroyed.
 * It provides methods to update the score and retrieve the current score.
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
     * @brief Update the score based on the number of tanks destroyed
     * 
     * Each tank destroyed increases the score by 100 points.
     * 
     * @param tanks_destroyed Number of tanks destroyed (default is 1)
     */
    void update(int tanks_destroyed = 1);

    /**
     * @brief Reset the score to zero
     */
    void reset();

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int get_score() const;

private:
    int score_; ///< Current score value
};

#endif // SCORE_H