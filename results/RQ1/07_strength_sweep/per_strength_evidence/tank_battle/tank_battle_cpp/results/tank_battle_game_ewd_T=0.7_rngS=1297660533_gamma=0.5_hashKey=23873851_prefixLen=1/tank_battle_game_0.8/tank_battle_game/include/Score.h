#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class tracks the player's score and the number of tanks destroyed,
 * providing methods to update and retrieve scoring information.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial values
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score when a tank is destroyed
     * 
     * This method increments the score and the destroyed tank counter
     * when a tank is successfully destroyed in the game.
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
     * @return int The count of destroyed tanks
     */
    int get_tanks_destroyed() const;

private:
    // Current score value
    int score_;
    
    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H