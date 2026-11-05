#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

class GameEngine {
private:
    Tank& tank;
    Projectile& projectile;
    Score& score;

public:
    GameEngine(Tank& t, Projectile& p, Score& s);
    ~GameEngine();
    
    void run();
};

#endif // GAMEENGINE_H