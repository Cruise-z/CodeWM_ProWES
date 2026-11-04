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
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # First, make moves to reach a win condition
    # X wins horizontally at row 7
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    game.move(7, 4)  # O
    game.move(7, 8)  # X
    game.move(7, 3)  # O
    game.move(7, 9)  # X
    game.move(7, 2)  # O
    game.move(7, 10)  # X - this move wins
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds column


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Make a move to occupy a cell
    game.move(7, 7)  # X
    
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail because cell is occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves designed to make X win horizontally on the 9th move
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - This should complete a horizontal line of 5 stones
    ]
    
    # Make moves one by one and verify game state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Before the 9th move, game should still be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # After the 9th move, game should be won by X
        if i == 8:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves to change the state
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    
    # Verify that we have a non-empty history and a current player
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None