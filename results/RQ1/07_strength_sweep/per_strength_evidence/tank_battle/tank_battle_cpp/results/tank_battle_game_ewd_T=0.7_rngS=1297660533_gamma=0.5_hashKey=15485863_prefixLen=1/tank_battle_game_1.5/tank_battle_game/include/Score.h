#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * This class encapsulates the scoring logic including tracking the current score
 * and updating it based on game events
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Updates the current score by adding the specified points
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Gets the current score
     * 
     * @return The current score as an integer
     */
    int get_score() const;

private:
    int score_;  ///< Current score of the player
};

#endif // SCORE_H