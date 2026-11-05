"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    expected_win_position = (7, 9)  # Last move position
    assert board_state[expected_win_position[0]][expected_win_position[1]] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This results in X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test invalid move errors for out-of-bounds and occupied cells on IN_PROGRESS game."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell
    
    # Game state should remain unchanged after InvalidMoveError
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    

def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence leads to horizontal win on ninth move."""
    game = CaroGame()
    
    # Sequence for horizontal win (row 7, columns 5 through 9)
    moves = [
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X
        (6, 8),  # O
        (7, 9),  # X - wins here
    ]
    
    # Play the first 8 moves and assert no win
    for i, (row, col) in enumerate(moves[:-1]):  # First 8 moves
        game.move(row, col)
        # After 8 moves, should be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should have i+1 moves
        assert len(game.history()) == i + 1
        
    # Make the 9th move - X wins
    game.move(moves[8][0], moves[8][1])
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Check that the win position shows the correct player
    board_state = game.board()
    assert board_state[7][9] == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Make some moves to change the game state
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Verify state has changed
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 2
    assert original_game.current_player() == Player.O
    
    # Reset the game
    original_game.reset()
    
    # Verify state is back to initial conditions
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 0
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X  # First player restored
    
    # Verify board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None