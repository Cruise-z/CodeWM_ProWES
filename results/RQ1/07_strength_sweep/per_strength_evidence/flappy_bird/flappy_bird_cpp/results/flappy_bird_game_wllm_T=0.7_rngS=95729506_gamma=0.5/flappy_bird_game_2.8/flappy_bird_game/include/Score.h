#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score calculation class
 * 
 * This class handles the scoring logic for the Flappy Bird game,
 * including updating and tracking the player's score.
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
     * @brief Update the score
     * 
     * This method updates the score, typically called when the bird
     * passes through a pipe successfully.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int get_score() const;

private:
    int score_;             //!< Current score value
    static constexpr int kInitialScore_ = 0;  //!< Initial score value
};

#endif // SCORE_H