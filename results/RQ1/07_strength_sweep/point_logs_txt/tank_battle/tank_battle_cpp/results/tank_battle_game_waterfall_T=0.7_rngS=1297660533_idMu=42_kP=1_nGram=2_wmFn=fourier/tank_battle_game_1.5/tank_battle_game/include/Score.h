#ifndef SCORE_H
#define SCORE_H

/**
 * Represents the scoring system in the game
 * Encapsulates score tracking and updating logic
 */
class Score {
private:
    int score_;  ///< Current score value

public:
    /**
     * Default constructor
     * Initializes score to zero
     */
    Score();

    /**
     * Get current score
     * @return Current score value
     */
    int get_score() const;

    /**
     * Update score by adding points
     * @param points Points to add to current score
     */
    void update(int points);
};

#endif // SCORE_H