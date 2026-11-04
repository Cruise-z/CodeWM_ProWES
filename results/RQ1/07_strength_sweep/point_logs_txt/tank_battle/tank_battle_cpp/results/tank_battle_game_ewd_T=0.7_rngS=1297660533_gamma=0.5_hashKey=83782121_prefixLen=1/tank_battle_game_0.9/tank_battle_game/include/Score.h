#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game.
 * 
 * The Score class keeps track of the player's score and provides methods
 * to update the score based on game events such as destroying tanks.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score();

    /**
     * @brief Update the score based on the number of tanks destroyed.
     * 
     * Each tank destroyed increases the score by 100 points.
     * 
     * @param tanks_destroyed Number of tanks destroyed
     */
    void update(int tanks_destroyed);

    /**
     * @brief Reset the score to zero.
     */
    void reset();

    /**
     * @brief Get the current score.
     * 
     * @return The current score value
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H