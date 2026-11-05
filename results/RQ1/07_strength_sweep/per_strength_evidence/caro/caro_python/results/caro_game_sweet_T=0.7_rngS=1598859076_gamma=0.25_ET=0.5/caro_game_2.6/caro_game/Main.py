"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player.X
    on the ninth move. The game state is returned after all moves are executed.

    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Create a new game with default 15x15 board and Player.X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a line of 5 X's in a row
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Creates a line of 5 X's from (7,2) to (7,6)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")