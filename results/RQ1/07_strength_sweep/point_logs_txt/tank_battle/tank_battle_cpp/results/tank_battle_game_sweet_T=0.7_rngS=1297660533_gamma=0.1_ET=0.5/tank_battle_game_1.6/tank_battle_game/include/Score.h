#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and provides
 * functionality to update the score based on game events such as
 * destroying tanks.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score();

    /**
     * @brief Update the score by adding the specified points.
     * 
     * This method adds the given points to the current score.
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score.
     * 
     * @return int The current score
     */
    int get_score() const;

private:
    int score_; ///< The current score
};

#endif // SCORE_H