#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the score in the Pong game
 * 
 * This class tracks and updates the player's score throughout the game.
 * It provides functionality to increment the score and retrieve the current value.
 */
class Score {
private:
    int score_; ///< Current score value

public:
    /**
     * @brief Construct a new Score object with initial score of 0
     * 
     * Creates a new score tracker initialized to zero points.
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int getScore() const;

    /**
     * @brief Update the score by adding points
     * 
     * Increases the current score by the specified amount.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H