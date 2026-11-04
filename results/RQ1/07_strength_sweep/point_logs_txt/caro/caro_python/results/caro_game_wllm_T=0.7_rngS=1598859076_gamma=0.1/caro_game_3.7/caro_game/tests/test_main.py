"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify board reflects the final state
    board_state = game.board()
    assert board_state[0][4] == Player.X  # Last move
    assert board_state[0][3] == Player.O  # Previous move
    assert board_state[0][2] == Player.X  # Previous move
    assert board_state[0][1] == Player.O  # Previous move
    assert board_state[0][0] == Player.X  # First move


def test_validation_precedence():
    """Test that validation precedence is correctly enforced: GameOverError before other checks."""
    game = run_demo()  # This should end in X_WON after 9 moves
    
    # Attempting to make another move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Creating a new game and making an invalid move should raise InvalidMoveError
    new_game = CaroGame()
    
    # Move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    # Move on occupied cell should raise InvalidMoveError
    new_game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Invalid: already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win for X on the ninth move."""
    game = CaroGame()
    
    # The sequence that leads to horizontal win for X
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - Wins!
    ]
    
    # Apply moves one by one and verify state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress until the 9th move
        if i < 8:  # Before the 9th move
            assert game.status() == Status.IN_PROGRESS
        else:  # After the 9th move
            assert game.status() == Status.X_WON
            # Verify the actual winning move was recorded
            assert game.history()[-1].row == 0
            assert game.history()[-1].col == 4
            assert game.history()[-1].player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Play some moves to change the state
    original_game.move(0, 0)  # X
    original_game.move(1, 0)  # O
    
    # Reset the game
    original_game.reset()
    
    # Check that board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(original_game.history()) == 0
    
    # Check that status is reset to IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Check that winner is reset to None
    assert original_game.winner() is None
    
    # Check that current player is reset to first player
    assert original_game.current_player() == Player.X
    
    # Verify we can make another move after reset
    original_game.move(0, 1)  # X
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.history()[0].player == Player.X
    assert original_game.history()[0].row == 0
    assert original_game.history()[0].col == 1


def test_error_handling_invariants():
    """Test that error handling behaves consistently under various conditions."""
    game = CaroGame()
    
    # Test GameOverError is raised appropriately after game ends
    # First, get to a terminal state by running the demo
    run_demo()
    
    # Now create a fresh game and simulate a win condition by running 9 moves manually
    test_game = CaroGame()
    
    # Play first 8 moves to avoid win
    moves_to_not_win = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
    ]
    
    for row, col in moves_to_not_win:
        test_game.move(row, col)
    
    # At this point, game should be in IN_PROGRESS
    assert test_game.status() == Status.IN_PROGRESS
    
    # Continue with one more move to trigger the win
    test_game.move(0, 4)  # X
    assert test_game.status() == Status.X_WON
    
    # Any further move should now raise GameOverError
    with pytest.raises(GameOverError):
        test_game.move(0, 5)
    
    # Test InvalidMoveError for out-of-bounds
    another_game = CaroGame()
    
    # Invalid row (too high)
    with pytest.raises(InvalidMoveError):
        another_game.move(15, 0) 
    
    # Invalid row (negative)
    with pytest.raises(InvalidMoveError):
        another_game.move(-1, 0) 
    
    # Invalid column (too high)
    with pytest.raises(InvalidMoveError):
        another_game.move(0, 15) 
    
    # Invalid column (negative)
    with pytest.raises(InvalidMoveError):
        another_game.move(0, -1) 
    
    # Invalid: move on occupied square (while game is still in progress)
    another_game.move(0, 0)  # Valid
    with pytest.raises(InvalidMoveError): 
        another_game.move(0, 0)  # Invalid: already taken

    # Invalid: move on occupied square (even after game has finished)
    another_game.reset()
    another_game.move(0, 0)  # X
    another_game.move(1, 0)  # O
    another_game.move(0, 1)  # X  
    another_game.move(1, 1)  # O
    another_game.move(0, 2)  # X
    another_game.move(1, 2)  # O
    another_game.move(0, 3)  # X
    another_game.move(1, 3)  # O
    another_game.move(0, 4)  # X
    assert another_game.status() == Status.X_WON
    
    with pytest.raises(GameOverError):  # Should raise GameOverError since game is done
        another_game.move(0, 5)