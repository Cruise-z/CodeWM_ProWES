#include "Score.h"

Score::Score()
    : value_(0) {}

Score::~Score() = default;

void Score::update() {
    value_++;
}

int Score::getValue() const {
    return value_;
}