"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Assert that the final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Assert that exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was indeed at (7, 4) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON after nine moves
    
    # Attempting a move after game has ended should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row for 15x15
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds column for 15x15
    
    # Test moving to an occupied cell (should raise InvalidMoveError)
    game.move(7, 7)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to make move at same position


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence leads to horizontal X win on ninth move."""
    game = CaroGame()
    
    # The canonical moves leading to horizontal win
    moves: List[tuple[int, int]] = [
        (7, 0),  # X first move
        (8, 0),  # O
        (7, 1),  # X second move
        (8, 1),  # O
        (7, 2),  # X third move
        (8, 2),  # O
        (7, 3),  # X fourth move
        (8, 3),  # O
        (7, 4),  # X fifth move (winning move)
    ]
    
    # Play all moves except the last one
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        
        # After each move except the last, game should be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
        # History should reflect the move just made
        assert len(game.history()) == i + 1
    
    # Now play the winning move (seventh move in the list)
    row, col = moves[8]
    game.move(row, col)
    
    # With the ninth move (seventh move in the list), X should win horizontally
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # The final history entry should be the winning move
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 4
    assert winning_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset brings the game back to an initial clean state."""
    game = run_demo()  # Get a game at the end of the canonical sequence
    
    # Reset the game to clear it
    game.reset()
    
    # Board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None

    # History should be cleared
    assert game.history() == []

    # Current player should revert to first player
    assert game.current_player() == Player.X
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None