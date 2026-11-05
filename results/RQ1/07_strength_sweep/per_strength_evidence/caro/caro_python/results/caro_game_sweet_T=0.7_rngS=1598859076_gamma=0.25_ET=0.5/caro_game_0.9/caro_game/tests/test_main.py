"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the game has ended with X winning
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations when game is over."""
    # Create a game and make moves to end it
    game = CaroGame(first_player=Player.X)
    
    # Play moves to create a win for X
    moves = [(7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), (6, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 15)
    
    # Test occupied cell move
    game.move(7, 7)  # Make a valid move first
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to the same cell
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    moves = [(7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), (6, 7)]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Play the 9th move that creates a horizontal win for X
    game.move(7, 8)  # This should result in a win for X
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify last move was the winning move
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game to completion
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(7, 4), (6, 4), (7, 5), (6, 5), (7, 6)]
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # Verify state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O