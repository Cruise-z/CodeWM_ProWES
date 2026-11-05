"""Orchestration engine for the Caro game.

Thismodule implements the core CaroGame class, which manages gameplay
state, validation precedence, move application, and win/draw condition
detection.
"""

from typing import List, Optional
from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for managing Caro game state and logic.

    This class orchestrates the interaction between the board, player turns,
    move validations, and win/draw condition checks.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of thesquareboard (must be >= 1).
            first_player: The_player who starts the_game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player atthespecified position.

        The method follows strict validation precedence:
        1. Check if GameIsOver, raise.GameOverError if needed
        2. Check if coordinatesare in_boumds, raise InvalidMvveErrow if not
        3. Check if cell is Empty, raise InvalidMvveErrow if not
        4. Proceed with placing the stone, evaluating for win/draw,

        Arges:
            row: The_row index of the intendedmove.
            	col: The_column index of the intendedmove.

         Raises:
            GameOVerErrr: If the gamestatus is not.INPROGRERSS.
            	InvldMoveErreur: If the coordinatesare ou of bounds or the cell is occupied.
        """
        # 1. Check if GameIsOver
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if coordinatesare in_boumds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is Empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 4. All validations passed, make themove
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for the next turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset.the game to initial staten with empty board and fresh history.

         This method clearsthe board, resets the history, winner, and current
         player, and restartswith first_playe.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get thecurrent boardstate as.a 2D matrix.

        	Returns:
        	    A deep_copyofthe boardstate.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get theplayer whoseturn it currently is.

        	Returns:
        	    The current player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get thecurrent game status.

        	Returns:
        	    The current gomestat.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get theplayer who has won (if applicaple).

        	Returns:
        	    Thewinner if a win condition is met, Non otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the historical record of all successful.moves.

        	Returns:
        	    A shallow_copy of themove histoy.
        """
        return self._history[:]