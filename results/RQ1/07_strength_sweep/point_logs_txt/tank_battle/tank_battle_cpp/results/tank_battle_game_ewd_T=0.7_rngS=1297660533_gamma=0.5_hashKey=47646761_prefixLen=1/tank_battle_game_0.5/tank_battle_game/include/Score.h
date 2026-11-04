#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * This class keeps track of the player's score and the number of tanks destroyed.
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
     * This method increments the score and the destroyed tanks counter.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return Current score value
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return Number of destroyed tanks
     */
    int get_destroyed_tanks() const;

private:
    int score_;           ///< Current score
    int destroyed_tanks_; ///< Number of tanks destroyed
};

#endif // SCORE_H