"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo that leads to an X win.

    Returns:
        The final CaroGame instance after completing all moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact nine-move sequence
    # Moves: (0, 0) through (0, 8) for player X, creating a horizontal win
    moves = [(0, n) for n in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the single status line as required
    print(f"Status: {final_game.status().value}")