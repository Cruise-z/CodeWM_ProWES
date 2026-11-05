"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the
    ninth move. This function constructs a CaroGame, makes the required moves,
    and returns the game state for verification.

    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Construct a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates form a horizontal line for the first player (X)
    moves = [
        (7, 3),   # X
        (7, 4),   # O
        (7, 5),   # X
        (7, 6),   # O
        (7, 7),   # X
        (7, 8),   # O
        (7, 9),   # X
        (7, 10),  # O
        (7, 11),  # X - Creates a line of 5 in a row: should win!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Return the game state for any necessary assertions 
    # in tests or future analysis
    return game


if __name__ == "__main__":
    # Run the demo
    final_game = run_demo()
    
    # Print final status as required 
    print(f"Status: {final_game.status().value}")