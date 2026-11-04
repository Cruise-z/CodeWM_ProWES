#include "Brick.h"
#include <utility>

Brick::Brick(int x, int y) 
    : position_(std::make_pair(x, y)),
      destroyed_(false) {
}

Brick::~Brick() = default;

std::pair<int, int> Brick::getPosition() const {
    return position_;
}

void Brick::setPosition(int x, int y) {
    position_.first = x;
    position_.second = y;
}

int Brick::getWidth() const {
    return WIDTH_;
}

int Brick::getHeight() const {
    return HEIGHT_;
}

bool Brick::isDestroyed() const {
    return destroyed_;
}

void Brick::destroy() {
    destroyed_ = true;
}