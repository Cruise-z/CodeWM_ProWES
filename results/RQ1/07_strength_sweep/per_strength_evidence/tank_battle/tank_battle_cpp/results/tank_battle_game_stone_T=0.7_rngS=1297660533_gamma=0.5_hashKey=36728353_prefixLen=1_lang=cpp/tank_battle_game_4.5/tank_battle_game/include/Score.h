#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score based on the number
 * of enemy tanks destroyed.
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
     * @brief Update the score based on the number of tanks destroyed
     * 
     * Each tank destroyed gives 100 points to the player's score.
     * 
     * @param tanks_destroyed Number of tanks destroyed
     */
    void update(int tanks_destroyed);

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int get_score() const;

private:
    int score_; //!< Current player score
};

#endif // SCORE_H