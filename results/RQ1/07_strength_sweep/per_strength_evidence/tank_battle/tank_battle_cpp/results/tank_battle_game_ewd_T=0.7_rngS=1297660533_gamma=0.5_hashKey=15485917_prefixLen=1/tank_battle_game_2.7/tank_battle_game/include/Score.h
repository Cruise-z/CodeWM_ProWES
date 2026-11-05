/*
 * Score.h
 *
 * This header file defines the interface for the Score class.
 * The Score class keeps track of the player's score and the number of tanks destroyed.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Keeps track of the player's score and the number of tanks destroyed
 *
 * This class encapsulates the scoring system of the game, allowing for
 * updating the score and retrieving the current score value.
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
     * @brief Update the score by adding the specified points
     *
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     *
     * @return int Current score value
     */
    int get_score() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H