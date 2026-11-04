#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * This class keeps track of the player's score and updates it based on game events
 * such as destroying enemy tanks.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * This method adds the specified points to the current score.
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * This method returns the current score value.
     * 
     * @return int The current score
     */
    int get_score() const;

private:
    // Private member variable to store the current score
    int score_;
};

#endif // SCORE_H