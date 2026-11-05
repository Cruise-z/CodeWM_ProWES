#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and updates it
 * based on game events such as hitting targets.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object.
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Update the score based on a game event.
     * 
     * @param hit True if the event was a successful hit, false otherwise.
     */
    void update(bool hit);

    /**
     * @brief Get the current score.
     * 
     * @return int The current score.
     */
    int get_score() const;

private:
    int score_;  ///< The current score.
};

#endif // SCORE_H