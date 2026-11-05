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
    """Test that the game can be instantiated and run without errors."""
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """Test the core collision detection rule with a simple scenario."""
    # Create collision detector
    collision = Collision()
    
    # Define test positions
    tank_pos = (0.0, 0.0)
    projectile_pos = (0.5, 0.0)
    targets = [(2.0, 2.0), (1.0, 1.0)]
    
    # Test collision with tank (should collide)
    result = collision.detect(tank_pos, projectile_pos, targets)
    assert result is True
    
    # Test collision with target (should collide)
    projectile_pos = (1.5, 1.5)
    result = collision.detect(tank_pos, projectile_pos, targets)
    assert result is True
    
    # Test no collision (should not collide)
    projectile_pos = (5.0, 5.0)
    result = collision.detect(tank_pos, projectile_pos, targets)
    assert result is False


def test_core_rule_state_update():
    """Test the core state update rule."""
    # Create state manager
    state = State()
    
    # Check initial state
    assert state._game_data["score"] == 0
    assert state._game_data["health"] == 100
    assert state._game_data["round_number"] == 1
    assert state._game_data["game_over"] is False
    
    # Update state
    state.update()
    
    # Check updated state
    assert state._game_data["score"] == 10
    assert state._game_data["round_number"] == 2
    assert state._game_data["game_over"] is False


def test_game_run_method():
    """Test that the game run method executes without error."""
    # Create a game instance
    game = Game()
    
    # Mock the component methods to avoid actual printing
    with patch.object(game._tank, 'move') as mock_tank_move, \
         patch.object(game._tank, 'fire') as mock_tank_fire, \
         patch.object(game._projectile, 'move') as mock_projectile_move, \
         patch.object(game._projectile, 'interact') as mock_projectile_interact, \
         patch.object(game._collision, 'detect') as mock_collision_detect, \
         patch.object(game._state, 'update') as mock_state_update:
        
        # Call run method
        game.run()
        
        # Verify all methods were called
        mock_tank_move.assert_called_once()
        mock_tank_fire.assert_called_once()
        mock_projectile_move.assert_called_once()
        mock_projectile_interact.assert_called_once()
        mock_collision_detect.assert_called_once()
        mock_state_update.assert_called_once()