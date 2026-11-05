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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class has the expected movement method."""
    tank = Tank()
    
    # Verify that the tank has a move method
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """Test that the Projectile class has the expected movement methods."""
    projectile = Projectile()
    
    # Verify that the projectile has required methods
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that the Collision class has the expected collision detection methods."""
    collision = Collision()
    
    # Verify that the collision system has required methods
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))
    
    assert hasattr(collision, 'check_tank_projectile_collision')
    assert callable(getattr(collision, 'check_tank_projectile_collision'))
    
    assert hasattr(collision, 'check_projectile_wall_collision')
    assert callable(getattr(collision, 'check_projectile_wall_collision'))


def test_state_management():
    """Test that the State class has the expected update method."""
    state = State()
    
    # Verify that the state manager has an update method
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the game has a run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_logic():
    """Test the core collision detection logic with simple cases."""
    collision = Collision()
    
    # Test tank-projectile collision detection with no collision
    tank_pos = (0.0, 0.0)
    proj_pos = (20.0, 0.0)  # Far enough apart to not collide
    
    result = collision.check_tank_projectile_collision(tank_pos, proj_pos)
    assert result is False
    
    # Test tank-projectile collision detection with collision
    tank_pos = (0.0, 0.0)
    proj_pos = (5.0, 0.0)  # Close enough to collide
    
    result = collision.check_tank_projectile_collision(tank_pos, proj_pos)
    assert result is True
    
    # Test projectile-wall collision detection - no collision
    proj_pos = (50.0, 50.0)
    boundaries = (0.0, 100.0, 0.0, 100.0)  # Within bounds
    
    result = collision.check_projectile_wall_collision(proj_pos, boundaries)
    assert result is False
    
    # Test projectile-wall collision detection - collision with left boundary
    proj_pos = (-1.0, 50.0)
    boundaries = (0.0, 100.0, 0.0, 100.0)
    
    result = collision.check_projectile_wall_collision(proj_pos, boundaries)
    assert result is True
    
    # Test projectile-wall collision detection - collision with top boundary
    proj_pos = (50.0, -1.0)
    boundaries = (0.0, 100.0, 0.0, 100.0)
    
    result = collision.check_projectile_wall_collision(proj_pos, boundaries)
    assert result is True