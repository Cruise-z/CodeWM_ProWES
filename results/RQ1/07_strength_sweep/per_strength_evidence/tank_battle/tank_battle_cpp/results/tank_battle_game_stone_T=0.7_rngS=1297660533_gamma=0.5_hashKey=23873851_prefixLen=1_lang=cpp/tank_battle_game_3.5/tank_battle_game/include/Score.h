#ifndef SCORE_H
#define SCORE_H

/**
 * Score class
 * 
 * This class represents the scoring system in the game.
 * It keeps track of the player's score and the number of tanks destroyed.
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
     * Updates the score
     * 
     * This method updates the score based on game events.
     * For example, when a tank is destroyed, the score increases.
     */
    void update();

    /**
     * Gets the current score
     * 
     * @return int the current score
     */
    int get_points() const;

    /**
     * Gets the number of tanks destroyed
     * 
     * @return int the number of tanks destroyed
     */
    int get_tanks_destroyed() const;
};

#endif // SCORE_H