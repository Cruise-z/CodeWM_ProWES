/*
 * Score.h
 * 
 * This header file declares the Score class which manages the game scoring system.
 * It encapsulates the scoring rules and keeps track of the player's score.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * Score class
 * 
 * This class represents the scoring system in the game.
 * It handles updating and managing the player's score based on game events.
 */
class Score {
private:
    int points; ///< Current score points
    
public:
    /**
     * Constructor for Score
     * Initializes the score to zero
     */
    Score();
    
    /**
     * Destructor for Score
     */
    ~Score();
    
    /**
     * Update method
     * Updates the score based on game events
     * 
     * @param amount The amount to add to the score
     */
    void update(int amount);
    
    /**
     * Get points method
     * Retrieves the current score
     * 
     * @return int The current score
     */
    int get_points() const;
};

#endif // SCORE_H