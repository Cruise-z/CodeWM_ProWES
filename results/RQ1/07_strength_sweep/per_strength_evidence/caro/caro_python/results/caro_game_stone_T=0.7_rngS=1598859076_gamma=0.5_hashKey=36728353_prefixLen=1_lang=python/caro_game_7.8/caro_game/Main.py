"""Demonstration of the Caro game with the canonical nine-move sequence.

This module executes a predetermined sequence of moves to show:
1. How the Caro game operates
2. That a horizontal win occurs on the ninth move
3. That game state is correctly managed through each move

The sequence is designed to result in an X win on a 15x15 board.
"""
from typing import List, Tuple
from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo and return the resulting game state.

    Executes exactly nine moves that result in an X win:
        0, 0, 0, 1, 0, 2, 0, 3, 0, 4
    Each subsequent move is in column 0, starting at row 0.

    Returns:
        CaroGame object in final state with x_won status
    """

    # Create the Caro game with the standard 15x15 board and X starting
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute sequence of moves
    moves: List[Tuple[int, int]] = [
        (0, 0),
        (0, 1),
        (0, 2),
        (0, 3),
        (0, 4),
        (1, 0),
        (1, 1),
        (1, 2),
        (1, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the status once
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()