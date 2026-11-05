"""Runtime bootstrap that executes the canonical nine-movedemo and prints once."""

from caro import CaroGame, Player
from caro.types import Status


def main():
    """Execute the canonical九-move sequence and print game status."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exact canonical九-move sequence
    move_sequence = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
    # Print result as single status line
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()