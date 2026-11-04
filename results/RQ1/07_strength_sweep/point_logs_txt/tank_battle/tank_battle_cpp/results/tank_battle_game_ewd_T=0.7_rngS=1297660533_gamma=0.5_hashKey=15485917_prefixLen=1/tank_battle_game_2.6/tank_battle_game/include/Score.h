/*
 * Score.h
 *
 * This header file declares the Score class, which manages the scoring system
 * in the TankGame.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 *
 * This class encapsulates the behavior and properties of the game's scoring
 * system, including tracking the current score and updating it.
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
     * @brief Get the current score
     *
     * @return Current score value
     */
    int get_score() const;

    /**
     * @brief Update the score by adding the specified points
     *
     * @param points Points to add to the current score
     */
    void update(int points);

private:
    int score_;  //!< Current score value
};

#endif // SCORE_H