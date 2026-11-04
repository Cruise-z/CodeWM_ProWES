#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class handles the tracking and updating of the player's score
 * including adding points for destroyed tanks and other game events.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of zero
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
    int score_;  ///< Current score value
};

#endif // SCORE_H