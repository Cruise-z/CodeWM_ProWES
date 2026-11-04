#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    Player() = default;
    ~Player() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     */
    void place_mark(int position);
};

#endif // PLAYER_H