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
 * This class represents the scoring system in the game. It encapsulates the
 * behaviors related to tracking and updating the player's score and the number
 * of tanks destroyed.
 */
class Score {
private:
    int score_;              ///< Current score of the player
    int tanks_destroyed_;    ///< Number of tanks destroyed by the player

public:
    /**
     * Constructor for Score
     *
     * Initializes the score system with default values.
     */
    Score();

    /**
     * Destructor for Score
     *
     * Cleans up any resources used by the score system.
     */
    ~Score();

    /**
     * Update the score
     *
     * This method updates the player's score based on the action performed,
     * such as destroying a tank. Implementation details are left to the
     * concrete implementation.
     */
    void update();

    /**
     * Get the current score
     *
     * @return int The current score of the player
     */
    int get_score() const;

    /**
     * Get the number of tanks destroyed
     *
     * @return int The number of tanks destroyed by the player
     */
    int get_tanks_destroyed() const;
};

#endif // SCORE_H