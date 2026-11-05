#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the scoring system in the Flappy Bird game.
 * 
 * This class handles the tracking and updating of the player's score
 * based on successful pipe passes.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Update the score when the bird successfully passes a pipe
     * 
     * Increments the internal score counter by one each time this method is called.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int GetScore() const;

private:
    int score;  ///< Current score value
};

#endif // SCORE_H