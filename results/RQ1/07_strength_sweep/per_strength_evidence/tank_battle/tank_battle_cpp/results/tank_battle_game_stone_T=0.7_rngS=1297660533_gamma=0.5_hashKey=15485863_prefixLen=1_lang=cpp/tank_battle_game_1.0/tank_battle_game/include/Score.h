#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score when a tank is destroyed
     */
    void update();

    /**
     * @brief Get the current score
     * @return The current score
     */
    int getScore() const;

    /**
     * @brief Get the number of tanks destroyed
     * @return The number of tanks destroyed
     */
    int getTanksDestroyed() const;

private:
    int score_;           /**< The current score */
    int tanks_destroyed_; /**< The number of tanks destroyed */
};

#endif // SCORE_H