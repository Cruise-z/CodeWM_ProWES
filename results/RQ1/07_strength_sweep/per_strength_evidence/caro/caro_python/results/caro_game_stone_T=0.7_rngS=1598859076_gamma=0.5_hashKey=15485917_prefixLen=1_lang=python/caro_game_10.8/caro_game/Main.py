"""Runtime bootstrap that executes the canonical九-movedemo and prints once."""

from caro import CaroGame, Player
from caro.game import CaroGame

def main():
    """Execute the canonical九-move sequence and print game status."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exactly nine moves: horizontal X wins at ninth
    move_sequence = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    main()