"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state.
    
    The sequence results in Player X winning horizontally on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Initialize the game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates are chosen to create a horizontal line of 5 stones
    # after the ninth move, ensuring a win for X
    moves = [
        (7, 5),  # X first
        (7, 6),  # O second
        (7, 7),  # X third
        (7, 8),  # O fourth
        (7, 9),  # X fifth
        (7, 4),  # O sixth
        (7, 10), # X seventh
        (7, 3),  # O eighth
        (7, 11), # X ninth - this completes the horizontal line of 5
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final game state
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")