#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with zero points
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed
     */
    void update();

    /**
     * @brief Gets the current score
     * @return The current score value
     */
    int get_score() const;

private:
    int score_;  //!< The current score value
};

#endif // SCORE_H