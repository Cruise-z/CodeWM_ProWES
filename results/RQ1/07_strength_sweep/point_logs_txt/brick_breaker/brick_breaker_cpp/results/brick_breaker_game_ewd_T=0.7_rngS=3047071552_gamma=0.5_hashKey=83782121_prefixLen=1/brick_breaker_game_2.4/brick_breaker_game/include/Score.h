#ifndef SCORE_H
#define SCORE_H

/**
 * Score class manages the player's score in the game.
 */
class Score {
private:
    int value_;  ///< Current score value

public:
    /**
     * Constructs a Score object with an initial value.
     * 
     * @param initial_value The initial score value (default is 0)
     */
    explicit Score(int initial_value = 0);

    /**
     * Updates the score by adding the given points.
     * 
     * @param points The points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score value.
     * 
     * @return The current score value
     */
    int getValue() const;
};

#endif // SCORE_H