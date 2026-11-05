"""Automated tests for the Caro game implementation, verifying runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical nine-move demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This results in a won game
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS games."""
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
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence leads to a X win on the ninth move."""
    game = CaroGame()
    
    # Execute the first 8 moves without winning
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Verify no win yet
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should result in a win
    game.move(7, 4)  # X plays at the 5th position in the row -> X wins
    
    # Verify win status
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.O)
    
    # Play some moves until the game is in progress
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Verify state before reset
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O
    assert len(original_game.history()) == 2
    assert original_game.winner() is None
    
    # Reset the game
    original_game.reset()
    
    # Verify state after reset
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O
    assert len(original_game.history()) == 0
    assert original_game.winner() is None
    
    # Verify the board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None