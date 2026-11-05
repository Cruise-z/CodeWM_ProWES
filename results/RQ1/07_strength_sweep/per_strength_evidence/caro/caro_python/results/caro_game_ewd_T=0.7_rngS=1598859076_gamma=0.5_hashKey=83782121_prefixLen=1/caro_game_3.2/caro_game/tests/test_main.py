"""Test cases for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the correct pattern
    board = final_game.board()
    # Check that X has five in a row horizontally at row 7
    for col in range(5):
        assert board[7][col] == Player.X
    # Check that O has five in a row horizontally at row 6
    for col in range(5):
        assert board[6][col] == Player.O
        
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (should not have changed due to win)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Start a game
    game = CaroGame()
    
    # Make moves to get to win condition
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
        
    # Verify game is over and status is X_WON
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Try to make an invalid move on a game that's over - should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 1)


def test_invalid_moves_during_progress():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    # Start a game
    game = CaroGame()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    # First make a valid move
    game.move(0, 0)
    # Then try to overwrite it
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    # Check that (0, 0) is now occupied by X
    board = game.board()
    assert board[0][0] == Player.X
    # Check that other cells are still empty
    assert board[1][1] is None
    
    
def test_canonical_nine_move_win():
    """Test the exact nine move sequence to achieve a horizontal win."""
    # Start a game
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Perform the exact sequence from the original implementation
    moves = [
        (7, 0),  # X - move 1
        (6, 0),  # O - move 2
        (7, 1),  # X - move 3
        (6, 1),  # O - move 4
        (7, 2),  # X - move 5
        (6, 2),  # O - move 6
        (7, 3),  # X - move 7
        (6, 3),  # O - move 8
        (7, 4),  # X - move 9
    ]
    
    # Verify game state throughout moves
    for i, (row, col) in enumerate(moves, 1):
        # Check current player
        if i % 2 == 1:  # Odd moves are X's
            assert game.current_player() == Player.X
        else:  # Even moves are O's
            assert game.current_player() == Player.O
            
        # Make the move
        game.move(row, col)
        
        # Check game state after each move
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i
        
        # Check move history
        last_move = game.history()[-1]
        assert last_move.row == row
        assert last_move.col == col
        assert last_move.player == (Player.X if i % 2 == 1 else Player.O)
        
    # Final check after ninth move - should have won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the winning pattern on board
    board = game.board()
    for col in range(5):
        assert board[7][col] == Player.X
    for col in range(5):
        assert board[6][col] == Player.O
        
    
def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Start a game
    game = CaroGame()
    
    # Perform some moves to change the state
    moves = [
        (0, 0),  # X 
        (0, 1),  # O
        (0, 2),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Next player should be O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should be back to first player
    assert game.winner() is None
    
    # Verify board is empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None
    
    # Verify we can play normally after reset
    game.move(7, 7)  # X at center
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Next player should be O
    assert game.winner() is None
    
    # Verify move history is correct
    move = game.history()[0]
    assert move.row == 7
    assert move.col == 7
    assert move.player == Player.X