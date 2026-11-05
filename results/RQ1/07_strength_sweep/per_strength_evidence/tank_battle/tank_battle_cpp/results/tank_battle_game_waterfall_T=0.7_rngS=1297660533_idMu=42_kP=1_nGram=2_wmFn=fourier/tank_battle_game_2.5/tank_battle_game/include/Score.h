#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system for tracking player's score and destroyed tanks
 * 
 * This class manages the scoring logic for the tank game, keeping track
 * of the player's current score and the number of enemy tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Update the score when a tank is destroyed
     * 
     * Increases the score by one point each time this method is called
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