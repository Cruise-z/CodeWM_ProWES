#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class handles tracking and updating the player's score
 * as well as counting destroyed tanks.
 */
class Score {
private:
    int points;      ///< Current score points
    int tanks_destroyed; ///< Number of tanks destroyed

public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero and sets the tank count to zero.
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score
     * 
     * Increases the score by a specified amount. This method is typically
     * called when a tank is destroyed.
     * 
     * @param points_to_add The number of points to add to the current score
     */
    void update(int points_to_add = 100);

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int The number of tanks destroyed
     */
    int get_tanks_destroyed() const;
};

#endif // SCORE_H