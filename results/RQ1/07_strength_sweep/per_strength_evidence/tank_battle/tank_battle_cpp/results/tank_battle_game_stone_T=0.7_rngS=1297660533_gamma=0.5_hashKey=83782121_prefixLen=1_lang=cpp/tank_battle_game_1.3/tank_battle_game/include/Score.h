#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed
     */
    void update();

    /**
     * @brief Gets the current score
     * @return The current score value
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed
     * @return The count of destroyed tanks
     */
    int get_tanks_destroyed() const;

private:
    int score_;           ///< Current score value
    int tanks_destroyed_; ///< Number of tanks destroyed
};

#endif // SCORE_H