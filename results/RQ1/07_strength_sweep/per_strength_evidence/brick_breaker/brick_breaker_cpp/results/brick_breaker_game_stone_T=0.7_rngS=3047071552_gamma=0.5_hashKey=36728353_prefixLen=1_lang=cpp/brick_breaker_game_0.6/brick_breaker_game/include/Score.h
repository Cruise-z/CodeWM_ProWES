#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system in the Pong game
 * 
 * This class handles the tracking and updating of the player's score
 * throughout the game session.
 */
class Score {
private:
    int score_; ///< Current score value

public:
    /**
     * @brief Construct a new Score object with default score of 0
     * 
     * Initializes the score to zero at the start of the game.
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