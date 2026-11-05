"""Engine implementation for Caro game orchestration.

The CaroGame class manages the complete game lifecycle, handling
turns, validation, win detection, and state transitions according to
strict validation precedence rules.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Core game engine managing board, players, and state progression.

    Orchestrates game turns, applies validation in strict precedence order,
    checks for wins/draws, and maintains move history.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Width and height of the square board. Default is 15.
            first_player: Which player starts. Default is X.
        """
        self._board: Board = Board(size)
        self._first_player: Player = first_player
        self._current_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    
    def move(self, row: int, col: int) -> None:
        """Play a turn, updating the board and state according to Caro rules.

        Validation proceeds in strict order:
        1) If status != IN_PROGRESS: raise GameOverError before other checks
        2) If not board.in_bounds(): raise InvalidMoveError
        3) If not board.is_empty(): raise InvalidMoveError
        On successful validation:
        - Place stone at (row, col) for current player
        - Record this Move in history
        - Check for winning sequence
           - Win: set status to winner's status, set winner, don't toggle
           - Draw: set status to DRAW if board is full
           - Normal: advance turn (toggle) if not draw and not won

        Args:
             row: Vertical index (0-based from top) to place the stone.
             col: Horizontal index (0-based from left) to place the stone.

        Raises:
             GameOverError: If the current status is not IN_PROGRESS.
             InvalidMoveError: If move is invalid (out of bounds or cell occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            # Do not change player because win is final
        elif self._board.is_full():
            # All positions taken, draw
            self._status = Status.DRAW
        else:
            # Game proceeds
            # Next player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X


    def reset(self) -> None:
        """Restart the board to empty state, clearing all history and winners.

        Restores initial game setup:
        - Reset board to empty
        - Reset status to IN_PROGRESS
        - Reset winner to None
        - Reset player back to original first_player
        - Reset move history to empty list
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    
    def board(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy snapshot of the current board.

        This allows external clients (like UIs or analysis tools) to
         inspect game content without modifying internal state.

        Returns:
             Deep copy (shallow list, deep inner list) representing current board content.
        """
        return self._board.to_matrix()

    
    def current_player(self) -> Player:
        """Retrieve the player who is to make the next move.

        Returns:
             Player identifier (Player.X or Player.O) for the current active user.
        """
        return self._current_player

    
    def status(self) -> Status:
        """Retrieve the current state of the match.

        This can be one of:
        - IN_PROGRESS: Normal game play is ongoing
        - X_WON: Player 'X' achieved a winning sequence
        - O_WON: Player 'O' achieved a winning sequence
        - DRAW: Board is full with no winners

        Returns:
             Status enum describing overall game outcome or state.
        """
        return self._status


    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the match has concluded with a victor.

        This is None if the match is in progress or resulted in a drawing.

        For a completed game, returns Player representing the winner.

        Raises:
             ValueError: If status is not a terminal condition (WIN or DRAW).

        Returns:
             Player identifier (Player.X or Player.O) if player won, None if none.
        """
        return self._winner


    def history(self) -> List[Move]:
        """Retrieve the sequence of moves in this game.

        Provides ordered records of all successfully played turns.

        Important: Returned list is copy; modifications won't affect internal history.

        Returns:
             Shallow copy (list reference) to current move history.
        """
        return self._history.copy()