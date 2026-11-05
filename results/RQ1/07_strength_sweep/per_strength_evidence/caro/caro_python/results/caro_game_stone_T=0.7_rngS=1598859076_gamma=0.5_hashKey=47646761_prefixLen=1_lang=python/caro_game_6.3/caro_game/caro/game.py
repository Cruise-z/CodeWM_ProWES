"""
Orchestrator for the Caro (Gomoku) game implementation.

This module contains the CaroGame class which coordinates the gameplay,
managing the board state, player turns, win detection, and game progression.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Represents a Caro (Gomoku) game instance.

    This class manages the game state, including the board, active player,
    game status, and move history. It handles game mechanics such as
    turn management, validation, win detection, and resetting the game.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.

        Args:
            size: The dimension of the square board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player's move at the specified coordinates.

        This method performs validation in the following precedence:
        1. Check if game is still in_progress; if not, raise GameOverError
        2. Check if move is within board bounds; if not, raise InvalidMoveError
        3. Check if target cell is empty; if not, raise InvalidMoveError
        
        If all validations pass:
        - Places the current player's stone on the board
        - Updates the game history
        - Checks for a winning condition
        - Updates game status and winner if appropriate
        - Switches to the next player if the game continues

        Args:
            row: The zero-based row index of the target cell.
            col: The zero-based column index of the target cell.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If move is out of bounds or targets an occupied cell.
        """
        # Step 1: Game status check
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is outside the board bounds")
        
        # Step 3: Cell occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")
        
        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Check for a winner
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not switch player since the game is now over
            return
        
        # If no winner, check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # If no win or draw, switch player and continue
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history, resets the status
        to IN_PROGRESS, clears any winner, and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List['Player | None']]:
        """
        Get a snapshot of the current board state.

        Returns:
            A deep copy of the board as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.

        Returns:
            The Player object (Player.X or Player.O) representing the current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.

        Returns:
            The Status enum value indicating the current game state.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the player who won the game, if any.

        Returns:
            Player object if a player has won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history[:]  # Return a shallow copy