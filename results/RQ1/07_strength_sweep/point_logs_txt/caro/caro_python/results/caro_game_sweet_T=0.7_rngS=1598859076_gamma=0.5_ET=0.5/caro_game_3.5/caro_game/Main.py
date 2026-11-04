"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player.X
    on the ninth move. This function performs exactly nine moves and
    returns the resulting game state for verification.
    
    Returns:
        CaroGame: The game state after nine moves.
    """
    # Construct a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These moves are chosen to create a line of 5 X's in the first row
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
        (0, 4),  # X places at (0, 4) - Creates a line of 5 X's horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final game state for verification
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")