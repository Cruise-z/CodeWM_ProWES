#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and updates it based on
 * game events such as hitting targets.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with zero points.
     */
    Score();

    /**
     * @brief Updates the score based on whether a hit occurred.
     * 
     * @param hit True if a target was hit, false otherwise.
     */
    void update(bool hit);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score.
     */
    int get_score() const;

private:
    int score_;
};

#endif // SCORE_H