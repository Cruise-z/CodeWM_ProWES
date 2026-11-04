"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    # Check that the winning sequence is present
    expected_x_positions = [(7, 2), (7, 3), (7, 4), (7, 5), (7, 6)]
    for row, col in expected_x_positions:
        assert board_state[row][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and finish it
    game = CaroGame()
    moves_to_win = [
        (7, 6), (7, 7), (7, 5), (7, 8), (7, 4),
        (7, 9), (7, 3), (7, 10), (7, 2)  # X wins here
    ]
    
    # Play the moves until win
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Trying to make another move on invalid position should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(-1, 0)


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
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence that results in a horizontal win."""
    # Setup the game
    game = CaroGame()
    
    # Execute the exact moves from the demo
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins here
    ]
    
    # Play the moves and verify intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that the game is still in progress for first 8 moves
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # The ninth move should result in a win
            assert game.status() == Status.X_WON
            
            # Check that the winner is X
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    # Setup and play a game
    game = CaroGame()
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8), (7, 4),
        (7, 9), (7, 3), (7, 10), (7, 2)  # X wins here
    ]
    
    # Play the moves until win
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game has ended
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify that a new move can be made
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.history()[0].player == Player.X