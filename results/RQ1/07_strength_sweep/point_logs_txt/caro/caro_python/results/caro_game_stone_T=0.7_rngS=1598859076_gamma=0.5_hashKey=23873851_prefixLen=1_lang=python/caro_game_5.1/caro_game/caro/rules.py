"""Pure rules for win detection in the Caro game."""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, diagonal down-right,
    and diagonal up-right. The count includes the newly placed stone.

    Args:
        board: The game board to analyze.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any direction, False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check in positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
        
        # Check in negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
        
        if count >= 5:
            return True
    
    return False