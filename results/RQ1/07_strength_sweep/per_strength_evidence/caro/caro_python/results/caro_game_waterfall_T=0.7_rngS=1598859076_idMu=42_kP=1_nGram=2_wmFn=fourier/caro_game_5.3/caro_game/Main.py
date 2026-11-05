"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game.
    
    The sequence places X stones horizontally at positions (7, 0) through (7, 8).
    The ninth move at (7, 8) triggers a win for X.
    
    Returns:
        The CaroGame instance after executing the demo sequence.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence to produce horizontal win for X
    moves: List[tuple[int, int]] = [(7, i) for i in range(9)]
    
    # Make each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")