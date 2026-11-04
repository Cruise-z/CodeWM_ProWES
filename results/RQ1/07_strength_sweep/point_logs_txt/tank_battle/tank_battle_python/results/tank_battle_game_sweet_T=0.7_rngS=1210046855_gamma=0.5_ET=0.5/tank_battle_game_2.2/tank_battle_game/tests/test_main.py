"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
"""

import sys
from unittest.mock import patch

# Import the modules that are part of the protocol
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_single_collision_detection():
    """Test one small core rule: collision detection returns a boolean."""
    # Create a collision detector
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_run_method_calls_expected_functions():
    """Test that the game run method calls the expected component methods."""
    # Create a game instance
    game = Game()
    
    # Mock the component methods to track if they are called
    with patch.object(game._tank, 'move') as mock_tank_move, \
         patch.object(game._tank, 'fire') as mock_tank_fire, \
         patch.object(game._projectile, 'move') as mock_projectile_move, \
         patch.object(game._projectile, 'interact') as mock_projectile_interact, \
         patch.object(game._collision, 'detect') as mock_collision_detect, \
         patch.object(game._state, 'update') as mock_state_update:
        
        # Call the run method
        game.run()
        
        # Verify that all expected methods were called
        mock_tank_move.assert_called_once()
        mock_tank_fire.assert_called_once()
        mock_projectile_move.assert_called_once()
        mock_projectile_interact.assert_called_once()
        mock_collision_detect.assert_called_once()
        mock_state_update.assert_called_once()


def test_game_state_updates_score():
    """Test that the game state properly updates the score."""
    # Create a state instance
    state = State()
    
    # Get initial score
    initial_score = state._score
    
    # Call update method
    state.update()
    
    # Verify that the score was incremented
    assert state._score == initial_score + 10