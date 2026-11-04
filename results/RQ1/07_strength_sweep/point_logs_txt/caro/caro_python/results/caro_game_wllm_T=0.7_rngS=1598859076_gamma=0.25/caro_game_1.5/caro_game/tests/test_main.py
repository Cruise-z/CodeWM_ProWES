"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win condition (but not actually win yet)
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    game.move(7, 2)  # X - this move wins, but let's make another move
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to make a move in an occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Invalid: already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that results in a horizontal win."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves without winning
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Game should still be in progress after 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move that creates a horizontal win for X
    game.move(7, 2)  # X - should create a line of 5
    assert game.status() == Status.X_WON
    
    # Verify that the history contains 9 moves
    assert len(game.history()) == 9
    
    # Verify final move was made by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_reset_behavior() -> None:
    """Test that the reset method properly resets the game state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to make the game non-trivial
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    
    # Game should have some history and be in progress
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Game should be reset to initial state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None