#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class handles updating and retrieving the player's score
 * based on game events such as destroying tanks.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Updates the score by adding the specified points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Gets the current score
     * 
     * @return Current score value
     */
    int get_score() const;

private:
    int score_; //!< Current score value
};

#endif // SCORE_H