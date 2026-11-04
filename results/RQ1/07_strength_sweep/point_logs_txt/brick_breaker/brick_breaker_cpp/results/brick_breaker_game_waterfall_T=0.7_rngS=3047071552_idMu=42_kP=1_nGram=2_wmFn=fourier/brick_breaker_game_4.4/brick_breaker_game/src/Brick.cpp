#include "Brick.h"

Brick::Brick(float x, float y, float width, float height)
    : destroyed(false) {
    shape.setSize(sf::Vector2f(width, height));
    shape.setPosition(x, y);
    shape.setFillColor(sf::Color::Blue);
}

void Brick::draw(sf::RenderWindow& window) {
    window.draw(shape);
}

void Brick::destroy() {
    destroyed = true;
    shape.setFillColor(sf::Color::Transparent);
}

bool Brick::isDestroyed() const {
    return destroyed;
}

sf::FloatRect Brick::getBounds() const {
    return shape.getGlobalBounds();
}