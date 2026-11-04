#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the score in the Pong game
 * 
 * This class encapsulates the scoring logic for the game,
 * including initializing the score and updating it based on game events.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with default initial score of 0
     * 
     * Initializes the score to zero points.
     */
    Score();

    /**
     * @brief Get the current score points
     * 
     * @return int Current score
     */
    int getPoints() const;

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified number of points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H