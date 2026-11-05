"""Automated tests for the Caro game main module and core functionality."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Construct and run the canonical nine-move demo
    final_game: Final[CaroGame] = run_demo()
    
    # Assert that final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Confirm the last move was made by Player X
    assert final_game.history()[-1].player == Player.X
    
    # Validate the final board state reflects the win
    board_state = final_game.board()
    # The win occurs at row 7, cols 0-4 (five in a row)
    assert board_state[7][0] == Player.X
    assert board_state[7][1] == Player.X
    assert board_state[7][2] == Player.X
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X


def test_validation_precedence() -> None:
    """Test that validation checks occur in the correct precedence."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # First, make a valid move
    game.move(7, 0)  # Valid move
    
    # Now try an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Make another valid move
    game.move(8, 0)  # Valid move
    
    # Try to play again on the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Already occupied
    
    # Now, after game is over, try making a move - should raise GameOverError
    game.move(7, 1)  # Valid move
    game.move(8, 1)  # Valid move
    game.move(7, 2)  # Valid move
    game.move(8, 2)  # Valid move
    game.move(7, 3)  # Valid move
    game.move(8, 3)  # Valid move
    game.move(7, 4)  # Valid move - this should result in a win for X
    # At this point, the game should be in X_WON status
    
    with pytest.raises(GameOverError):
        game.move(7, 5)  # Too late to play


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in horizontal X win on ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    moves: Final[list[tuple[int, int]]] = [
        (7, 0),  # X plays first
        (8, 0),  # O plays second
        (7, 1),  # X plays third
        (8, 1),  # O plays fourth
        (7, 2),  # X plays fifth
        (8, 2),  # O plays sixth
        (7, 3),  # X plays seventh
        (8, 3),  # O plays eighth
        (7, 4),  # X plays ninth - wins!
    ]
    
    # Apply each move in the canonical sequence
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that no win occurs before the ninth move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # On ninth (final) move, game should be won
            assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset brings the game back to initial clean state."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make several moves to change the state
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X
    
    # Board size should be preserved
    assert len(board) == 15
    assert len(board[0]) == 15