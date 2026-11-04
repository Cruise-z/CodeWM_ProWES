#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the scoring system in the game.
 * 
 * This class encapsulates the behavior and state of the score,
 * including incrementing points and retrieving the current score value.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero.
     */
    Score();

    /**
     * @brief Update the score by incrementing it.
     * 
     * This method should be called when the bird successfully passes through a pipe.
     */
    void update();

    /**
     * @brief Get the current score value.
     * 
     * @return int The current score of the game.
     */
    int getScore() const;

private:
    int score_value;  ///< Current score value
};

#endif // SCORE_H