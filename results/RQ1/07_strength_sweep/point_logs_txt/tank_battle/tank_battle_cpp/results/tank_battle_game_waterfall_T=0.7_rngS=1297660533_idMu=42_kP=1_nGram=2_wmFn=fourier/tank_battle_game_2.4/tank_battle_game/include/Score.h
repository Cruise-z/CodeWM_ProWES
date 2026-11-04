#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score keeps track of the player's score and the number of tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero.
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int Number of tanks destroyed
     */
    int get_tanks_destroyed() const;

    /**
     * @brief Increment the tank destruction counter
     */
    void increment_tanks_destroyed();

private:
    // Current score
    int score_;
    
    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H