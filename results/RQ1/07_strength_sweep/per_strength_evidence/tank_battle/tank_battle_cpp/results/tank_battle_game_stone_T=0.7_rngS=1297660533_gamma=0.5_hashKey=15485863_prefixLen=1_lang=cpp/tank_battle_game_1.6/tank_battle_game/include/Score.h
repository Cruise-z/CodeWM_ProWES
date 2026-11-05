#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * This class keeps track of the player's score and provides methods to update it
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
     * @param points The points to add to the current score
     */
    void update(int points);

    /**
     * @brief Gets the current score
     * 
     * @return The current score
     */
    int get_score() const;

private:
    int score_;  ///< Current score of the player
};

#endif // SCORE_H