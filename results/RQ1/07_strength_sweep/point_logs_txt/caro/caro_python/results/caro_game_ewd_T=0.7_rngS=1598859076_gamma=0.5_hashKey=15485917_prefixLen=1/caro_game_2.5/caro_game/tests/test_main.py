"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X
    
    # Verify current player is not Player.X (since game is over)
    assert game.current_player() != Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validations."""
    game = run_demo()  # This ends with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game in progress
    game2 = CaroGame()
    
    # Attempt to move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)  # Assuming 15x15 board
    
    # Occupy a cell and try to move there
    game2.move(0, 0)  # First move is valid
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, 0)  # Cell is now occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the first 8 moves of the canonical sequence
    # These moves don't result in a win
    moves = [
        (7, 4), (8, 4),  # O places vertically to block
        (7, 3), (8, 3),  # O places vertically to block
        (7, 2), (8, 2),  # O places vertically to block
        (7, 1), (8, 1),  # O places vertically to block
    ]
    
    for row, col in moves:
        game.move(row, col)
        
        # Ensure game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        
    # Now make the ninth move that causes X to win horizontally
    game.move(7, 0)  # This should make X win
    
    # Verify X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the state
    game.move(7, 7)  # Player X moves
    game.move(8, 8)  # Player O moves
    
    # Verify board and state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O  # Since X went first and O moved
    
    # Reset the game
    game.reset()
    
    # Verify everything is reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    
    # Verify board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None


def test_game_over_error_after_win() -> None:
    """Test that GameOverError is properly raised after a win."""
    game = CaroGame()
    
    # Perform moves until X wins (following canonical sequence)
    game.move(7, 4)  # O move
    game.move(8, 4)  # X move
    game.move(7, 3)  # O move
    game.move(8, 3)  # X move
    game.move(7, 2)  # O move
    game.move(8, 2)  # X move
    game.move(7, 1)  # O move
    game.move(8, 1)  # X move
    game.move(7, 0)  # X wins here
    
    # Game should be in progress initially
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_error_on_occupied_cell() -> None:
    """Test that InvalidMoveError is properly raised when trying to occupy a cell."""
    game = CaroGame()
    
    # First move is valid
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Since X went first
    
    # Try to make second move to same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Game state should be unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_invalid_move_error_on_out_of_bounds() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to make a move that's too small
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move that's too large
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # 15 is out of bounds for a 15x15 board