"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify board reflects the final state
    board_state = game.board()
    assert board_state[0][4] == Player.X  # Last move
    assert board_state[0][3] == Player.O  # Previous move
    assert board_state[0][2] == Player.X  # Previous move
    assert board_state[0][1] == Player.O  # Previous move
    assert board_state[0][0] == Player.X  # First move


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make some valid moves to progress the game
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    
    # At this point, game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make another move in a valid position (should succeed)
    game.move(0, 4)  # X
    assert game.status() == Status.X_WON  # X wins
    
    # Now try to make another move (should fail with GameOverError)
    with pytest.raises(GameOverError):
        game.move(2, 2)
    
    # Reset the game first
    game.reset()
    
    # Try move out of bounds (should fail with InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    # Reset again
    game.reset()
    
    # Try move to occupied cell (should fail with InvalidMoveError)
    game.move(0, 0)  # X
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    # Reset the game state
    game = CaroGame()
    
    # Store moves to verify them later
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X
    ]
    
    # Execute moves, checking the state after each
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress until the ninth move
        if i < 8:  # Before the ninth move
            assert game.status() == Status.IN_PROGRESS
        else:  # On the ninth move
            assert game.status() == Status.X_WON
    
    # Verify final board state shows win condition met
    board_state = game.board()
    
    # X should have won horizontally in row 0
    for col in range(5):  # cols 0 to 4 inclusive
        assert board_state[0][col] == Player.X
    
    # All other positions should be empty or non-X (except for the Os)
    for row in range(15):  # Full board height
        for col in range(15):  # Full board width
            # Skip positions of the winning line (already checked)
            if row == 0 and 0 <= col <= 4:
                continue
            # Skip positions of the Os
            if row == 1 and 0 <= col <= 3:
                continue
            # Everything else should be empty
            assert board_state[row][col] is None


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves to change game state
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    
    # At this point, game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Store the initial state
    initial_board = game.board()
    
    # Reset the game
    game.reset()
    
    # After reset, game state should be clean
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert len(game.history()) == 0
    
    # Board should be completely empty
    reset_board = game.board()
    
    # Verify boards are equal (both should be empty)
    for row_idx in range(len(initial_board)):
        for col_idx in range(len(initial_board[row_idx])):
            # Reset board should be entirely empty
            assert reset_board[row_idx][col_idx] is None
            # Initial board had some moves, so those positions aren't empty
            # They're just for comparison verification, not correctness