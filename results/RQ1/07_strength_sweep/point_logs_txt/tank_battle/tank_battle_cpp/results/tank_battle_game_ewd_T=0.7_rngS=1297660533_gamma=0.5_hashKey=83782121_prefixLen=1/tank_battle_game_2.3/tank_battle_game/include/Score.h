#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Keeps track of the player's score and the number of tanks destroyed.
 * 
 * This class implements the scoring system for the game, updating points
 * when tanks are destroyed and maintaining the current score.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with zero initial score.
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed.
     * 
     * This method increases the score by a fixed amount when a tank is destroyed.
     */
    void update();

    /**
     * @brief Gets the current score.
     * 
     * @return The current score as an integer.
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed.
     * 
     * @return The number of tanks destroyed as an integer.
     */
    int get_tanks_destroyed() const;

private:
    // Current score
    int score_;
    
    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H