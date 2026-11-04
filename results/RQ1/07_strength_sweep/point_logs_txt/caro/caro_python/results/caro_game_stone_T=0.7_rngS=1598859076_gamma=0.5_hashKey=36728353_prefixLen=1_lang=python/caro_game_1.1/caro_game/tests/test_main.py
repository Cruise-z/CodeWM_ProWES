"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board is full (since we have 9 moves on a 15x15 board, it's not full yet)
    # But we can check that the board has the expected moves made
    board_state = final_game.board()
    
    # Check that the winning move (7, 10) is made by Player.X
    assert board_state[7][10] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # First, play moves until game ends
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test move on occupied cell
    game.move(7, 6)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Try to occupy the same cell
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn
    assert len(game.history()) == 1  # Only one move made


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first 8 moves - no win expected
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, status should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        # Winner should be None
        assert game.winner() is None
        # History should reflect the move
        assert len(game.history()) == i + 1
        # Current player should alternate
        if i % 2 == 0:
            assert game.current_player() == Player.O
        else:
            assert game.current_player() == Player.X
    
    # Now make the 9th move which should result in a win for X
    game.move(7, 10)  # This completes a horizontal line of 5 stones for X
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Check that the last move was recorded
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 10
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has ended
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
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None