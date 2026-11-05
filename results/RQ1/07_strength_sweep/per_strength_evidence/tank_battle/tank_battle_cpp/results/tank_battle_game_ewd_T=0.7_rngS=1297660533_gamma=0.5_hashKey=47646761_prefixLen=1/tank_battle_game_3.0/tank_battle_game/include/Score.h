#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * This class keeps track of the number of tanks destroyed by the player.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of zero.
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed.
     */
    void update();

    /**
     * @brief Gets the current number of tanks destroyed.
     * 
     * @return The number of tanks destroyed.
     */
    int get_tanks_destroyed() const;

private:
    int tanks_destroyed_;  ///< The count of tanks destroyed.
};

#endif // SCORE_H