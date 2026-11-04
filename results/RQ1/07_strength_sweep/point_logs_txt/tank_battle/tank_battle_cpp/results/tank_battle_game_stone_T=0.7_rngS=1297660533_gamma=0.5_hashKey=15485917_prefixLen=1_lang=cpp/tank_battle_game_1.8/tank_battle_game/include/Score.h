/*
 * Score.h
 * 
 * This header file declares the interface for the Score class,
 * which manages the scoring system in the game.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system in the game
 * 
 * This class encapsulates the behavior of tracking and updating
 * the player's score based on game events such as destroying tanks.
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
     * @brief Update the score based on game events
     * 
     * This method increments the score when a tank is destroyed.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int get_score() const;

private:
    // Current score value
    int score_;  ///< The current score of the player
};

#endif // SCORE_H