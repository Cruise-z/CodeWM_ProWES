"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms a line of five or more stones.

    Checks all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The game board where the move is being made
        row: The row coordinate where the stone is placed
        col: The column coordinate where the stone is placed
        player: The player placing the stone

    Returns:
        True if placing the stone forms five or more contiguous stones,
        False otherwise

    Precondition:
        Caller ensures (row, col) is a valid, empty position.
        This should be validated at the engine level.
        This implementation only verifies the newly placed stone.
        Does not mutate any state.
        All board access uses get_cell/in_bounds methods to ensure correctness
        regardless of board implementation.
    """
    # Direction vectors for checking lines:
    # horizontal, vertical, diagonal down-right, diagonal up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone

        # Count forwards along the direction vector (positive direction)
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
        
        # Count backwards along the direction vector (negative direction)
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
        
        # If there are at least 5 stones (count >= 5) then player wins
        if count >= 5:
            return True
    
    return False