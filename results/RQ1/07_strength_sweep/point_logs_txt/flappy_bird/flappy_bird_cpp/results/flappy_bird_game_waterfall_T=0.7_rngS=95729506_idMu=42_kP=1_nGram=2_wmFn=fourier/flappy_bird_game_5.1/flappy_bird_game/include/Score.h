#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the scoring system in the Flappy Bird game
 * 
 * This class handles the tracking and updating of the player's score
 * throughout the game session.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero
     */
    Score();

    /**
     * @brief Update the score
     * 
     * Increments the score by one point
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int getScore() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H