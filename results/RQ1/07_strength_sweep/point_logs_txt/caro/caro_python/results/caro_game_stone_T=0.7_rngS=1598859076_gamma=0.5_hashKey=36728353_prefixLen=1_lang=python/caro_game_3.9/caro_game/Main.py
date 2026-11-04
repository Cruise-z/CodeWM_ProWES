"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo and return the final game state.

    The sequence places X stones at positions (7, 0) through (7, 8) to form
    a horizontal line of 9 stones, with the ninth move (7, 8) creating a
    win for X. The game prints only once at the end.

    Returns:
        The CaroGame instance in its final state (X_WON status).
    """
    # Create a new game with default 15x15 board and X starting first
    game = CaroGame()
    
    # Execute the canonical nine-move horizontal win sequence
    # All moves are in the same row (7) for a horizontal win
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status line as required
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()