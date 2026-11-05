/*
 * Score.h
 * 
 * This file declares the Score class which manages the scoring system in the game.
 * It encapsulates the rules for updating and tracking the player's score.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system in the game
 * 
 * This class encapsulates the rules for updating and tracking the player's score
 * and the number of tanks destroyed.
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
     * This method implements the scoring rules. For example, incrementing
     * the score when a tank is destroyed.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int The number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    // Current score
    int score_;
    
    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H