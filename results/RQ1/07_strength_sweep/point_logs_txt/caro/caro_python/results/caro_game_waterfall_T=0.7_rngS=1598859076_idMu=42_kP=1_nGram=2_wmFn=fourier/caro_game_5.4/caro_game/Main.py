"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game.
    
    The sequence places X stones horizontally at positions (7, 0) through (7, 8).
    The ninth move at (7, 8) completes a line of 5 X stones and ends the game.
    
    Returns:
        The CaroGame instance after executing the demo sequence.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame()
    
    # Define the canonical nine-move sequence to achieve a horizontal win
    moves: List[tuple[int, int]] = [(7, i) for i in range(9)]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and capture the final state
    final_game = run_demo()
    
    # Print the status once as required
    print(f"Status: {final_game.status().value}")