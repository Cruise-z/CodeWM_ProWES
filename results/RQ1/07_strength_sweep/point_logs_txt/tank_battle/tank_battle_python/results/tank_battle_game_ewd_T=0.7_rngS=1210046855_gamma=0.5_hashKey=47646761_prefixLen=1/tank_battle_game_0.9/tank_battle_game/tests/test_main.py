"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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


def test_game_components_exist():
    """Test that all required components are properly initialized in the Game class."""
    game = Game()
    
    # Verify that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Store initial position
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move()
    
    # Position should have changed
    new_pos = tank.get_position()
    assert new_pos != initial_pos
    
    # Verify movement is in the correct direction (right along x-axis)
    assert new_pos[1] == initial_pos[1]  # y-coordinate unchanged
    assert new_pos[0] > initial_pos[0]   # x-coordinate increased


def test_tank_firing():
    """Test basic tank firing functionality."""
    tank = Tank(position=(10.0, 10.0), direction=90.0)  # Facing up
    
    # First fire should return projectile data
    projectile_data = tank.fire()
    assert projectile_data is not None
    assert len(projectile_data) == 3  # x, y, direction
    
    # Second fire should be on cooldown
    projectile_data = tank.fire()
    assert projectile_data is None


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), direction=0.0, speed=5.0)
    
    # Activate projectile
    projectile.activate((10.0, 10.0), 0.0)
    
    # Store initial position
    initial_pos = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Position should have changed
    new_pos = projectile.get_position()
    assert new_pos != initial_pos
    
    # Verify movement is in the correct direction (right along x-axis)
    assert new_pos[1] == initial_pos[1]  # y-coordinate unchanged
    assert new_pos[0] > initial_pos[0]   # x-coordinate increased


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(10.0, 10.0), direction=0.0, speed=5.0)
    
    # Activate projectile
    projectile.activate((10.0, 10.0), 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection - should return False since projectiles are far apart
    result = collision.detect(tank, [projectile])
    assert result is False


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Initial state
    assert state.is_running() is True
    assert state.get_score() == 0
    
    # Update state
    state.update()
    
    # State should remain the same after simple update
    assert state.is_running() is True
    assert state.get_score() == 0


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))