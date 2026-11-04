#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class tracks the player's score and the number of tanks destroyed
 * throughout the game. It provides methods to update the score based on game events.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score based on game events
     * 
     * This method increments the score when a tank is destroyed or other scoring events occur.
     * The exact scoring rules can be implemented here.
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
    int score_;              ///< Current score value
    int tanks_destroyed_;    ///< Number of tanks destroyed
};

#endif // SCORE_H