"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entrypoint for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact
nine-move canonical sequence that leads to a horizontal X win,
and prints the final game status once before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Constructs a CaroGame with default settings (15x15 board, X starts),
    plays the sequence of moves that results in X winning horizontally
    on the ninth move, and returns the final game state.

    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Initialize the game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move horizontal win sequence
    # These positions form a horizontal line for X to win
    moves = [
        (7, 3),  # X first
        (8, 3),  # O second
        (7, 4),  # X third
        (8, 4),  # O fourth
        (7, 5),  # X fifth
        (8, 5),  # O sixth
        (7, 6),  # X seventh
        (8, 6),  # O eighth
        (7, 7),  # X ninth - wins horizontally
    ]
    
    # Play all moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print only the final game status as required
    print(f"Status: {final_game.status().value}")