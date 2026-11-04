#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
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
     * @param tanks_destroyed Number of tanks destroyed
     */
    void update(int tanks_destroyed);

    /**
     * @brief Get the current score
     * @return Current score value
     */
    int get_score() const;

private:
    int score_; //!< Current score value
};

#endif // SCORE_H