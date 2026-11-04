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
     * Updates the score by adding the specified points
     * @param points the points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score
     * @return the current score
     */
    int get_points() const;
};

#endif // SCORE_H