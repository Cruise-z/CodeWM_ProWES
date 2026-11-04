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
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify board reflects the final state
    board_state = game.board()
    assert board_state[7][0] == Player.X
    assert board_state[7][1] == Player.O
    assert board_state[7][2] == Player.X
    assert board_state[7][3] == Player.O
    assert board_state[7][4] == Player.X
    assert board_state[7][5] == Player.O
    assert board_state[7][6] == Player.X
    assert board_state[7][7] == Player.O
    assert board_state[7][8] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # The game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Should fail since cell is occupied
    
    # Game state should be unchanged after InvalidMoveError
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no wins should occur
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make 9th move - this should result in a win for X
    game.move(7, 8)
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Final board state should show the winning line
    board_state = game.board()
    for i in range(5):  # X stones at positions 7,0 through 7,4
        assert board_state[7][i] == Player.X
    for i in range(5, 9):  # O stones at positions 7,5 through 7,8
        assert board_state[7][i] == Player.O


def test_reset_behavior() -> None:
    """Test that reset method restores game to initial clean state."""
    # Run the canonical demo first
    game = run_demo()
    
    # Verify game is in won state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O