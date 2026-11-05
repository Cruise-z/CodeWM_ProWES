#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class keeps track of the player's score and provides
 * functionality to update and retrieve the current score.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the current score by adding the specified points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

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