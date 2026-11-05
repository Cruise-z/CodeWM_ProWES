"""Runtime bootstrap that executes the canonical nine-movedemo and prints once."""

from caro import CaroGame, Player
from caro.types import Status


def main():
    """Execute the canonical九-move sequence and print game status."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exact canonical九-move sequence
    move_sequence = [
        (7, 6), (7, 7), (7, 4), (7, 8), (7, 3), (7, 9), (7, 2), (7, 10), (7, 0)
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
        # Check if it was the winning move
        if game.status() == Status.X_WON:
            break
        
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    main()