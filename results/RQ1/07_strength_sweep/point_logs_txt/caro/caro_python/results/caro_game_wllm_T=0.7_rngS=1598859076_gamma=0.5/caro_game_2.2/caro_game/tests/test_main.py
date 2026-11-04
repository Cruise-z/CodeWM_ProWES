"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Execute the canonical nine-move demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the moves were made in the expected sequence
    expected_moves = [
        Move(7, 0, Player.X),
        Move(7, 1, Player.O),
        Move(7, 2, Player.X),
        Move(7, 3, Player.O),
        Move(7, 4, Player.X),
        Move(7, 5, Player.O),
        Move(7, 6, Player.X),
        Move(7, 7, Player.O),
        Move(7, 8, Player.X)
    ]
    
    actual_moves = final_game.history()
    assert actual_moves == expected_moves


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and make moves until it's won
    game = CaroGame()
    # Play the first 8 moves of the canonical sequence (no win yet)
    for i, (row, col) in enumerate([
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7)
    ]):
        game.move(row, col)
    
    # Verify the game is still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make another move - this should cause X to win
    game.move(7, 8)
    
    # Verify the game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Now try to make another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column too large
    
    # Test occupied cell
    game.move(7, 7)  # Make a valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh
    game = CaroGame()
    
    # Play the first 8 moves without a win
    for i, (row, col) in enumerate([
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7)
    ]):
        game.move(row, col)
        # Verify no win after first 7 moves
        if i < 7:
            assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move which should result in a win
    game.move(7, 8)
    
    # Verify X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create a game and play some moves
    game = CaroGame()
    
    # Play the first 5 moves of the canonical sequence
    for row, col in [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4)]:
        game.move(row, col)
    
    # Verify the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 5
    
    # Reset the game
    game.reset()
    
    # Verify the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None