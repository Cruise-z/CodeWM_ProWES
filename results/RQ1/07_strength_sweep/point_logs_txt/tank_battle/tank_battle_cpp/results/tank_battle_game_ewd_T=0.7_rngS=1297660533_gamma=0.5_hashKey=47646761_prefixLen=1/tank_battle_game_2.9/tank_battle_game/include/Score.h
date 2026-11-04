#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and updates it
 * when tanks are destroyed. It provides methods to retrieve the current
 * score and update it based on game events.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with an initial score of zero.
     * 
     * Initializes the score tracking system with a starting score of 0.
     */
    Score();

    /**
     * @brief Updates the score based on the number of tanks destroyed.
     * 
     * Increases the current score by the specified number of tanks multiplied
     * by the points per tank (assumed to be 100 points per tank).
     * 
     * @param tanks_destroyed Number of tanks destroyed to add to the score
     */
    void update(int tanks_destroyed);

    /**
     * @brief Gets the current score.
     * 
     * Returns the accumulated score since the start of the game.
     * 
     * @return Current score value
     */
    int get_score() const;

private:
    int score_; ///< Current score value
};

#endif // SCORE_H