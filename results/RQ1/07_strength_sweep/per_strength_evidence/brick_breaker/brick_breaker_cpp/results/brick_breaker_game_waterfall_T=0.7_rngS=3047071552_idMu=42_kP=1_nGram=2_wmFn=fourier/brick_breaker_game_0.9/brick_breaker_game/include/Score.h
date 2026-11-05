#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    /**
     * Constructs a new Score object with zero points
     */
    Score();

    /**
     * Updates the score when a brick is destroyed
     * @param points The number of points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score
     * @return The current score
     */
    int getPoints() const;
};

#endif // SCORE_H