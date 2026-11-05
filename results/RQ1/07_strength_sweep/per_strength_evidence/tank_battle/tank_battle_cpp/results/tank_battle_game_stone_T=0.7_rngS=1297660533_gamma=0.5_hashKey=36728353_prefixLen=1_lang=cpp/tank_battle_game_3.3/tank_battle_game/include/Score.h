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
     * @brief Update the score based on number of tanks destroyed
     * @param tanks_destroyed Number of tanks destroyed
     */
    void update(int tanks_destroyed);

    /**
     * @brief Get the current score
     * @return Current score value
     */
    int get_score() const;

private:
    int score_;
};

#endif // SCORE_H