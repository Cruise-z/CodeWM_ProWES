"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The board is 15x15 with Player X starting first.
    
    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Initialize the game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates are chosen to create a horizontal line of 5 stones
    # for Player X, resulting in a win on the 9th move
    moves = [
        (7, 5),  # X plays at (7,5)
        (7, 6),  # O plays at (7,6)
        (7, 4),  # X plays at (7,4)
        (7, 7),  # O plays at (7,7)
        (7, 3),  # X plays at (7,3)
        (7, 8),  # O plays at (7,8)
        (7, 2),  # X plays at (7,2)
        (7, 9),  # O plays at (7,9)
        (7, 1),  # X plays at (7,1) - This should create a horizontal win for X
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final game state
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final game status as a single line
    print(f"Status: {final_game.status().value}")