/*
 * Score.h
 *
 * This header file defines the Score class which manages the scoring system
 * in the TankGame. It keeps track of the player's score and the number of
 * tanks destroyed.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * Score class
 *
 * This class is responsible for managing the scoring system in the game.
 * It tracks the player's score and the number of tanks destroyed.
 */
class Score {
public:
    /**
     * Constructor for Score
     */
    Score();

    /**
     * Destructor for Score
     */
    ~Score();

    /**
     * Update the score
     *
     * This method updates the player's score when a tank is destroyed.
     */
    void update();

    /**
     * Get the current score
     *
     * @return the current score as an integer
     */
    int get_score() const;

    /**
     * Get the number of tanks destroyed
     *
     * @return the number of tanks destroyed as an integer
     */
    int get_tanks_destroyed() const;

private:
    // Current score
    int score_;

    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H