"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the board shows the expected win configuration
    board_state = game.board()
    # Check that the winning line is present
    for col in range(5, 14):  # Columns 5 through 13
        assert board_state[7][col] == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the winner is X
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state for X
    moves = [(7, 5), (6, 5), (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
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
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move on occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These moves should result in no win until the 9th move
    moves = [
        (7, 5),  # X plays at center-left
        (7, 6),  # O plays adjacent
        (7, 7),  # X plays next
        (7, 8),  # O plays adjacent
        (7, 9),  # X plays next
        (7, 10), # O plays adjacent
        (7, 11), # X plays next
        (7, 12), # O plays adjacent
    ]
    
    # Make first 8 moves
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Check that the board reflects these moves
        board_state = game.board()
        # Verify X has moved at even indices (0, 2, 4, 6) in the moves list
        if i % 2 == 0:  # X's move
            assert board_state[row][col] == Player.X
        else:  # O's move
            assert board_state[row][col] == Player.O
    
    # Make the 9th move to trigger win
    game.move(7, 13)  # X plays last to win horizontally
    
    # Verify win condition is met
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    moves = [(7, 5), (7, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has moves in history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify the winner is None
    assert game.winner() is None
    
    # Verify the status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is back to first player
    assert game.current_player() == Player.X