#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and the number of
 * tanks destroyed. It provides methods to update the score based on
 * game events.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero and sets the initial tank count to zero.
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score based on game events
     * 
     * This method increments the score when a tank is destroyed or
     * other scoring events occur. It's called by the GameEngine when
     * appropriate events happen in the game.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int The number of tanks destroyed so far
     */
    int get_tanks_destroyed() const;

private:
    // Current score value
    int score_;
    
    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H