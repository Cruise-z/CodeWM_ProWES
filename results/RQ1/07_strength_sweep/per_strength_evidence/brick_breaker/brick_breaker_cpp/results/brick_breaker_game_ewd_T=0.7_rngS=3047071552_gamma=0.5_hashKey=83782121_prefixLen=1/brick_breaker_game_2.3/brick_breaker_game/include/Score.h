#ifndef SCORE_H
#define SCORE_H

/**
 * Score class manages the player's score in the game.
 * It provides methods to update the score and retrieve the current points.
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
     * Retrieves the current score.
     * @return Current score points
     */
    int get_points() const;
};

#endif // SCORE_H