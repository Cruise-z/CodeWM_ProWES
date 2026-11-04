#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system class
 * 
 * This class keeps track of the player's score and the number of tanks destroyed.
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
     * @brief Get the number of destroyed tanks
     * 
     * @return int Number of destroyed tanks
     */
    int get_destroyed_tanks() const;

    /**
     * @brief Record that a tank has been destroyed
     * 
     * This method increments the destroyed tanks counter and does not affect the score.
     */
    void destroy_tank();

private:
    int score_;              ///< Current score
    int destroyed_tanks_;    ///< Number of tanks destroyed
};

#endif // SCORE_H