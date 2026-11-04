"""Pure rules for Caro game win detection.

This module contains the implementation of the win detection rule
for the Caro game. It determines whether a player has won by
forming a line of five or more stones in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) from the newly placed stone to see
    if there's a continuous line of the same player's stones that includes the
    newly placed one and has length >= 5.

    Args:
        board: The board instance to analyze.
        row: The row coordinate where the stone was placed.
        col: The column coordinate where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if a line of five or more stones in any direction exists,
        False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
            
    return False