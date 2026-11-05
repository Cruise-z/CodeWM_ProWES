#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class keeps track of the player's score and the number of tanks destroyed.
 * It provides methods to update the score based on game events.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with default values
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score based on game events
     * 
     * This method increases the score when a tank is destroyed.
     * The amount added to the score depends on the type of tank destroyed.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int the current score
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int the number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    // Current score accumulated during the game
    int score_;
    
    // Number of tanks destroyed
    int tanks_destroyed_;
};

#endif // SCORE_H