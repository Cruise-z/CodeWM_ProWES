"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The game state after executing all nine moves.
    """
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These moves are chosen to create a line of 5 X's horizontally
    moves = [
        (7, 6),  # X places at (7,6)
        (7, 5),  # O places at (7,5)
        (7, 7),  # X places at (7,7)
        (7, 4),  # O places at (7,4)
        (7, 8),  # X places at (7,8)
        (7, 3),  # O places at (7,3)
        (7, 9),  # X places at (7,9)
        (7, 2),  # O places at (7,2)
        (7, 10), # X places at (7,10) - completes 5 in a row
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()