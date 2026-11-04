/*
 * Score.h
 * 
 * This header file declares the Score class which manages the scoring system
 * for the TankGame. It keeps track of the player's score and the number of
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
     */
    void update();

    /**
     * Gets the current score
     * 
     * This method returns the current score of the player.
     * 
     * @return int the current score
     */
    int get_score() const;

    /**
     * Gets the number of tanks destroyed
     * 
     * This method returns the number of tanks that have been destroyed.
     * 
     * @return int the number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    // Current score of the player
    int score_;
    
    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H