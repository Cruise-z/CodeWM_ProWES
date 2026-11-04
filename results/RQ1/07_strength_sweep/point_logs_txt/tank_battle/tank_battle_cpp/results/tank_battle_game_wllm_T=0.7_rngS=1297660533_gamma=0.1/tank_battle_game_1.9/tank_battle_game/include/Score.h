#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and updates it based on
 * game events such as destroying enemy tanks.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with zero initial score.
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Updates the score based on the number of tanks destroyed.
     * 
     * Adds points to the current score for each tank destroyed.
     * 
     * @param tanks_destroyed The number of tanks destroyed in the event.
     */
    void update(int tanks_destroyed);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value.
     */
    int get_score() const;

private:
    int score_;  ///< The current score value.
    static constexpr int kPointsPerTank_ = 100;  ///< Points awarded per destroyed tank.
};

#endif // SCORE_H