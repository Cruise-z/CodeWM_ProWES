/*
 * Score.h
 *
 * This header file declares the Score class, which manages the scoring system
 * in the TankGame. It keeps track of the player's score and the number of
 * tanks destroyed.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system in the game
 *
 * This class encapsulates the properties and behaviors related to scoring,
 * including tracking the current score and updating it based on game events.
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
     * @brief Update the score by adding the specified points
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

private:
    int score_;  ///< Current score of the player
};

#endif // SCORE_H