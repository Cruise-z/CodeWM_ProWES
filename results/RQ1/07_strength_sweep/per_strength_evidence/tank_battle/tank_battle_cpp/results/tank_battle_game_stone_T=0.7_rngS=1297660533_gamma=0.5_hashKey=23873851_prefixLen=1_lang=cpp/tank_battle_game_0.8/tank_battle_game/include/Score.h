#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game.
 * 
 * The Score class keeps track of the player's score and the number of
 * tanks destroyed. It provides methods to update the score based on
 * game events.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance.
     * 
     * Initializes the score to zero and the destroyed tanks count to zero.
     */
    Score();

    /**
     * @brief Gets the current score.
     * 
     * @return The current score
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed.
     * 
     * @return The number of tanks destroyed
     */
    int get_destroyed_tanks() const;

    /**
     * @brief Updates the score when a tank is destroyed.
     * 
     * Increases the score by the specified amount and increments the
     * destroyed tanks counter.
     * 
     * @param points The points to add to the score
     */
    void update(int points = 100);

private:
    int score_;              ///< Current score
    int destroyed_tanks_;    ///< Number of tanks destroyed
};

#endif // SCORE_H