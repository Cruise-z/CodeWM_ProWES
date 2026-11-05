#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system class that tracks the player's score.
 * 
 * The Score class provides functionality to manage and update the player's score
 * in the game. It maintains a cumulative score that can be updated with points.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of zero.
     */
    Score();

    /**
     * @brief Updates the current score by adding points.
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return Current score as an integer
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H