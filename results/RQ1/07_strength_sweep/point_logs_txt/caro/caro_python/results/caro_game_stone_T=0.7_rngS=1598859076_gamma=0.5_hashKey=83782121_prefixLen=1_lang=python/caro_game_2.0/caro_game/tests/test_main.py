"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify current player is still X (since game is over)
    assert game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempt to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game and make a few moves
    new_game = CaroGame()
    new_game.move(0, 0)  # Valid move
    new_game.move(1, 1)  # Valid move
    
    # Try to make an invalid move (out of bounds) - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    # Try to make an invalid move (occupied) - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # These moves form a horizontal line of 5 X's starting at (7, 0)
    # The sequence should not result in a win until the 9th move
    moves = [
        (7, 0),  # X's first move
        (7, 1),  # O's first move
        (7, 2),  # X's second move
        (7, 3),  # O's second move
        (7, 4),  # X's third move
        (7, 5),  # O's third move
        (7, 6),  # X's fourth move
        (7, 7),  # O's fourth move
        (7, 8),  # X's fifth move - completes horizontal line of 5
    ]
    
    # Play moves 1-8, should not win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Game should be in progress after move {i+1}"
    
    # Final move should result in win for X
    game.move(7, 8)  # Last move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    # Run canonical sequence first
    game = run_demo()
    
    # Verify game is in finished state
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is first player (X)
    assert game.current_player() == Player.X
    
    # Verify game is ready for new moves
    game.move(0, 0)  # Should succeed
    assert game.status() == Status.IN_PROGRESS
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 0
    assert game.history()[0].col == 0


def test_game_over_error_raised_after_win() -> None:
    """Test that GameOverError is properly raised after a win occurs."""
    # Create game and play to win condition
    game = CaroGame()
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_error_on_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to make a move outside the board - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board


def test_invalid_move_error_on_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Make first move
    game.move(0, 0)  # Valid move
    
    # Try to make a move on the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
        
    # Try to make a move on adjacent cell - should succeed
    game.move(0, 1)  # Valid move
    assert game.status() == Status.IN_PROGRESS


def test_board_state_unchanged_after_invalid_move() -> None:
    """Test that board state remains unchanged after invalid move attempts."""
    game = CaroGame()
    
    # Store initial board state
    initial_board = game.board()
    
    # Try to make an invalid move
    try:
        game.move(-1, 0)
    except InvalidMoveError:
        pass  # Expected
    
    # Board should remain unchanged
    assert game.board() == initial_board
    
    # Try another invalid move
    try:
        game.move(0, 0)  # Occupied
    except InvalidMoveError:
        pass  # Expected
    
    # Board should still remain unchanged
    assert game.board() == initial_board