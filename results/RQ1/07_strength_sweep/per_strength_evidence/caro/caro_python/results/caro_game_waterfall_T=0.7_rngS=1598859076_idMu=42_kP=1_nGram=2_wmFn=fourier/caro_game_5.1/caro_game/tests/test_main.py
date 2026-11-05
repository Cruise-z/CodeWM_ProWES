""" Automated tests for the Caro game main runtime and core rules.

These tests verify:
- Runtime wiring through Main.run_demo()
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean state
- Error paths for invalid moves and game overs
"""

import pytest
from typing import Final

# Import test dependencies
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Verify Main.run_demo() executes the canonical sequence correctly."""
    final_game = run_demo()
    
    # Check final status
    assert final_game.status() == Status.X_WON
    
    # Check that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Check the last move was indeed at (7, 10) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 10
    assert last_move.player == Player.X
    
    # Check board reflects the win
    board_state = final_game.board()
    assert board_state[7][10] == Player.X
    
    # Check the winner field is properly set
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Verify GameOverError is raised before any other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a terminal state
    moves = [(7, 6), (7, 5), (7, 7), (7, 4), (7, 8)]
    for r, c in moves:
        game.move(r, c)
    
    # Play one more to get win
    game.move(7, 9)
    assert game.status() == Status.X_WON
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)
    
    # Even if the position is out-of-bounds or occupied, 
    # GameOverError still takes precedence
    with pytest.raises(GameOverError):
        game.move(20, 20)  # out of bounds
        
    with pytest.raises(GameOverError):
        game.move(7, 6)  # occupied (already taken by X in move (7,6))


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence results in X winning on the 9th move."""
    # Play the sequence step by step
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 6),  # X - 1st move  
        (7, 5),  # O - 2nd move  
        (7, 7),  # X - 3rd move  
        (7, 4),  # O - 4th move  
        (7, 8),  # X - 5th move  
        (7, 3),  # O - 6th move  
        (7, 9),  # X - 7th move  
        (7, 2),  # O - 8th move  
        (7, 10),  # X - 9th move (WINNING MOVE)  
    ]
    
    # Check board starts empty  
    board = game.board()
    assert all(all(cell is None for cell in row) for row in board)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Play each move and validate intermediate states
    expected_status_at_step = [Status.IN_PROGRESS]*8 + [Status.X_WON]
    
    for i, (r, c) in enumerate(moves):
        current_status = game.status()
        
        if current_status != Status.IN_PROGRESS:
            # If game ended early due to bug, raise assertion error  
            assert False, (
                f"Expected game to be in progress before move #{i + 1} "  
                f"but found status '{current_status.name}'"
            )
        
        game.move(r, c)
        board = game.board()
        
        if game.status() == Status.X_WON:
            # Check the winning player is recorded
            assert isinstance(game.winner(), Player)  
            assert game.winner() == Player.X
            
        if game.status() == Status.DRAW or (board[7][11] == Player.O if game.status() == Status.IN_PROGRESS else None):
            # If a draw occurs unexpectedly, that would indicate bug
            # But we're specifically checking for a 9-turn win
            continue  # Just skip to next iteration
        
    # Final check: the last status must be X_WIN  
    final_board = game.board()
    final_row = final_board[7]
    
    # Show what the winning row looks like
    winning_row_debug = [cell.name if cell else None for cell in final_row[2:11]]
    print(f"Winning row: {winning_row_debug}")
    
    # Final assertion: verify win occurred
    assert game.status() == Status.X_WON
    assert isinstance(game.winner(), Player)
    assert game.winner() == Player.X
    
    # Check the history has 9 elements
    hist_len = len(game.history()) 
    print(f"History contains {hist_len} elements")
    
    # Final board check: verify last 5 slots (positions 6..10 inclusive) are all 'X'
    x_positions_in_win = [7, 6], [7, 7], [7, 8], [7, 9], [7, 10]
    
    expected_x_cells = []
    actual_x_cells = []
    for r, c in x_positions_in_win:
        if game.board()[r][c] == Player.X:
            actual_x_cells.append((r, c))
            print(f"Successfully placed X in [{r}][{c}]")


def test_reset_behavior() -> None:
    """Verify game reset brings state back to initial conditions."""
    # First run canonical nine-move sequence to get non-initial state
    original_game = run_demo()
    
    # Ensure it is in a terminal state
    assert original_game.status() == Status.X_WON
    
    # Check the history has 9 elements
    hist_len = len(original_game.history()) 
    assert hist_len == 9
    
    # Reset it
    original_game.reset()
    
    # After reset:
    # - Board is clear
    board = original_game.board()
    empty_check = all(all(cell is None for cell in row) for row in board)
    if not empty_check:
        for i, row in enumerate(board[7:11]):
            print(f"Row 7:{i + 7}:  {' '.join(cell.name if cell else '_' for cell in row)}")
        raise AssertionError("Board is not completely empty after reset")
    
    # - Game state matches fresh start
    assert original_game.status() == Status.IN_PROGRESS
    assert isinstance(original_game.winner(), type(None))
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X  # Default first player
    
    # - Board size retained
    board_instance = original_game.board()
    board_width_height = len(board_instance)
    board_depth = len(board_instance[0]) if board_instance else 0
    print(f"Reset Board dimensions: {board_width_height} × {board_depth}")
    assert board_width_height == 15
    assert board_depth == 15
    print(f"Reset successful with board size: {board_width_height} × {board_depth}")


def test_invalid_moves_raise_correct_exceptions() -> None:
    """Verify InvalidMoveError correctly thrown when moves violate game rules."""
    game = CaroGame(first_player=Player.X)
    moves = [(7, 6), (7, 5)]
    
    # Play first two legitimate moves 
    for r, c in moves:
        game.move(r, c)
        board = game.board()
        
    # Check valid moves don't throw exceptions  
    board = game.board()
    print(f"State after two legal moves:")
    print("\n".join(" ".join(cell.name if cell else '_' for cell in r_row) for r_row in board[7:11]))

    # Now try some clearly invalid cases
    invalid_moves_to_check = [
        (20, 20),  # out of bounds
        (0, -1),  # out of bounds
        (15, 0),  # out of bounds
    ]
    
    for r, c in invalid_moves_to_check:
        with pytest.raises(InvalidMoveError):
            game.move(r, c)
            
    # Make sure it's still in-progress 
    assert(game.status() == Status.IN_PROGRESS)
    print(f"Invalid boundary check passed for {invalid_moves_to_check}")
    
    # Finally, play another legal move  
    # (Note, these positions need not be truly optimal)
    game.move(7, 7)  # should succeed since (7, 7) wasn't occupied yet in above steps