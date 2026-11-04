"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X won)
    assert game.current_player() == Player.X
    
    # Verify winner is X
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to win as Player X
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)  # This should win for X
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Ensure game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Play a valid move to put a stone
    game.move(7, 7)
    
    # Try to play on the same cell (occupied)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Ensure game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence resulting in a horizontal X win."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to horizontal win for Player X on the ninth move
    moves = [
        (7, 0),  # Player X
        (6, 0),  # Player O
        (7, 1),  # Player X
        (6, 1),  # Player O
        (7, 2),  # Player X
        (6, 2),  # Player O
        (7, 3),  # Player X
        (6, 3),  # Player O
        (7, 6),  # Player X - this move should complete a horizontal line of 5
    ]
    
    # Execute each move and verify game state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check status before last move (should still be IN_PROGRESS)
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Last move should result in X_WIN
            assert game.status() == Status.X_WON
    
    # Final assertions about game state
    assert len(game.history()) == 9
    assert game.current_player() == Player.X  # Won game, current player is irrelevant
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame()
    
    # Play some moves to change game state
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)  # This wins for X
    
    # Game should be won
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None