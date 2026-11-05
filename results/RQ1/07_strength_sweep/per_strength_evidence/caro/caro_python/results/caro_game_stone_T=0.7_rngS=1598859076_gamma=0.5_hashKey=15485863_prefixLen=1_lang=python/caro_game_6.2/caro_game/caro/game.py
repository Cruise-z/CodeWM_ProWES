"""Orchestration engine for the Caro game implementing core game logic."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """The core game engine for Caro.

    Manages game state, validates moves, handles turn progression,
    detects wins and draws, and maintains move history.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Defaults to 15.
            first_player: Which player makes the first move. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validation order is strictly enforced:
        1. First checks if game is over (GameOverError)
        2. Then checks if move is in bounds (InvalidMoveError)
        3. Then checks if cell is empty (InvalidMoveError)
        4. Finally executes the move if all validations pass
        
        Args:
            row: The row coordinate where the move is to be placed.
            col: The column coordinate where the move is to be placed.
            
        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Validate that game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # All validations passed - make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and update status
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        else:
            # Not a win - check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Continue game - switch to other player
                self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This clears the board, resets history, winner, and status to IN_PROGRESS,
        and restores the first player as the starting player.
        """
        # Reset the underlying board
        self._board = Board(self._board.size)
        # Clear game history
        self._history.clear()
        # Reset game status
        self._status = Status.IN_PROGRESS
        # Reset winner
        self._winner = None
        # Reset current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.
        
        Returns:
            A 2D list representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.
        
        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.
        
        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status
    
    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in victory.
        
        Returns:
            The player who won, or None if game is still in progress or ended in a draw.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """Get a copy of the move history.
        
        Returns:
            A list containing all moves made in the game so far.
        """
        return self._history.copy()