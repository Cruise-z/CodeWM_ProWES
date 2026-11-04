"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
protocol-level tests that focus on runtime wiring, core rules, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the game is in the expected final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    # The board should have X marks from (0,0) to (0,8)
    board_state = final_game.board()
    for col in range(9):
        assert board_state[0][col] == Player.X
    # The rest of the board should be empty
    for row in range(15):
        for col in range(15):
            if row != 0 or col > 8:
                assert board_state[row][col] is None


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until win
    game = CaroGame(first_player=Player.X)
    
    # Play moves to create a win for X
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4)]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is won by X
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Verify state is unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 5


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for invalid moves."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test move on occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same cell
    
    # Test out-of-bounds column
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play first eight moves (all X)
    for i in range(8):
        game.move(0, i)
        # Verify no win after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play ninth move - should result in win for X
    game.move(0, 8)
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that the reset method restores the game to initial state."""
    # Create a game and play some moves
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should be first player
    
    # Verify board is empty
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None