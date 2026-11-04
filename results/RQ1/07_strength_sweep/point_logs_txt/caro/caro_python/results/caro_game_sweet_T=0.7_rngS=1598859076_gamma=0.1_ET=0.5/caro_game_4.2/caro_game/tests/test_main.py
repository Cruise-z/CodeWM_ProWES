"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board has the expected configuration
    board_state = game.board()
    assert board_state[7][7] == Player.X  # Center move
    assert board_state[7][6] == Player.O  # Second move
    assert board_state[7][8] == Player.X  # Third move
    assert board_state[7][5] == Player.O  # Fourth move
    assert board_state[7][9] == Player.X  # Fifth move
    assert board_state[7][4] == Player.O  # Sixth move
    assert board_state[7][10] == Player.X  # Seventh move
    assert board_state[7][3] == Player.O  # Eighth move
    assert board_state[7][11] == Player.X  # Ninth move (winning move)


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before any other checks."""
    game = run_demo()  # This ends with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game to IN_PROGRESS state
    game.reset()
    
    # Move that is out-of-bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Move that occupies an existing cell should raise InvalidMoveError
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Reset the game state
    game = CaroGame(first_player=Player.X)
    
    # Execute the first 8 moves, expecting no win
    moves = [
        (7, 7),  # Move 1: Center of board
        (7, 6),  # Move 2: Left of center
        (7, 8),  # Move 3: Right of center
        (7, 5),  # Move 4: Further left
        (7, 9),  # Move 5: Further right
        (7, 4),  # Move 6: Even further left
        (7, 10), # Move 7: Even further right
        (7, 3),  # Move 8: Extending leftward
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Now make the 9th move to trigger the win
    game.move(7, 11)  # Move 9: Completing horizontal 5-in-a-row for X
    
    # Verify the win condition is met
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Start a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    game.move(0, 0)
    game.move(0, 1)
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that status is reset to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is reset to None
    assert game.winner() is None
    
    # Check that current player is reset to first player
    assert game.current_player() == Player.X