"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class orchestrates game state management including:
    - Move validation and execution
    - Win and draw detection
    - Turn management
    - History tracking
    - Game reset functionality
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified location.

        The method follows strict validation precedence:
        1. Check if the game is over (raise GameOverError if so)
        2. Check if coordinates are within bounds (raise InvalidMoveError if not)
        3. Check if cell is empty (raise InvalidMoveError if not)
        4. Execute valid move:
            - Place player's stone
            - Record move in history
            - Check for win condition
            - Handle win/draw state transition
            - Toggle player if game continues

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game has already ended (status != IN_PROGRESS).
            InvalidMoveError: If the coordinates are invalid or cell is occupied.
        """
        # 1. Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if coordinates are valid
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is already occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 4. All validations passed - execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            winner = self._current_player
            self._status = Status.X_WON if winner == Player.X else Status.O_WON
            self._winner = winner
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Continue playing - toggle player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This restores:
        - An empty board
        - Clears move history
        - Resets game status to IN_PROGRESS
        - Clears the winner
        - Restores the first player as current player
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state.

        Returns:
            A nested list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player who is next to make a move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status of the game (e.g. IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The winning player if the game status is X_WON or O_WON, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves.

        Returns:
            A list of all moves made in the current game.
        """
        return self._history[:]