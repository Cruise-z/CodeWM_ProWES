#ifndef SCORE_H
#define SCORE_H

/**
 * Score class to manage the player's score in the game.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * Default constructor initializes score to zero.
     */
    Score();

    /**
     * Updates the score by adding the specified points.
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score.
     * @return Current score points
     */
    int getPoints() const;
};

#endif // SCORE_H