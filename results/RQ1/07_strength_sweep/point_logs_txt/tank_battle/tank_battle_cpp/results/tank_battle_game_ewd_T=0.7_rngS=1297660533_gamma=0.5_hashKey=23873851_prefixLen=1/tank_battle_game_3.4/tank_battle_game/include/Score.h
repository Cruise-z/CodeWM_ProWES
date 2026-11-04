#ifndef SCORE_H
#define SCORE_H

/**
 * Score class
 * 
 * This class keeps track of the player's score and the number of tanks destroyed.
 */
class Score {
private:
    int points;          ///< Current score points
    int tanks_destroyed; ///< Number of tanks destroyed

public:
    /**
     * Constructor for Score class
     * 
     * Initializes the score to zero and tanks destroyed to zero.
     */
    Score();

    /**
     * Update the score
     * 
     * Increases the score by the specified amount.
     * 
     * @param amount The amount to add to the score
     */
    void update(int amount);

    /**
     * Get the current score
     * 
     * @return The current score points
     */
    int get_points() const;

    /**
     * Increment the tanks destroyed counter
     * 
     * Increases the number of tanks destroyed by one.
     */
    void increment_tanks_destroyed();

    /**
     * Get the number of tanks destroyed
     * 
     * @return The number of tanks destroyed
     */
    int get_tanks_destroyed() const;
};

#endif // SCORE_H