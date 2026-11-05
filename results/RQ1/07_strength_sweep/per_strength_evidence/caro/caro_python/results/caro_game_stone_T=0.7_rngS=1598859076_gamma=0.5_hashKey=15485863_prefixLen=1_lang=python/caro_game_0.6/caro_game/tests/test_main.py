"""Automated tests for the Caro game main execution and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board shows the correct pattern
    board = final_game.board()
    # Check that the winning row (7) has X's in positions 0-8
    for col in range(9):
        assert board[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play moves until game ends
    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6), (7, 2), 
        (7, 7), (7, 3), (7, 4), (7, 8)  # This should cause X win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if position is valid and empty, should still raise GameOverError
    game.reset()
    # Make a few moves to get to IN_PROGRESS state
    game.move(0, 0)
    game.move(1, 1)
    assert game.status() == Status.IN_PROGRESS
    
    # Now try to move on an occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Test moves 1-8 (no win yet)
    moves_1_to_8 = [
        (7, 0), (7, 5), (7, 1), (7, 6), (7, 2), 
        (7, 7), (7, 3), (7, 4)
    ]
    
    for i, (row, col) in enumerate(moves_1_to_8):
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Winner should be None
        assert game.winner() is None
        # History should have i+1 moves
        assert len(game.history()) == i + 1
    
    # Ninth move should result in win for X
    game.move(7, 8)  # Winning move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.O)
    
    # Play some moves to change state
    moves = [
        (0, 0), (1, 1), (2, 2), (3, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # O played first, so X's turn now
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Verify reset restores initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be back to first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can play again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1