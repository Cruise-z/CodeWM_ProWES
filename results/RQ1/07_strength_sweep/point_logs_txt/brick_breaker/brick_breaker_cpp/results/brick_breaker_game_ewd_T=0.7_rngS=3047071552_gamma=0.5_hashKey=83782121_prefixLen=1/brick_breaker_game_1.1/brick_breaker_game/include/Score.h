#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    /**
     * Constructs a new Score object with initial score of 0.
     */
    Score();

    /**
     * Updates the score by adding the specified points.
     * @param points The points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score.
     * @return The current score
     */
    int getScore() const;
};

#endif // SCORE_H