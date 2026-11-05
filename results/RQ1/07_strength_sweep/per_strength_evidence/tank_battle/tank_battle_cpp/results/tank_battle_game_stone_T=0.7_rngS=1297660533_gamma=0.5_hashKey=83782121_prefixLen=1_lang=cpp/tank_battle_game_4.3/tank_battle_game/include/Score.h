#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and provides
 * functionality to update and retrieve the current score.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with zero initial points
     * 
     * Initializes the score to zero points.
     */
    Score();

    /**
     * @brief Updates the score by adding the specified points
     * 
     * Adds the given points to the current score. Points can be negative
     * to decrease the score.
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Gets the current score
     * 
     * @return Current score value
     */
    int get_points() const;

private:
    int points_;  ///< Current score points
};

#endif // SCORE_H