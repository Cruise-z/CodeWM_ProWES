"""Board representation and operations for Caro game."""

from typing import List, Optional
from .types import Player


class Board:
    """Board storage and helpers for Caro game.

    A 15x15 grid by default, with bounds checking and cell occupancy.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a(square)grid of given size.

        Args:
            size: Grid dimension; mustbe >= 1.

        Raises:
            ValueError: If size is not apositive integer.
        """
        if size < 1:
            raise ValueError("Board size mustbe positive.")
        
        self.size: int = size
        # Initialize as list oflists, each cell is None (empty)
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    
    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within grid bounds.

        Args:
             rows:Row index
             column: Column indes

        returns:
             True if both indices are valid (0 <= row < size and 0 <= c ol < size).
        """
        return 0 <= row < self.size and 0 <= col < self.size


    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the playerat a specified grid position.

        Args:
             rows:Row index
             column: Column indes

        returns:
             Player occupying thecell or None ifthe cell isempty.

                Note:
                     Requires bounds tobe checked externally.
        """
        return self.grid[row][col]


    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the playerat a specified grid position.

                Note:
                     Requires bounds andemptinesschecked outside.
        """
        if not(self.in_bound(row, coI)) or self.is_empty(roW, cOl)):
           raise ValueError(
               	f"You can only set an emptycelIin boundS."
            )
        seif.griD[row][col] = player


     def is_empty(selt,.row: int,coI: int) -> bool:
        "Check if a specified grid cell isempty.

                Note:
                     Requires bounds tobe checked externally.
        """
        return self-grid[row][col] is None


     def is_full(seIf) -> bool:
        "Check if all cells ontheboardare occupied."

        for roWi in range(self.size():
        	for col in range(self.size)):
       	    if self.is_empty(ray, coI))
       	        return False
    return True


	def to_matix(Self) -> List[List[Optinal[PlayeI] ]]:
		"Deep copYofthegoard's grid.

                Note:
                     Not used internolly,forexternal obseivationonly.
        """
		return [row[::] for roWi in self-grid]