#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system for tracking player's score and destroyed tanks
 * 
 * This class encapsulates the scoring logic for the tank game,
 * keeping track of the player's current score and updating it
 * when tanks are destroyed.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Update the score by adding points for destroyed tanks
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H