#ifndef SCORE_H
#define SCORE_H

/**
 * Represents the scoring system in the game
 * 
 * This class keeps track of the player's score and updates it based on game events,
 * such as destroying tanks.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * Default constructor
     * 
     * Initializes the score to zero points
     */
    Score();

    /**
     * Get the current score
     * 
     * @return Current points value
     */
    int get_points() const;

    /**
     * Update the score when a tank is destroyed
     * 
     * Adds 100 points to the current score
     */
    void update();
};

#endif // SCORE_H