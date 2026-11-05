"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
are functioning correctly according to the protocol requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0
    assert tank._speed == 5.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile._position == (0.0, 0.0)
    assert projectile._direction == 0.0
    assert projectile._speed == 10.0
    assert projectile._active is False


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert state._running is True
    assert state._score == 0


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank(position=(10.0, 10.0), direction=0.0)
    initial_pos = tank._position
    
    tank.move()
    
    # Since direction is 0 (right), x should increase by speed (5.0)
    expected_x = initial_pos[0] + 5.0
    expected_y = initial_pos[1]
    
    assert tank._position[0] == expected_x
    assert tank._position[1] == expected_y


def test_tank_firing():
    """Test that the Tank can fire correctly."""
    tank = Tank(position=(0.0, 0.0), direction=45.0)
    
    # First fire should return projectile parameters
    projectile_params = tank.fire()
    assert projectile_params is not None
    assert len(projectile_params) == 3
    assert projectile_params[0] == 0.0  # x position
    assert projectile_params[1] == 0.0  # y position
    assert projectile_params[2] == 45.0  # direction
    
    # Second fire should be on cooldown and return None
    projectile_params = tank.fire()
    assert projectile_params is None


def test_projectile_activation_and_movement():
    """Test that the Projectile can be activated and moved."""
    projectile = Projectile()
    
    # Initially inactive
    assert projectile.is_active() is False
    
    # Activate projectile
    projectile.activate((10.0, 10.0), 90.0)
    assert projectile.is_active() is True
    
    # Get initial position
    initial_pos = projectile.get_position()
    
    # Move projectile
    projectile.move()
    
    # Should have moved right (90 degrees)
    expected_x = initial_pos[0] + 10.0  # speed = 10.0
    expected_y = initial_pos[1]  # no change in y
    
    assert projectile.get_position()[0] == expected_x
    assert projectile.get_position()[1] == expected_y


def test_collision_detection():
    """Test that collision detection works correctly."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(10.0, 0.0))  # 10 units away
    
    collision = Collision()
    
    # No collision since distance is 10 units, threshold is 225 (15^2)
    result = collision.detect(tank, projectile)
    assert result is None
    
    # Place projectile closer to trigger collision
    projectile = Projectile(position=(14.0, 0.0))  # 14 units away
    result = collision.detect(tank, projectile)
    assert result is not None
    assert result[0] == 14.0
    assert result[1] == 0.0


def test_game_state_updates():
    """Test that the game state can be updated."""
    state = State()
    
    # Initial state
    assert state.is_running() is True
    assert state.get_score() == 0
    
    # Update state
    state.update()
    
    # State should still be running after update
    assert state.is_running() is True
    
    # Add some score
    state.add_score(100)
    assert state.get_score() == 100
    
    # Set running to False
    state.set_running(False)
    assert state.is_running() is False


def test_game_integration():
    """Test integration of core components in the Game class."""
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify initial state
    assert game._state.is_running() is True
    assert game._state.get_score() == 0