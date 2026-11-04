#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Updates the score based on game events
     * @param hit true if a tank was hit, false otherwise
     */
    void update(bool hit);

    /**
     * @brief Gets the current score
     * @return the current score
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H