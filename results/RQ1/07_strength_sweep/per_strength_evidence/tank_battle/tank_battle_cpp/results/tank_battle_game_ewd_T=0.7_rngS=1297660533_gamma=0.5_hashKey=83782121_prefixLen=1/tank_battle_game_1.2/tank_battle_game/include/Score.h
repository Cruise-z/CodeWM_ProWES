#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * This class handles updating and tracking the player's score based on game events,
 * such as destroying enemy tanks.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score based on game events
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Reset the score to zero
     */
    void reset();

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int get_score() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H