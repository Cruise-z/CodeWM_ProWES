"""
Pure rule definitions for the Caro (Gomoku) game.

This module contains the logic for detecting wins in the Caro game,
specifically the `has_five_or_more` function that checks if a player
has five or more stones in a continuous line in any of the four
principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: "Board",
    row: int,
    col: int,
    player: "Player"
) -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.

    This function checks all four principal directions (horizontal,
    vertical, diagonal down-right, diagonal up-right) from the
    given cell to count how many consecutive stones belonging to 
    the specified player exist, including the new stone.

    A win condition is met when there are five or more stones in
    a continuous line.

    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the new stone.
        col: The zero-based column index of the new stone.
        player: The player whose stone is being placed.

    Returns:
        True if the player has 5 or more stones in a continuous
        line in at least one of the four principal directions;
        False otherwise.
    """
    # Define four principal directional offsets: 
    # right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (→)
        (1, 0),   # Vertical (↓)
        (1, 1),   # Diagonal (↘)
        (-1, 1)   # Anti-diagonal (↗)
    ]
    
    for dr, dc in directions:
        # Count stones in this direction
        count = 1  # Start with the new stone
        
        # Count stones in the forward direction (dr, dc)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count stones in the backward direction (-dr, -dc)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found 5 or more stones in a continuous line, it's a win
        if count >= 5:
            return True
            
    return False