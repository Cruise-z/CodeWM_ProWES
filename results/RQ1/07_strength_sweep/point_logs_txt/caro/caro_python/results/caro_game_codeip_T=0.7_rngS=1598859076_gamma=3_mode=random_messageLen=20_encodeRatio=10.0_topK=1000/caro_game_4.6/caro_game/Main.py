"""Entry point for the Caro game demo.

This script executes the canonical nine-move demonstration sequence,
which results in a horizontal win for Player X. The script prints the final
game status once and then exits.
"""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Create a new game with default 15x15 board and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates represent a horizontal line of 5 stones starting at (7, 0) for X
    moves = [
        (7, 0),  # X places at (7, 0)
        (7, 1),  # O places at (7, 1)
        (7, 2),  # X places at (7, 2)
        (7, 3),  # O places at (7, 3)
        (7, 4),  # X places at (7, 4)
        (7, 5),  # O places at (7, 5)
        (7, 6),  # X places at (7, 6)
        (7, 7),  # O places at (7, 7)
        (7, 8),  # X places at (7, 8) - wins!
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status after all moves
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()