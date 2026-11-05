"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The game instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a horizontal line of 5 X's
    # starting from position (7, 3) and continuing to (7, 7)
    moves = [
        (7, 3),  # X plays at (7, 3)
        (7, 0),  # O plays at (7, 0)
        (7, 4),  # X plays at (7, 4)
        (7, 1),  # O plays at (7, 1)
        (7, 5),  # X plays at (7, 5)
        (7, 2),  # O plays at (7, 2)
        (7, 6),  # X plays at (7, 6)
        (6, 0),  # O plays at (6, 0)
        (7, 7),  # X plays at (7, 7) - completes 5-in-a-row
    ]
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")