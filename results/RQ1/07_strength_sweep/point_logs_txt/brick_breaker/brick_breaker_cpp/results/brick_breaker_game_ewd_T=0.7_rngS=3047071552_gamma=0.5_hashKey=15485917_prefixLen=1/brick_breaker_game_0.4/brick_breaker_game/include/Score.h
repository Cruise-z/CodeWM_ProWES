#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    /**
     * Constructor for Score class
     * Initializes the score to zero
     */
    Score();

    /**
     * Updates the score by adding the specified points
     * @param points The number of points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score
     * @return The current score as an integer
     */
    int get_score() const;

    /**
     * Resets the score to zero
     */
    void reset();
};

#endif // SCORE_H