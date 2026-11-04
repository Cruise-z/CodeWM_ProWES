"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
from unittest.mock import patch

# Import the modules that should be included in the test
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Mock the methods to avoid actual printing during test
    with patch.object(game._tank, 'move') as mock_tank_move, \
         patch.object(game._tank, 'fire') as mock_tank_fire, \
         patch.object(game._projectile, 'move') as mock_projectile_move, \
         patch.object(game._projectile, 'interact') as mock_projectile_interact, \
         patch.object(game._collision, 'detect') as mock_collision_detect, \
         patch.object(game._state, 'update') as mock_state_update:
        
        # Run the game
        game.run()
        
        # Verify that all expected methods were called
        mock_tank_move.assert_called_once()
        mock_tank_fire.assert_called_once()
        mock_projectile_move.assert_called_once()
        mock_projectile_interact.assert_called_once()
        mock_collision_detect.assert_called_once()
        mock_state_update.assert_called_once()


def test_core_rule_basic_functionality():
    """
    Test one small core rule functionality.
    
    This test verifies that the core game state update rule works correctly.
    """
    # Create a state instance
    state = State()
    
    # Verify initial state
    assert state.get_score() == 0
    assert state.is_game_over() is False
    assert state.get_round_number() == 1
    
    # Update the state
    result = state.update()
    
    # Verify that state was updated successfully
    assert result is True
    assert state.get_score() == 10
    
    # Advance to next round
    state.next_round()
    
    # Verify round advancement
    assert state.get_round_number() == 2
    
    # Set game over and verify
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Try to update when game is over
    result = state.update()
    assert result is False