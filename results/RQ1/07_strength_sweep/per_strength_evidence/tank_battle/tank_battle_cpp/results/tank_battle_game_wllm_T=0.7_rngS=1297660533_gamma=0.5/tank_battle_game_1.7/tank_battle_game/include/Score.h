#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system class for tracking player's score
 * 
 * This class encapsulates the behavior of the scoring system,
 * allowing updates to the player's score based on game events.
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
     * @brief Update the player's score
     * 
     * This method adds the specified points to the current score.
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