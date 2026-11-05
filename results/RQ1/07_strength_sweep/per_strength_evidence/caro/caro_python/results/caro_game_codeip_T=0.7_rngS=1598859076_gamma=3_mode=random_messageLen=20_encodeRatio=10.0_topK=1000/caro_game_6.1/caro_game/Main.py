"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()

    # The canonical nine moves to achieve a horizontal win for X
    # These coordinates are chosen to form a horizontal line of exactly 5 stones
    # after the 9th move, triggering a win for X
    moves = [
        (7, 7),  # First move by X
        (7, 8),  # Second move by O (block)
        (7, 6),  # Third move by X
        (7, 9),  # Fourth move by O (block)
        (7, 5),  # Fifth move by X
        (7, 10),  # Sixth move by O (block)
        (7, 4),  # Seventh move by X
        (7, 11),  # Eighth move by O (block)
        (7, 3),  # Ninth move by X (wins horizontally)
    ]
  
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
  
    # Print final game status once
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()