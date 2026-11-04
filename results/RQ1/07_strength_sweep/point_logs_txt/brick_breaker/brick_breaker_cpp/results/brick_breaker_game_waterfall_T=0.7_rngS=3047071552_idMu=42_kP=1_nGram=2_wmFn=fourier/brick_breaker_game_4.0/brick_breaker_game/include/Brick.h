#ifndef BRICK_H
#define BRICK_H

#include <SFML/Graphics.hpp>

class Brick {
private:
    sf::RectangleShape shape;
    bool destroyed;

public:
    Brick(float x = 0.0f, float y = 0.0f, float width = 75.0f, float height = 20.0f);
    ~Brick() = default;
    
    void draw(sf::RenderWindow& window);
    void destroy();
    bool isDestroyed() const;
    
    sf::FloatRect getBounds() const;
};

#endif // BRICK_H