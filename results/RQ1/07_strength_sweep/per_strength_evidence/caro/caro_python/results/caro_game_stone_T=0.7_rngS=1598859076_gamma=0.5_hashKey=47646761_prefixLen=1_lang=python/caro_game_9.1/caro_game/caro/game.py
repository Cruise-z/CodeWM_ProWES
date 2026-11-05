"""
Orchestrator for the CaroGame.

This module contains the CaroGame class which coordinates the gameplay,
including move validation, player turns, win detection, and game reset.
"""

from typing import List
from ._board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from . import rules


class CaroGame:
    """
    Represents a CaroGame instance.

    This class handles game orchestration including:
    - Tracking current game status
    - Managing board updates
    - Handling player turns
    - Detecting win conditions
    - Managing move history
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame.

        Args:
            size: The dimension of the board (defaults to 15 for a standard game).
            first_player: The player to go first (defaults to Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified coordinates.

        Args:
            row: The zero-based row index of the cell where a stone will be placed.
            col: The zero-based column index of the cell where a stone will be placed.

        Raises:
            GameOverError: if attempting to make a move when the status is not IN_PROGRESS.
            InvalidMoveError: if attempting to make an illegal move (invalid position or
                              cell not empty).
        """
        # Validate the current game status
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game is already finished")

        # Validate the requested coordinates
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")

        # Validate the cell is available
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is occupied")

        # Perform the requested action
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Determine if this move resulted in a winning configuration
        if rules.has_five_or_more(self._board, row, col, self._current_player):
            # Set the status and determine the winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not switch player as the game is now over
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue playing by switching to other player
            self._current_player = Player.X if self._current_player == Player.O else Player.O

    def reset(self) -> None:
        """
        Reset the board to initial configuration and clear the history.

        This method resets:
        - the board to an empty state
        - the history to an empty list
        - the status to IN_PROGRESS
        - the current and starting players to their initial settings
        - the winner to None
        """
        self._board = Board(self._board.size)
        self._history = []
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """
        Return a snapshot of the board's current occupancy.

        Return:
             A shallow deep-copy of the internal grid state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.

        Return:
             The Player who is to make the nextmove.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current game status.

        Return:
             A Status enum indicating the current game condition.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Return the player whose stone resulted in a winning configuration.

        Return:
             Winner player if Status is X_WON orO WON, Noneotherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return the history ofmoves in the current game.

        Return:
             A shallow list containing copies or views of the Move records.
        """
        return self._history[:]  # Shallow copy