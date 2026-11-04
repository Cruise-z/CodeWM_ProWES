#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system class
 * 
 * This class manages the game score, providing functionality to update and retrieve
 * the current score. It encapsulates the scoring rules and state of the game.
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
     * @brief Get the current score
     * 
     * @return int representing the current score
     */
    int get_score() const;

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

private:
    // Current score value
    int score_;
};

#endif // SCORE_H