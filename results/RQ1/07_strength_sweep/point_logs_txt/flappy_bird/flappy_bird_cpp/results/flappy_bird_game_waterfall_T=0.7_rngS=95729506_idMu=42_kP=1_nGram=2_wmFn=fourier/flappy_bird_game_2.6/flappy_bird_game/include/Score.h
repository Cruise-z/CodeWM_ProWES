#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the scoring system in the Flappy Bird game.
 * 
 * This class encapsulates the logic for tracking and updating the player's score
 * based on successful pipe passes.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero.
     */
    Score();

    /**
     * @brief Update the score when the bird passes through a pipe.
     * 
     * This method increments the score when the bird successfully passes through
     * a pipe obstacle.
     */
    void update();

    /**
     * @brief Get the current score.
     * 
     * @return int The current score value.
     */
    int GetScore() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H