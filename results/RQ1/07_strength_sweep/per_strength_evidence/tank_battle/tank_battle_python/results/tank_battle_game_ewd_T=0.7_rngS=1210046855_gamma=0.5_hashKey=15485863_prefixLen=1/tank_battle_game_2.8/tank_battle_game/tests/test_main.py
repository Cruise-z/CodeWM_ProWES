"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed (simplified movement logic)
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that tank can fire a projectile."""
    tank = Tank(x=10.0, y=10.0, direction=45.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile is created with correct initial properties
    assert isinstance(projectile, Projectile)
    assert projectile.x == 10.0
    assert projectile.y == 10.0
    assert projectile.direction == 45.0


def test_projectile_movement():
    """Test basic projectile movement."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed (simplified movement logic)
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0, speed=1.0)
    
    collision_system = Collision()
    
    # Test collision detection
    result = collision_system.detect(tank, projectile)
    
    # With default collision distance of 1.0, this should be a collision
    assert result is True


def test_game_loop_elements():
    """Test that all game loop elements work together."""
    game = Game()
    
    # Test that we can access all components
    assert game.tank is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Test firing projectile
    projectile = game.tank.fire()
    assert projectile is not None
    
    # Test projectile movement
    original_x = projectile.x
    projectile.move()
    assert projectile.x > original_x


def test_state_management():
    """Test basic game state management."""
    state = State()
    
    # Test initial state
    assert state.is_game_over() is False
    assert state.get_round_number() == 1
    assert state.get_score("player") == 0
    assert state.get_score("enemy") == 0
    
    # Test modifying state
    state.add_score("player", 10)
    assert state.get_score("player") == 10
    
    state.increment_round()
    assert state.get_round_number() == 2
    
    state.set_game_over(True)
    assert state.is_game_over() is True