"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs exactly nine moves:
    1. X places at (7, 7)
    2. O places at (7, 8)
    3. X places at (7, 6)
    4. O places at (7, 9)
    5. X places at (7, 5)
    6. O places at (7, 10)
    7. X places at (7, 4)
    8. O places at (7, 11)
    9. X places at (7, 3) - wins horizontally

    Returns:
        The CaroGame instance in its final state.
    """
    # Initialize the game with default size (15) and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical sequence of moves leading to X win
    moves: List[tuple] = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
        (7, 3),  # X - wins
    ]
    
    # Execute moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    # The game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    return game


if __name__ == "__main__":
    # Run the canonical demonstration
    final_game = run_demo()
    
    # Print final status as required
    print(f"Status: {final_game.status().value}")