"""CaroGame engine implementing move validation, turn management, and win detection."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Engine orchestrating the Caro game logic.

    This class manages the board, players, and game state, enforcing
    validation, turn management, and win detection rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Width and height of the square board. Default is 15.
            first_player: Player to start the game. Default is X.
        """
        self._board = Board(size)
        self._first_player = first_player
        self._current_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a move for the current player.

        Args:
            row: Row coordinate for the play.
            col: Column coordinate for the play.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the position is invalid (out of bounds or occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.inBounds(row, col):
            raise InvalidMoveError()

        if not self._board.isEmpty(row, col):
            raise InvalidMoveError()

        self._board.setCell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.isFull():
            self._status = Status.DRAW
        else:
            # Game continues; switch player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset game to initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy view of the current board.

        Returns:
             2d list of players or None values, preserving current board content.
        """
        return self._board.toMatrix()

    def current_player(self) -> Player:
        """Get current active player.

        Returns:
             Player representing the current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get current status of the game.

        Returns:
             Status indicating current state of the match.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get winning player if the match has ended in win.

        Returns:
             Player representing the winner, or None if the match is in progress or draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the complete move history.

        Returns:
             List of all completed moves.
        """
        return self._history.copy()