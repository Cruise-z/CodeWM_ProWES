#include "Score.h"

Score::Score() : score(0) {}

Score::~Score() = default;

void Score::update() {
    // Increment score when a pipe is passed
    // In a real implementation, this would be called when the bird passes a pipe
    ++score;
}

int Score::getScore() const {
    return score;
}