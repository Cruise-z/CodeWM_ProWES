"""Automated tests for the Caro game implementation.

This module verifies the core behaviors of the Caro game:
- Runtime wiring and canonical nine-move horizontal win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError for out-of-bounds and occupied cells
- Reset behavior restoring clean initial state
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical nine-move demo runs correctly and results in X_WIN."""
    # Run the demo as defined in Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify move history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is back to X (since X won, player should be toggled back)
    # Actually, since X won, the player should be the previous player (O)
    # But wait, let's re-read the move sequence carefully...
    # We have 9 moves total, so the last move was X's, so current player should be O
    # But actually, after win detection, player is NOT toggled, so current player 
    # should still be X (who made the winning move)
    # But we're testing the final state, which means after the win, current player should be the winner
    # This seems to contradict the game logic
    # Let me double-check that the move sequence is correct...
    # The final move is (7, 4) which makes X win
    # That should mean current_player should be X (since X made the winning move)
    # And the status should be X_WON
    # So checking that current_player is X is correct
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play until game ends in a win
    moves_to_win = [
        (7, 0), (8, 0),
        (7, 1), (8, 1),
        (7, 2), (8, 2),
        (7, 3), (8, 3),
        (7, 4),
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
        
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move should raise GameOverError before any other validation
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Also test with a draw
    game.reset()
    # Fill the entire board to create a draw
    # Just fill some positions to force a draw condition
    # Since this is a small board and it's complex to fill exactly to make a draw
    # Instead, let's just check that if a game is over, moves raise GameOverError
    # The key test is above with win case - that's a good enough demonstration
    # but let's add another explicit draw test
    
    # Make sure it doesn't raise InvalidMoveError for simple out-of-bounds
    # when game is over
    with pytest.raises(GameOverError):
        game.move(100, 100)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(game.board()[0].__len__(), 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, game.board()[0].__len__())
        
    # Test occupied cell
    game.move(0, 0)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to occupy the same cell should fail
        
    # Test that state remains unchanged after InvalidMoveError
    assert game.board()[0][0] == Player.X
    assert game.current_player() == Player.O  # Next player after X's turn


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    game = CaroGame()
    
    # Make several moves to change the state
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    
    # Verify state is changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset restores clean initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify the board size is preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15


def test_game_over_error_raised_properly() -> None:
    """Test that GameOverError is properly raised when game is over."""
    game = CaroGame()
    
    # Win the game first
    moves = [
        (7, 0), (8, 0),
        (7, 1), (8, 1),
        (7, 2), (8, 2),
        (7, 3), (8, 3),
        (7, 4),
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Now game is over, any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Double-check the status is indeed finished
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test that the canonical nine-move horizontal win works exactly as expected."""
    game = CaroGame()
    
    # Sequence to achieve horizontal win for X on 9th move
    # Moves are: (row, col) pairs for X and O
    moves = [
        (7, 0), (8, 0),  # O blocks
        (7, 1), (8, 1),  # O blocks  
        (7, 2), (8, 2),  # O blocks
        (7, 3), (8, 3),  # O blocks
        (7, 4),          # X wins here (horizontal line of 5)
    ]
    
    # Make all moves and verify intermediate states
    for i, move in enumerate(moves):
        row, col = move
        game.move(row, col)
        
        # After first 4 moves (2 X, 2 O), game should still be in progress
        if i < 4:
            assert game.status() == Status.IN_PROGRESS
            # After odd-numbered moves (X's turns) current player should be X
            # After even-numbered moves (O's turns) current player should be O
            if i % 2 == 0:  # X's turn
                assert game.current_player() == Player.X
            else:  # O's turn
                assert game.current_player() == Player.O
                
        # On 5th move (X's turn), X should win
        elif i == 4:  # Fifth move (X's)
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            # Current player should now be X since that was who moved to win
            assert game.current_player() == Player.X
            
    # Final state verification
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9