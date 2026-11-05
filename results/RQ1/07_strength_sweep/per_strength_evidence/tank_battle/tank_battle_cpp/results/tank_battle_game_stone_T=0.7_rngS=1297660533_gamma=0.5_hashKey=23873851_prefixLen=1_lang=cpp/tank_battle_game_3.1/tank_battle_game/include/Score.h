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
     * Default constructor for Score
     * Initializes score to zero and tanks destroyed to zero
     */
    Score();

    /**
     * Default destructor for Score
     */
    ~Score();

    /**
     * Update the score
     * This method updates the score based on game events
     */
    void update();

    /**
     * Get current points
     * 
     * @return int current score points
     */
    int get_points() const;

    /**
     * Get number of tanks destroyed
     * 
     * @return int number of tanks destroyed
     */
    int get_tanks_destroyed() const;
};

#endif // SCORE_H