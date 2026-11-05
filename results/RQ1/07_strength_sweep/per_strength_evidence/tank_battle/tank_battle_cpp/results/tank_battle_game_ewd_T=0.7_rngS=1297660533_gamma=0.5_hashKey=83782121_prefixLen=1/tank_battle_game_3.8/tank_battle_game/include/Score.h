#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and the number of
 * enemy tanks destroyed. It provides methods to update the score based
 * on game events.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with default values
     */
    Score();

    /**
     * @brief Destroys the Score object
     */
    ~Score();

    /**
     * @brief Updates the score based on game events
     * 
     * This method increments the score when a tank is destroyed.
     * The amount added to the score depends on the type of tank
     * that was destroyed.
     */
    void update();

    /**
     * @brief Gets the current score
     * 
     * @return The current score as an integer
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed
     * 
     * @return The number of tanks destroyed as an integer
     */
    int get_tanks_destroyed() const;

private:
    // Current score accumulated during the game
    int score_;
    
    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H