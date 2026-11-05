#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    Player() = default;
    virtual ~Player() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
    
    // Place a mark at the specified position
    virtual void place_mark(int position) = 0;
};

#endif // PLAYER_H