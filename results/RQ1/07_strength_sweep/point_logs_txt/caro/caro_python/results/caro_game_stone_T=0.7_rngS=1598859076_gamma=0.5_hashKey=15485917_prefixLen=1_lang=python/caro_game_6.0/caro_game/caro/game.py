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
    - Win condition checking
    - Draw condition checking
    - Turn taking
    - History recording
    - Game state reset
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
        """Execute a move for the current player at the specified position.

        The method performs validation in strict order:
        1. Check if the game is already over (GameOverError)
        2. Check if position is within bounds (InvalidMoveError)
        3. Check if position is already occupied (InvalidMoveError)
        
        On successful placement:
        - Records move in history
        - Checks for win condition
        - Updates status and winner if needed
        - Advances turn if game continues

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is not valid (out of bounds or occupied cell).
        """
        # Validate game status
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute valid move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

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
            # Continue playing, toggle player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Resets the board to empty, clears history, resets winner to None,
        and resets the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get current board state as a matrix.

        Returns:
            A deep copy of the current board's grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get current game status.

        Returns:
            The current status of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The winning player if game status is X_WON or O_WON, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history[:]