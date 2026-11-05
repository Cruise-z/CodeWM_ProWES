#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with zero points
     */
    Score();

    /**
     * @brief Updates the score based on game events
     */
    void update();

    /**
     * @brief Gets the current score
     * @return The current score value
     */
    int get_score() const;

private:
    int score_;  ///< The current score value
};

#endif // SCORE_H