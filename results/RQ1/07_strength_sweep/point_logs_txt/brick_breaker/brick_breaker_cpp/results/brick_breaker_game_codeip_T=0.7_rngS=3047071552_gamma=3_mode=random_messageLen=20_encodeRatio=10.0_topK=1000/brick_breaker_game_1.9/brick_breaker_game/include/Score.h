#ifndef SCORE_H
#define SCORE_H

/**
 * Score class to manage the player's score in the game.
 */
class Score {
private:
    int value_;  ///< Current score value

public:
    /**
     * Constructor initializes the score to zero.
     */
    Score();

    /**
     * Updates the score by adding the given points.
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score value.
     * @return Current score value
     */
    int getValue() const;
};

#endif // SCORE_H