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
        else:  # After 9th move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Final board state should show the win
    board_state = game.board()
    
    # Verify the winning line is complete
    for col in range(5):  # Columns 0 to 4
        assert board_state[0][col] == Player.X
    
    # Verify the rest of the positions are correct
    assert board_state[1][0] == Player.O
    assert board_state[1][1] == Player.O
    assert board_state[1][2] == Player.O
    assert board_state[1][3] == Player.O


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = run_demo()  # Get a game in terminal state
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that status is reset to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is reset to None
    assert game.winner() is None
    
    # Check that current player is reset to first player (X)
    assert game.current_player() == Player.X
    
    # Check that board size is preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15