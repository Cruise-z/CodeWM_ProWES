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
     * @brief Constructs a new Score instance with default values
     */
    Score();

    /**
     * @brief Destroys the Score instance
     */
    ~Score();

    /**
     * @brief Updates the score based on game events
     * 
     * This method increments the score when a tank is destroyed.
     * The exact scoring rules can be implemented here.
     */
    void update();

    /**
     * @brief Gets the current score
     * 
     * @return The current score value
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed
     * 
     * @return The count of destroyed tanks
     */
    int get_tanks_destroyed() const;

private:
    // Current score value
    int score_;
    
    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H