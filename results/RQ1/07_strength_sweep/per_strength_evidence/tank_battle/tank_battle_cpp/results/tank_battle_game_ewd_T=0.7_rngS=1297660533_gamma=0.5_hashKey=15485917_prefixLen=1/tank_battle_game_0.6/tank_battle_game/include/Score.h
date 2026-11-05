#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and provides
 * methods to update the score based on game events such as destroying tanks.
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
     * 
     * Cleans up any resources held by the score manager.
     */
    ~Score();

    /**
     * @brief Update the score
     * 
     * Adds points to the current score.
     * 
     * @param points The number of points to add
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int get_score() const;

private:
    // Current score
    int score_;
};

#endif // SCORE_H