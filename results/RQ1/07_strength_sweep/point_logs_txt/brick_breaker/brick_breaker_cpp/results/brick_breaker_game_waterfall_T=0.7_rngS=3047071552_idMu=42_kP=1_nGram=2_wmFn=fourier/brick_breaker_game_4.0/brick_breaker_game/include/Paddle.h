#ifndef PADDLE_H
#define PADDLE_H

#include <SFML/Graphics.hpp>

class Paddle {
private:
    sf::RectangleShape shape;
    sf::Vector2f position;
    sf::Vector2f velocity;
    float speed;
    float width;
    float height;

public:
    Paddle(float x = 350.0f, float y = 550.0f, float w = 100.0f, float h = 20.0f);
    ~Paddle() = default;
    
    void moveLeft();
    void moveRight();
    void update();
    void draw(sf::RenderWindow& window);
    
    sf::Vector2f getPosition() const;
    sf::Vector2f getVelocity() const;
    sf::FloatRect getBounds() const;
    
    void setVelocity(const sf::Vector2f& newVelocity);
    void setPosition(const sf::Vector2f& newPosition);
    void resetPosition();
};

#endif // PADDLE_H