#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and provides
 * functionality to update the score based on game events such as
 * destroying tanks.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with an initial score of zero.
     */
    Score();

    /**
     * @brief Updates the current score by adding the specified points.
     * 
     * @param points The number of points to add to the current score
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value
     */
    int get_score() const;

private:
    int score_; /**< The current score value */
};

#endif // SCORE_H