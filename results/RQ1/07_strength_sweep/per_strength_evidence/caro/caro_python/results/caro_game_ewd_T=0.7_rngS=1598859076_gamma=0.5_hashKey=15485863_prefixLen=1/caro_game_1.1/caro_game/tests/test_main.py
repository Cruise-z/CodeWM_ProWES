"""Automated tests for the Caro game main execution and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the game has reached the expected final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    
    # Verify the board has the expected configuration for a horizontal win
    board = final_game.board()
    # Check that the first row has 9 X's in positions 0-8
    for i in range(9):
        assert board[0][i] == Player.X
    # Check that remaining cells are empty
    for i in range(9, 15):
        assert board[0][i] is None
    for row in range(1, 15):
        for col in range(15):
            assert board[row][col] is None


def test_validation_precedence() -> None:
    """Test that validation precedence is strictly enforced."""
    game = CaroGame(first_player=Player.X)
    
    # First, make a valid move
    game.move(0, 0)
    
    # Try to make another move - should succeed
    game.move(0, 1)
    
    # Now, try to make a move when game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 2)
    
    # Create a new game to test InvalidMoveError cases
    game2 = CaroGame(first_player=Player.X)
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, 15)
    
    # Make a valid move to occupy a cell
    game2.move(0, 0)
    
    # Try to move to the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(0, 0)
    
    # Ensure game state is unchanged after failed moves
    assert game2.current_player() == Player.X
    assert game2.status() == Status.IN_PROGRESS
    assert len(game2.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves, no wins should occur
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make ninth move - should result in win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Final board should show horizontal line of 9 X's
    board = game.board()
    for i in range(9):
        assert board[0][i] == Player.X
    for i in range(9, 15):
        assert board[0][i] is None
    for row in range(1, 15):
        for col in range(15):
            assert board[row][col] is None


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify state is changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset restores clean initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None] * 15 for _ in range(15)]
    
    # Reset again to ensure idempotency
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None] * 15 for _ in range(15)]