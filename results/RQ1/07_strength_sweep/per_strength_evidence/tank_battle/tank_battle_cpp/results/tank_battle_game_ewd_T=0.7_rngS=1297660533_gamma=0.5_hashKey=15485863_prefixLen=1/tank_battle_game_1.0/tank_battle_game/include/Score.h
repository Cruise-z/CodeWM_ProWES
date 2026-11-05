#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score when a tank is destroyed
     * 
     * @param points Points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score
     */
    int getScore() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int Number of tanks destroyed
     */
    int getTanksDestroyed() const;

private:
    int score_;           ///< Current game score
    int tanks_destroyed_; ///< Number of tanks destroyed
};

#endif // SCORE_H