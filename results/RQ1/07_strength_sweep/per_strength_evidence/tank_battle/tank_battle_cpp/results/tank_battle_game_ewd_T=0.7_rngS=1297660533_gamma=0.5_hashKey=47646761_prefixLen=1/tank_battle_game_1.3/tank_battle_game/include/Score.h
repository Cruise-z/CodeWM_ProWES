#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with initial score of 0
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Gets the current score
     * @return The current score
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed
     * @return The number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    int score_;           ///< The current score
    int tanks_destroyed_; ///< The number of tanks destroyed
};

#endif // SCORE_H