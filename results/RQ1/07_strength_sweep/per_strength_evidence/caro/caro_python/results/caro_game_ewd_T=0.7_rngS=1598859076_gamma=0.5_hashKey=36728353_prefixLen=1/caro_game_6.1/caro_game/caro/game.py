"""Game engine for the Caro game."""

from typing import List, Optional, final

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


@final
class CaroGame:
    """Engine coordinating the Caro game logic.

    This class manages the board, players, game state, and enforces game rules
    such as move validation, turn management, win detection, and reset functionality.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The size of the square board (default is 15).
            first_player: The player who goes first (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.
        
        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.
            
        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid:
                - outside board boundaries.
                - cell is already occupied.
        """
        # Step 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move after the game has ended.")
            
        # Step 2: Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Move ({row}, {col}) is out of bounds for board of size {self._board.size}")
            
        # Step 3: Validate if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Cannot place player {self._current_player} at ({row}, {col}) because it's already occupied")
        
        # All validations pass - proceed with the move
        self._board.set_cell(row, col, self._current_player)
    
        # Record the move to history
        move = Move(row, col, self._current_player)
        self._history.append(move)
    
        # Step 4: Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set game result
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            
            # Do not switch player (game ends here)
            return
            
        # Step 5: Check for a draw (board full but nobody won yet)
        if self._board.is_full():
            self._status = Status.DRAW
            # Do not switch player (game ends here)
            return
            
        # Step 6: Switch player (game continues)
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This clears the board, history, and restores initial game settings.
        """
        # Reset board to empty state
        self._board = Board(self._board.size)
        
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board matrix.
        
        Returns:
            A new list of lists representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently making a move.
        
        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.
        
        Returns:
            The status of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status
    
    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win, or None if ongoing or draw.
        
        Returns:
            The winning player (Player.X or Player.O), or None if the game is not won yet
            or ended in a draw.
        """
        return self._winner
        
    def history(self) -> List[Move]:
        """Get a copy of the move history.
        
        Returns:
            A shallow copy of the list of moves in chronological order.
        """
        return self._history.copy()