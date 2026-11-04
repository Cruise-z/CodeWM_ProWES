"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify current player is still Player.X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends (should be X win)
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5),
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even valid moves should fail
    with pytest.raises(GameOverError):
        game.move(1, 1)
    
    # Game state should be unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds (negative indices)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out-of-bounds (beyond limits)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move out-of-bounds (negative indices)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try to move out-of-bounds (beyond limits)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make a valid move
    game.move(7, 4)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 4)
    
    # Try to move to a different occupied cell
    game.move(6, 4)
    with pytest.raises(InvalidMoveError):
        game.move(6, 4)
    
    # Game state should be unchanged except for the first move
    assert len(game.history()) == 2
    assert game.current_player() == Player.O


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play through the first 8 moves - no win should occur
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5),
        (7, 6), (6, 6), (7, 7), (6, 7)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Ensure no win after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Now make the ninth move that creates horizontal win for X
    game.move(7, 8)
    
    # Should have a win for X now
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5),
        (7, 6)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # State should be restored to initial
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None