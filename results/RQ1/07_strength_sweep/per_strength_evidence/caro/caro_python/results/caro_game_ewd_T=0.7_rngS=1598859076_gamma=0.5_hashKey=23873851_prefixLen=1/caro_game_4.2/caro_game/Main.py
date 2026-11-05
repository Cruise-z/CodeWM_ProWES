"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # These positions represent a horizontal line of X pieces
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 2),  # X third
        (7, 5),  # O fourth
        (7, 1),  # X fifth
        (7, 6),  # O sixth
        (7, 0),  # X sixth
        (7, 7),  # O seventh
        (7, 8),  # X eighth - this should result in a win
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print final game status
    print(f"Status: {final_game.status().value}")