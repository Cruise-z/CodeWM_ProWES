/*
 * Score.h
 * 
 * This file declares the Score class which manages the scoring system in the game.
 * It encapsulates the behavior of updating and tracking the player's score.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system in the game
 * 
 * This class encapsulates the behavior of tracking and updating the player's score
 * based on game events such as destroying enemy tanks.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score
     * 
     * This method updates the score based on game events.
     * For example, when a tank is destroyed, the score might increase.
     * Implementation details are left to the concrete implementation.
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
    int score_;
};

#endif // SCORE_H