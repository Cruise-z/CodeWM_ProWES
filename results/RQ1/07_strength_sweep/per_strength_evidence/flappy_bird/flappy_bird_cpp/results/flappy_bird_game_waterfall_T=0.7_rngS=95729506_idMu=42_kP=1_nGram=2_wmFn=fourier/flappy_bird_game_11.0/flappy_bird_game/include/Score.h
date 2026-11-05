#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the game score and scoring logic.
 * 
 * This class encapsulates the behavior and state of the game scoring system,
 * including tracking the current score and updating it based on game events.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object.
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score();

    /**
     * @brief Update the score based on game events.
     * 
     * This method should be called when a scoring event occurs,
     * such as when the bird passes through a pipe.
     */
    void update();

    /**
     * @brief Get the current score.
     * 
     * @return int The current game score.
     */
    int getScore() const;

private:
    int score;  ///< Current game score
};

#endif // SCORE_H