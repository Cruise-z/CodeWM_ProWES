"""
Orchestration engine for the Caro game implementation.

This module contains the CaroGame class which orchestrates the game flow,
including move validation, player turns, win detection, and game state management.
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
    Orchestration engine for the Caro game.
    
    This class manages the overall game state, including the board,
    current player, game status, and move history. It handles game logic
    such as validating moves, detecting wins, managing turns, and resetting
    the game to its initial state.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: List['Move'] = []
        
    def move(self, row: int, col: int) -> None:
        """
        Make a move at the specified position.
        
        This method performs the following validations in order:
        1. Check if the game is still in progress. Raise GameOverError if not.
        2. Check if the move coordinates are within board bounds. Raise InvalidMoveError if not.
        3. Check if the target cell is empty. Raise InvalidMoveError if not.
        
        If all validations pass:
        - Updates the board with the current player's stone
        - Records the move in the history
        - Checks for a winning condition
        - Updates game status and winner if appropriate
        - Switches the current player if the game continues
        
        Args:
            row: The row index of the move (0-based).
            col: The column index of the move (0-based).
            
        Raises:
            GameOverError: If attempted to make a move when the game is not in progress.
            InvalidMoveError: If move coordinates are out of bounds or cell is occupied.
        """
        # Step 1: Validate game status
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Step 2: Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # All validations passed, proceed with the move
        # Update the board
        self._board.set_cell(row, col, self._current_player)
        
        # Record the move
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the winner and game status
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not switch player since the game is now over
        elif self._board.is_full():
            # Game is a draw
            self._status = Status.DRAW
            self._winner = None
        else:
            # Continue playing, switch player
            self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method clears the board, resets the history, resets the status
        to IN_PROGRESS, clears any winner information, and restores the
        current player to the starting player.
        """
        # Reset the board to initial state
        self._board = Board(self._board.size)
        # Clear history
        self._history.clear()
        # Reset status
        self._status = Status.IN_PROGRESS
        # Clear winner
        self._winner = None
        # Restore first player as current player
        self._current_player = self._first_player
    
    def board(self) -> List[List['Player | None']]:
        """
        Get a snapshot of the current board state.
        
        Returns:
            A deep copy of the board as a 2D list.
        """
        return self._board.to_matrix()
    
    def current_player(self) -> 'Player':
        """
        Get the player whose turn it currently is.
        
        Returns:
            The Player object representing the current active player.
        """
        return self._current_player
    
    def status(self) -> 'Status':
        """
        Get the current game status.
        
        Returns:
            The Status enumeration indicating the current game state.
        """
        return self._status
    
    def winner(self) -> 'Player | None':
        """
        Get the winner of the game, if any.
        
        Returns:
            The Player who won if the game status is X_WON or O_WON, None otherwise.
        """
        return self._winner
    
    def history(self) -> List['Move']:
        """
        Get the history of moves made in the current game.
        
        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()