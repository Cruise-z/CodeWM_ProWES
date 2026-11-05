"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence places X stones horizontally at positions (7,0) through (7,8)
    resulting in X winning on the ninth move.
    
    Returns:
        The final CaroGame state after the demo sequence.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame()
    
    # Canonical nine-move sequence to achieve horizontal win for X
    moves: List[tuple[int, int]] = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
                                   (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")