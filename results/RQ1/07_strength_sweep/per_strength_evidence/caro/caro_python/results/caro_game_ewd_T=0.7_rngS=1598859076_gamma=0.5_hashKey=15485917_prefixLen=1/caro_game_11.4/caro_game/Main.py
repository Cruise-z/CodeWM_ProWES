"""Runtime bootstrap that executes the canonical九-move sequence and prints once."""

from caro import CaroGame, Player
from caro.game import CaroGame

def main():
    """Execute the nine-move horizontal X victory sequence and print outcome."""
    game = CaroGame(size=15, first_player=Player.X)
    # Execute canonical九-move sequence
    move_sequence = [
        (7, 6),
        (7, 4),
        (7, 7),
        (7, 3),
        (7, 8),
        (7, 2),
        (7, 9),
        (7, 1),
        (7, 10),
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    main()