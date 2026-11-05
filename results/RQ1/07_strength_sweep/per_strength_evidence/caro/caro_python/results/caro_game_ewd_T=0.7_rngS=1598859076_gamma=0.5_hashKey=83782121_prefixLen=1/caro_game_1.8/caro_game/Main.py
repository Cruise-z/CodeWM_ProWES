"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints a single status line and exits.

    Returns:
        The final CaroGame instance after executing the demo.
    """
    # Construct game with default size 15 and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates form a horizontal line of 5 stones for X
    moves = [
        (7, 5),  # X places at (7,5)
        (7, 4),  # O places at (7,4)
        (7, 6),  # X places at (7,6)
        (7, 3),  # O places at (7,3)
        (7, 7),  # X places at (7,7)
        (7, 2),  # O places at (7,2)
        (7, 8),  # X places at (7,8)
        (7, 1),  # O places at (7,1)
        (7, 9),  # X places at (7,9) - wins
    ]
    
    # Execute moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    # Print final status and exit
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()