#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class handles the tracking and updating of the player's score
 * including adding points for destroyed tanks and retrieving the current score.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of zero
     * 
     * Initializes the score to zero when the object is created.
     */
    Score();

    /**
     * @brief Updates the score by adding the specified points
     * 
     * Adds the given points to the current score.
     * 
     * @param points Points to be added to the score
     */
    void update(int points);

    /**
     * @brief Gets the current score
     * 
     * Returns the accumulated score so far.
     * 
     * @return Current score value
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H