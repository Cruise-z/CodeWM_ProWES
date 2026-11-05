/*
 * Score.h
 * 
 * This header file declares the Score class which manages the scoring system in the game.
 * It keeps track of the player's score and the number of tanks destroyed.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * Score class
 * 
 * This class is responsible for managing the scoring system in the game.
 * It tracks the player's score and the number of enemy tanks destroyed.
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
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * Get the current score
     * 
     * This method returns the current score of the player.
     * 
     * @return The current score
     */
    int get_score() const;

    /**
     * Get the number of tanks destroyed
     * 
     * This method returns the number of enemy tanks that have been destroyed.
     * 
     * @return The number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    // Private member variables to store score information
    int score_;
    int tanks_destroyed_;
};

#endif // SCORE_H