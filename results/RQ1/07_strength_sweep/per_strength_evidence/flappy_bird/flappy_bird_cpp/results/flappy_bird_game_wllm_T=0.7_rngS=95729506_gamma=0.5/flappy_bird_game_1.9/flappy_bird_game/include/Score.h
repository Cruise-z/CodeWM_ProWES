#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score system class
 * 
 * This class handles the scoring logic for the Flappy Bird game,
 * tracking and updating the player's score.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     */
    Score();

    /**
     * @brief Update the score
     * 
     * This method increments the score when the bird passes a pipe.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int getScore() const;

    /**
     * @brief Reset the score to zero
     */
    void reset();

private:
    int score_;  //!< Current score of the player
};

#endif // SCORE_H