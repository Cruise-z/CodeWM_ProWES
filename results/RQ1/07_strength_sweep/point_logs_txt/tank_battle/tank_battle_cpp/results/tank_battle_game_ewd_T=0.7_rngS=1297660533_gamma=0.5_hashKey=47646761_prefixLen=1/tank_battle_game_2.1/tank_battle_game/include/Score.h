#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class handles updating and tracking the player's score
 * based on game events such as destroying enemy tanks.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with zero points.
     */
    Score();

    /**
     * @brief Updates the current score by adding the specified points.
     * 
     * @param points The points to add to the current score
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score as an integer
     */
    int get_score() const;

private:
    int score_;  ///< The current score
};

#endif // SCORE_H