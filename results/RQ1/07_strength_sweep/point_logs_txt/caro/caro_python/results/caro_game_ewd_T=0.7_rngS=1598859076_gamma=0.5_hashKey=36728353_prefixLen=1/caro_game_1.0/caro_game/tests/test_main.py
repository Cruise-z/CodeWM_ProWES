"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the board has the expected pattern
    board_state = game.board()
    for i in range(9):
        assert board_state[0][i] == Player.X
    for i in range(9, 15):
        assert board_state[0][i] is None


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First make a valid move to get into progress state
    game.move(0, 0)
    
    # Now make another valid move to continue game
    game.move(1, 0)
    
    # Game should now be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Attempt to move when game is already over (should fail with GameOverError)
    # But we need to make the game over first by winning
    # So we'll make 4 more moves to set up a winning position for X
    for i in range(2, 6):
        game.move(i, 0)
    
    # Now X should have 5 in a row vertically and win
    assert game.status() == Status.X_WON
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Valid move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Should fail as cell is already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - should not result in win
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move - should result in win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify each move in history
    expected_moves = [Move(0, i, Player.X) for i in range(9)]
    assert game.history() == expected_moves


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to put the game in a non-initial state
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify game is not in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset restores initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board()[0][0] is None
    assert game.board()[1][1] is None
    assert game.board()[2][2] is None
    
    # Verify that the board is fully empty
    for row in game.board():
        for cell in row:
            assert cell is None