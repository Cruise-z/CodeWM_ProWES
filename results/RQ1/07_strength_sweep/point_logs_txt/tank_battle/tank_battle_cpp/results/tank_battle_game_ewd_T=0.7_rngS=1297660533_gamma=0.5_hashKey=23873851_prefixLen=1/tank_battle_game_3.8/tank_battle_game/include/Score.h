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
     * Updates the score
     *
     * This method updates the player's score when a tank is destroyed.
     * The score increase depends on the difficulty level or game rules.
     */
    void update();

    /**
     * Gets the current score
     *
     * @return int the current score
     */
    int get_score() const;

    /**
     * Gets the number of tanks destroyed
     *
     * @return int the number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    // Private member variables to store score information
    int score_;
    int tanks_destroyed_;
};

#endif // SCORE_H