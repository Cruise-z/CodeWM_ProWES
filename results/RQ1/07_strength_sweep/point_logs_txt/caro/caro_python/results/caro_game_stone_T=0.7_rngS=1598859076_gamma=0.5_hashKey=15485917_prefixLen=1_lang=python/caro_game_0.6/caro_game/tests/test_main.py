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
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X
    
    # Verify the board shows a horizontal win for X
    board_state = game.board()
    # Check that the winning line is indeed X's
    for col in range(4, 9):  # Columns 4 through 8
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play until game ends in a win
    moves = [(7, 4), (8, 4), (7, 5), (8, 5), (7, 6), (8, 6), (7, 7), (8, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in X_WON state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError before any other check
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Ensure state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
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
    
    # Test occupied cell
    game.move(7, 7)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell
    
    # Ensure state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first 8 moves (no win yet)
    moves = [(7, 4), (8, 4), (7, 5), (8, 5), (7, 6), (8, 6), (7, 7), (8, 7)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Make the 9th move that causes X to win horizontally
    game.move(7, 8)
    
    # Verify X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(7, 4), (8, 4), (7, 5), (8, 5)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None