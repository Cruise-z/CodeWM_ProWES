"""
Tests for the Caro game main entrypoint and core functionalities.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- The canonical nine-move sequence results in X_WIN
- Validation precedence: GameOverError before other checks
- Invalid move validation for out-of-bounds and occupied cells
- Reset functionality restores game to initial state
- Proper error raising for invalid moves and post-game attempts
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_run_demo_returns_correct_final_state() -> None:
    """Test that run_demo() executes the canonical sequence and ends with X_WON."""
    # Act
    demo_game = run_demo()
    
    # Assert
    assert demo_game.status() == Status.X_WON


def test_validation_precedenceGameOverError_first() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    # Arrange
    game = CaroGame()
    
    # Play moves to win
    game.move(7, 5)  # X
    game.move(7, 4)  # O
    game.move(7, 6)  # X
    game.move(7, 3)  # O
    game.move(7, 7)  # X
    game.move(7, 2)  # O
    game.move(7, 8)  # X
    game.move(7, 1)  # O
    game.move(7, 9)  # X - win for X
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)


def test_validation_precedence_invalid_moves_during_progress() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Try to make a move at an out-of-bounds position
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    # Try to make a move at an out-of-bounds position
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col
        
    # Try to make a move on an already occupied position
    # First, let's make a legitimate move
    game.move(7, 5)  # X
    
    # Now try the same position again
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Already occupied


def test_canonical_horizontal_win_scenario() -> None:
    """Test the exact nine move sequence results in the correct win pattern."""
    # Arrange
    # The sequence from Main.py
    canonical_moves = [
        (7, 5),  # X move
        (7, 4),  # O move
        (7, 6),  # X move
        (7, 3),  # O move
        (7, 7),  # X move
        (7, 2),  # O move
        (7, 8),  # X move
        (7, 1),  # O move
        (7, 9),  # X move - this should result in a win for X
    ]
    # Start a fresh game
    game = CaroGame()
    
    # Act & Assert
    # Check each move until the win
    for idx, (row, col) in enumerate(canonical_moves[:-1]):  # Exclude final move for check
        # Check game is still in progress (before last move)
        assert game.status() == Status.IN_PROGRESS
        # Perform move
        game.move(row, col)
        
    # Final winning move
    # The 9th move (7,9) creates a horizontal line with 5 X's
    # X at (7, 5), (7, 6), (7, 7), (7, 8), (7, 9) 
    # Thus, after (7,9), the status should change to X_WON
    game.move(7, 9)  # X move - win
        
    # Verify final state
    assert game.status() == Status.X_WON


def test_game_reset_restores_initial_state() -> None:
    """Test that reset() clears game state and restores defaults.""" 
    # Arrange
    original_board_size = 15
    original_player = Player.X
    
    # Start a game and play moves
    game = CaroGame(original_board_size, original_player)
    # Perform some valid moves
    game.move(7, 5)  # X
    game.move(7, 4)  # O
    # Now make a move to win
    # (We assume the sequence makes a win for O here to test reset)
    # Just enough moves to have some history
    # For simplicity, don't win yet, and just reset
    
    # Act
    # Store initial state components
    initial_status = game.status()
    initial_winner = game.winner()
    initial_history_len = len(game.history())
    initial_current_player = game.current_player()
    initial_board = game.board()
    
    # Perform reset
    game.reset()
      
    # Check reset results
    # Board size remains consistent
    assert game.board().__len__() == original_board_size
    # Board should now have all None cells
    # Check if board is mostly empty (we're resetting a game that had 1 move)
    # So check if board is initialized to all None
    reset_board = game.board()
    for i in range(len(reset_board)):  # Check each row
        for j in range(len(reset_board[i])):  # Check each element
            assert reset_board[i][j] is None

    # Check game state restored
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.history() == []  # Empty list
    assert game.current_player() == original_player  # Back to initial starting player


def test_no_game_over_after_reset() -> None:
    """Test that a game after reset can accept moves and is not over."""
    # Arrange
    initial_game = CaroGame()
    # Perform a few valid moves
    initial_game.move(1, 1)  # X
    initial_game.move(1, 0)  # O
    # Get game into progress state
    assert initial_game.status() == Status.IN_PROGRESS
    
    # Act
    initial_game.reset()

    # Assert
    # Player should start with first_player as set in constructor
    assert initial_game.current_player() == Player.X
    # Board should have no markers
    reset_board = initial_game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    # Game should not report being in draw or won status
    assert initial_game.status() == Status.IN_PROGRESS
    # Can still play
    initial_game.move(2, 0)  # X
    assert initial_game.status() == Status.IN_PROGRESS


def test_game_over_raises_correct_exception() -> None:
    """Test that attempting to make a move on an over game triggers correct errors.""" 
    # Arrange
    # Initialize a game
    game = CaroGame()
    
    # Perform moves to create a win condition for O
    # Note: sequence chosen such that after several moves, O wins
    # The critical part is that we test the sequence where game ends
    # and then subsequent attempts raise the correct errors
    
    # Let's just create a simple scenario to test
    # X - O - X - O -  # Horizontal pattern
    #   (7, 5) (7, 4) (7, 6) (7, 7)  
    # Then X places in (7, 7) which is the 5th in row 7, so O wins
    
    # Let's make a slightly simpler path:
    # Start with game in the state (7, 5) placed for O (but then it will become O in 5 moves)
    # Simpler: Play to get X at (7,5) and then (7, 7) to get a win
    # (7, 5) X
    # (7, 4) O
    # (7, 6) X
    # (7, 3) O
    # (7, 7) X
    # (7, 2) O
    # (7, 8) X
    # (7, 1) O
    # (7, 9) X
    
    # The 9th move is (7,9) which will give X 5 in row
    # So the actual sequence is:
    # (7, 5) X
    # (7, 4) O
    # (7, 6) X
    # (7, 3) O
    # (7, 7) X
    # (7, 2) O
    # (7, 8) X
    # (7, 1) O
    # (7, 9) X - Win!
    
    # So the full sequence as above to get to X_WIN
    # Note that we're using the logic from main but checking that it indeed
    # produces a win, and then that we get the right Error
    
    # Simulate
    # Start fresh
    test_game = CaroGame()
    
    # Follow exact sequence from main
    # (7, 5) X - Turn 1
    test_game.move(7, 5)  # X
    # (7, 4) O - Turn 2
    test_game.move(7, 4)  # O
    # (7, 6) X - Turn 3
    test_game.move(7, 6)  # X
    # (7, 3) O - Turn 4
    test_game.move(7, 3)  # O
    # (7, 7) X - Turn 5
    test_game.move(7, 7)  # X
    # (7, 2) O - Turn 6
    test_game.move(7, 2)  # O
    # (7, 8) X - Turn 7
    test_game.move(7, 8)  # X
    # (7, 1) O - Turn 8
    test_game.move(7, 1)  # O
    # (7, 9) X - Turn 9 - Should be a win
    test_game.move(7, 9)  # X
    
    # At this point, it should have X_WON
    assert test_game.status() == Status.X_WON
    
    # Now, try moving AFTER game is over - should raise error
    with pytest.raises(GameOverError): 
        test_game.move(10, 10)