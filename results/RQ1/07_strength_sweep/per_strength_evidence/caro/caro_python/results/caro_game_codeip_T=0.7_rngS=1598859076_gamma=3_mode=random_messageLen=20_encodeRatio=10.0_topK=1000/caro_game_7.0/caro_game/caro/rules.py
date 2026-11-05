"""Pure win detection rules for the Caro game."""
from typing import List
from .board import Board
from .types import Player


def _count_in_direction(board: Board, row: int, col: int, player: Player, delta_row: int, delta_col: int) -> int:
    """Count consecutive cells in a given direction including the initial cell.
    
    Args:
        board: The board to check.
        row: Starting row index.
        col: Starting column index.
        player: The player whose pieces to count.
        delta_row: Directional row step (0, 1, or -1).
        delta_col: Directional column step (0, 1, or -1).
        
    Returns:
        Number of consecutive cells (including starting cell) matching player in that direction.
    """
    count = 1  # Start count at 1 to include current cell
    current_row, current_col = row + delta_row, col + delta_col
    
    # Check in positive directional step (forward)
    while (
        board.in_bounds(current_row, current_col) and 
        board.get_cell(current_row, current_col) is player
    ):
        count += 1
        current_row += delta_row
        current_col += delta_col
        
    # Check in negative directional step (backward)
    current_row, current_col = row - delta_row, col - delta_col
    while (
        board.in_bounds(current_row, current_col) and 
        board.get_cell(current_row, current_col) is player
    ):
        count += 1
        current_row -= delta_row
        current_col -= delta_col
        
    return count


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check whether placing a stone of player at (row, col) creates five-in-a-row or more.
    
    Args:
        board: The board containing the game state.
        row: The row index where the new stone would go.
        col: The column index where the new stone would go.
        player: The player placing the new stone.
        
    Returns:
        True if placing player at (row, col) creates at least a line of length 5
        in any of four primary directions; false otherwise.

    Precondition: Cell must be within board bounds as checked by in_bounds.
                  Cell must be empty as checked by calling is_empty on board before move.
                  Player cannot be None.
    """
    # Check horizontal (left and right)
    count_horizontal: int = _count_in_direction(board, row, col, player, 0, 1)
    # Check vertical (up and down)
    count_vertical: int = _count_in_direction(board, row, col, player, 1, 0)
    # Check diagonal down-right
    count_diag_dr: int = _count_in_direction(board, row, col, player, 1, 1)
    # Check diagonal down-left (up and down)
    count_diag_dl: int = _count_in_direction(board, row, col, player, -1, 1)

    # Check if any of four directions form at least a line of length 5
    # We're looking to form at-least 5 stones connected in any straight-line direction
    # The total count for each axis includes the original one; so if we have 5 consecutive in any axis, we know there's victory
    # The check against five is sufficient because _count_in_direction counts from both ends
    # For horizontal we check the middle as the origin (for example: rightward+leftward from the middle)
    # For vertical it's upward+down
    # For diagnonals, also  leftward+leftward from the middle etc
    # The _count_in_direction ensures that if two sides meet with our stone,
    # then it is a count equal to 5+ (but only if they're actually part of a continuous line of same color stones)
    # However, we want to avoid counting the same cell multiple times,
    # so if we have something like XXXXX starting at position (0,3),
    # then when we check position (0,4), it will see 3 cells to the LEFT plus our own (which is 4),
    # then it will also see 1 cell right of our own (which totals up to 5),
    # The total count for that 7-cell pattern becomes 7 (when checking for index(0,4)),
    # meaning that if the minimum allowed count for victory is 5 it will pass.
    # The _count_in_direction counts from the start point and goes both directions,
    # so if the piece is surrounded in line of same color, its own cell is included as start,
    # then it adds left/right or top/bottom neighbors.
   
    # For simplicity in logic:
    # We check if any of our four linear directions has the required count
    # The way _count_in_direction works:
    #  We calculate number of cells in BOTH positive (forward) and negative directions,
    #  and add 1 to include current cell.
    #  This ensures that if there are N in straight sequence including current cell,
    #  count would correctly return N if all those tiles were same color.
   
     # At least a line of length 5 needs at-least 5 cells, including current cell.
   
     # All axes are checked independently.
   
     # The code below returns true iff we've found a line of length 5 or longer.
   
     # For full lines, a win occurs after placing the 5'th piece.
   
     # The checks for each axis:
    #  Horizontal check: horizontal line of at-least 5
    #  Vertical check:   Vertical     line of at-least 5
    #  Diag DR check:    Down right  diagonal line of at-least 5
    #  Diag UL check:    Down left   (up-down)     line of at-least 5
     
    
   return (
       count_horizontal >= 5 or count_vertical >= 5 or count_diag_dr >= 5 or count_diag_dl >= 5
   )