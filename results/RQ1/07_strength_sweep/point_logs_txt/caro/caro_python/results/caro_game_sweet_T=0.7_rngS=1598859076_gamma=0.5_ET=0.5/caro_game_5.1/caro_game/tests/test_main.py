"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has the expected history
    expected_history_length = 9
    assert len(final_game.history()) == expected_history_length
    
    # Verify the winner is X
    assert final_game.winner() == Player.X
    
    # Verify the board reflects the final state
    board = final_game.board()
    assert board[7][8] == Player.X  # Last move
    assert board[7][0] == Player.X  # First move
    assert board[7][4] == Player.X  # Middle move


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game that ends in a win
    game = CaroGame()
    
    # Make moves to create a win
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress initially
    assert game.status() == Status.IN_PROGRESS
    
    # Now place the winning move
    game.move(7, 5)  # This makes X win
    assert game.status() == Status.X_WON
    
    # After game over, any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row for 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col for 15x15 board
    
    # Test occupied cell move
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame()
    
    # Make first 8 moves, should not result in win
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7)]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win yet, still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the 9th move, should result in win
    game.move(7, 8)  # This makes X win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start fresh game
    original_game = CaroGame()
    
    # Make some moves
    moves = [(7, 0), (7, 1), (7, 2)]  # Three moves
    for row, col in moves:
        original_game.move(row, col)
    
    # Verify state has changed
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 3
    assert original_game.current_player() == Player.O  # O's turn since X started
    
    # Reset the game
    original_game.reset()
    
    # Verify state is back to initial
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 0
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X  # First player restored
    
    # Verify board is empty
    board = original_game.board()
    assert all(all(cell is None for cell in row) for row in board)
    
    # Verify we can make moves again
    original_game.move(0, 0)
    assert original_game.status() == Status.IN_PROGRESS