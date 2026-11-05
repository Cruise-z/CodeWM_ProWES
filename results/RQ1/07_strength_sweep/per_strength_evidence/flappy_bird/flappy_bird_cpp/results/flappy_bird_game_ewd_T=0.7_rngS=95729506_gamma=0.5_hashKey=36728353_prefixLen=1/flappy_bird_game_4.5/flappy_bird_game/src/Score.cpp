#include "Score.h"

Score::Score() : score_(0) {}

void Score::update() {
    // In a simplified implementation, we don't actually increment the score
    // In a real game, this would be triggered when the bird passes through a pipe
    // For now, we just keep the score at 0 to avoid undefined behavior
}

int Score::getScore() const {
    return score_;
}