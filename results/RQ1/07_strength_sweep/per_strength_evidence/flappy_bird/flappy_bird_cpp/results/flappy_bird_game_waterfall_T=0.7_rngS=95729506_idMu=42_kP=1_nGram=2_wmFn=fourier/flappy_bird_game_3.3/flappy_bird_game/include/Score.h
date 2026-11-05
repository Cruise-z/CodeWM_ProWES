#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the scoring system in the game.
 * 
 * This class handles the logic for updating and tracking the player's score
 * during gameplay.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Update the score, typically called when the bird passes through pipes
     * 
     * This method increments the internal score counter when a scoring event occurs.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int getScore() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H