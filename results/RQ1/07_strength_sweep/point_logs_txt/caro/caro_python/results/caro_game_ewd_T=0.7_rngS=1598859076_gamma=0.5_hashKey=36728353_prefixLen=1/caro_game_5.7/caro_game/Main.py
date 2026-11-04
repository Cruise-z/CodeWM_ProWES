"""Runtime bootstrap for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player
from caro.errors import GameOverError

def run_demo() -> None:
    """Execute the canonical nine-move demo that leads to an X win."""
    # Construct a game with default 15x15 board and X starting first
    game = CaroGame()
    
    # Execute the exact nine-move sequence:
    # Moves 1-8: X plays horizontally in first row (0,0) through (0,7)
    # Move 9: X plays at (0,8) to form a horizontal win
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    # Verify the win condition is correctly detected
    if game.status() !=(game.Status.X_WON):
        raise RuntimeError(f"Expected X_WON but got {game.status()}")

if __name__ == "__main__":
    try:
        run_demo()
    except GameOverError:
        print("Unexpected GameOverError")
        exit(1)
    except Exception:
        print("Unexpected error during demo")
        exit(1)