"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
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
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=100.0, y=100.0)
    initial_x, initial_y = tank.x, tank.y
    
    # Move the tank
    tank.move(10.0, 10.0)
    
    # Verify position changed
    assert tank.x == initial_x + 10.0
    assert tank.y == initial_y + 10.0


def test_tank_firing():
    """Test basic tank firing functionality."""
    tank = Tank()
    
    # First fire should succeed
    projectile_params = tank.fire()
    assert projectile_params is not None
    assert len(projectile_params) == 3
    
    # Second fire should fail due to cooldown
    projectile_params = tank.fire()
    assert projectile_params is None


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(x=100.0, y=100.0, direction=0.0)
    
    # Store initial position
    initial_x, initial_y = projectile.x, projectile.y
    
    # Move projectile
    projectile.move()
    
    # Verify position changed (moving right along x-axis)
    assert projectile.x > initial_x
    assert projectile.y == initial_y


def test_collision_detection():
    """Test basic collision detection between tank and projectile."""
    tank = Tank(x=100.0, y=100.0)
    projectile = Projectile(x=115.0, y=100.0, direction=0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Should detect collision (distance 15 < tank_radius + projectile_radius = 25)
    result = collision.detect_tank_projectile_collision(tank, projectile)
    assert result is True


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Create a simple tank and projectile
    tank = Tank(x=100.0, y=100.0)
    projectile = Projectile(x=115.0, y=100.0, direction=0.0)
    
    # Activate projectile
    projectile.activate(115.0, 100.0, 0.0)
    
    # Create dictionaries
    tanks = {"tank1": tank}
    projectiles = {"proj1": projectile}
    
    # Update state
    state.update(tanks, projectiles)
    
    # Score should increase due to hit
    assert state.score == 10
    
    # Projectile should be deactivated
    assert not projectile.active