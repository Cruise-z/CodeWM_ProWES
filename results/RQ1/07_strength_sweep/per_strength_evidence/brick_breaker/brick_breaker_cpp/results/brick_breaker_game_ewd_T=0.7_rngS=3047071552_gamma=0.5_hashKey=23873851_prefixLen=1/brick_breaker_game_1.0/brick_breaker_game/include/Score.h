#ifndef SCORE_H
#define SCORE_H

/**
 * Score class manages the player's score in the game.
 */
class Score {
private:
    int score_;  ///< Current score value

public:
    /**
     * Constructor initializes score to zero
     */
    Score();

    /**
     * Updates the score by adding the specified points
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score
     * @return Current score value
     */
    int getScore() const;
};

#endif // SCORE_H