/*
 * Score.h
 * 
 * This header file declares the Score class which manages the scoring system
 * in the TankGame application.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * This class encapsulates the behavior of tracking and updating the player's score
 * including counting destroyed tanks.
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
     * This method handles the logic for updating the score when a tank is destroyed.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int The count of destroyed tanks
     */
    int get_tanks_destroyed() const;

private:
    // Private member variables to store score information
    int score_;
    int tanks_destroyed_;
};

#endif // SCORE_H