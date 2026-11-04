"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from unittest.mock import Mock, patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Verify that all required components are initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_calls_expected_functions():
    """Test that the run method calls expected functions in the correct order."""
    game = Game()
    
    # Mock the methods to track calls
    with patch.object(game._tank, 'move') as mock_tank_move, \
         patch.object(game._tank, 'fire') as mock_tank_fire, \
         patch.object(game._projectile, 'move') as mock_projectile_move, \
         patch.object(game._projectile, 'interact') as mock_projectile_interact, \
         patch.object(game._collision, 'detect') as mock_collision_detect, \
         patch.object(game._state, 'update') as mock_state_update, \
         patch.object(game._state, 'is_running', return_value=False):
        
        # Call run method
        game.run()
        
        # Verify that all expected methods were called
        mock_tank_move.assert_called_once()
        mock_tank_fire.assert_called_once()
        mock_projectile_move.assert_called_once()
        mock_projectile_interact.assert_called_once()
        mock_collision_detect.assert_called_once()
        mock_state_update.assert_called_once()


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Store initial position
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move()
    
    # Verify position changed (since direction is 0, should move right)
    new_pos = tank.get_position()
    assert new_pos[0] > initial_pos[0]  # X coordinate should increase
    assert new_pos[1] == initial_pos[1]  # Y coordinate should remain same


def test_projectile_activation_and_movement():
    """Test projectile activation and movement."""
    projectile = Projectile()
    
    # Initially projectile should be inactive
    assert not projectile.is_active()
    
    # Activate projectile
    projectile.activate((10.0, 10.0), 90.0)  # Facing right
    
    # Verify it's now active
    assert projectile.is_active()
    
    # Store initial position
    initial_pos = projectile.get_position()
    
    # Move projectile
    projectile.move()
    
    # Verify position changed (should move right)
    new_pos = projectile.get_position()
    assert new_pos[0] > initial_pos[0]  # X coordinate should increase
    assert new_pos[1] == initial_pos[1]  # Y coordinate should remain same


def test_collision_detection():
    """Test basic collision detection between tank and projectile."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(20.0, 0.0))  # 20 units away
    
    collision_detector = Collision()
    
    # Should not collide since distance is exactly 20 units (sum of radii 25)
    result = collision_detector.detect(tank, projectile)
    assert not result
    
    # Move projectile closer to trigger collision
    projectile.activate((24.0, 0.0), 0.0)  # Within collision range
    
    # Now should collide
    result = collision_detector.detect(tank, projectile)
    assert result


def test_game_state_management():
    """Test basic game state management."""
    state = State()
    
    # Verify initial state
    assert state.is_running()
    assert state.get_score() == 0
    assert state.get_tank_health() == 100
    assert state.get_projectiles_fired() == 0
    
    # Modify state
    state.set_running(False)
    state.add_score(100)
    state.reduce_tank_health(20)
    state.increment_projectiles_fired()
    
    # Verify changes
    assert not state.is_running()
    assert state.get_score() == 100
    assert state.get_tank_health() == 80
    assert state.get_projectiles_fired() == 1