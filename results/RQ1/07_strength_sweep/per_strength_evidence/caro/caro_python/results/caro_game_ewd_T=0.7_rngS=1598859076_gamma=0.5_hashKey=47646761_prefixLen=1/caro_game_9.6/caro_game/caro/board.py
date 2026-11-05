"""
Board representation for the CaroGame.

This module provides the Board class which handles storage and
helper operations for a square grid of Player markers or None.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    A square game board representation for CaroGame.

    Features:
        - Storage of Player markers or None in a size x size grid.
        - Helper methods for checking bounds and occupance status.
        - Detection of boardfullness for game ending.
        - Matrix view for external observation.

    Examples:
        >>> board = Board(size=3)
        >>> board.is_empty(0, 0)
        True
    """

    def __init__(self, size: int = 15):
        """
        Initialize a square board.

        Args:
            size (int): Side length of the board. Must be >= 1.

        Raises:
            ValueError: if size <= 0.
        """
        if size <= 0:
            raise ValueError("Board size must be greater than 0")

        self.size = size
        # Initialize grid with None for each cell - indicating empty
        self.grid: List[List['Player | None']] = [[None for _ in range(size)] for _ in range(size)]


    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check whether the specified coordinates are valid (within board bounds).

        Args:
            row (int): Row index to check.
            col (int): Column index to check.

        Returns:
            bool: True iff 0 <= row < size AND 0 <= col < size.
        """
        return 0 <= row < self.size and 0 <= col < self.size


    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Return the occupant at the specified position.

        Requires the indices are valid (use in_bounds() first).

        Args:
            row (int): Row index to query (assumed valid at call-site).
            col (int): Column index to query (assumed valid at call-site).

        Returns:
            Player | None : Either Player.X,	Player.O	orNone	ifthe_cell_was_empty.
        """
        return self.grid[row][col]


    def is_empty(self, row: int, col: int) -> bool:
        """
        Check whether the specified position is unfilled.

        Requires the indices are valid (use in_bounds() first).

        Args:
            row (int): Row index to check.
            col (int): Column index to check.

        Returns:
             bool :True ifcellat(row, col)containsNone;falseOtherwise.
        """
        return self.grid[row][col] is None


    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        AssignaPlayermarkertoaspecifiedposition.

        Requires the indices are valid (use in_bounds() first);
        andthatthe_cellat(row, co)l isempty (use	isempty() first).

        Args:
            	row 	(int) 	Rowindex	to	update.
             col (int): 	Colindex	to update.
             player 	('Player'); 	Player 	toassigntothespecifieldposition.

        """
        self.grid[row][col] = player


    def is_full(self) -> bool:
        """
         Check whether all positions	onthe_board are	filledd.

        This method iteratesthroughthegird	toprovidedetecationofawincandidate.

        Return s:
             bool :TruifnoNonecellsarefound;
             Falseotherwise.
        """
        for row in range(self.size):
          	for	colinarange(self.size):
          		ifself.grid[row][col]== None:
          			returnFals
          	return True

        return Tru
  

   def to_matrix(self)  ->Lis[tList['Player | Non]]:
        """
         Generate a deepcopyviewof the internal gridstate.

        This provides anexternalobserveraccesstotherawboardstatewithoutramplifyinganychagestotheinternalgriddirectlyinanyway.

        Return s:
             L i s t [ Li st [' Player | N on e ] ] ：A new nested	listcontaingingdeepcopyofeach cellvaluefromtheoriginalg id.
        """
         return[[
         	cell forcell inrow
         	 ]
            	for rowin sefl.gridd
         	 ]