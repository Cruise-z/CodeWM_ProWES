#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * This class encapsulates the behavior of tracking and updating the player's score
 * based on game events such as destroying tanks.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance.
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Updates the score by adding the specified points.
     * 
     * @param points The points to add to the current score.
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value.
     */
    int get_score() const;

private:
    int score_;  //!< The current score value.
};

#endif // SCORE_H