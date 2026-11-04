"""
Protocol test for the tank battle game.

This module contains the protocol-level tests that verify
the basic runtime wiring and one small core rule of the game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Check that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank.x > initial_x
    assert tank.y == initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that projectile was created and fire flag was reset
    assert isinstance(projectile, Projectile)
    assert tank.can_fire() is False
    
    # Fire again - should return None
    projectile2 = tank.fire()
    assert projectile2 is None


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile.x > initial_x
    assert projectile.y == initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank()
    projectile = Projectile(tank.x, tank.y, 0.0)
    
    # Set projectile at same position as tank
    projectile.x = tank.x
    projectile.y = tank.y
    
    collision = Collision()
    
    # Check collision detection
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_management():
    """Test that the State class manages game state correctly."""
    state = State()
    
    # Check initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Initialize state
    state.initialize()
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    assert state.score == 1
    
    # Check game over condition
    state.game_over = True
    assert state.is_game_over() is True
    
    # Reset game over
    state.game_over = False
    assert state.is_game_over() is False


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a minimal game instance."""
    # This test ensures that all the imported modules work together correctly
    # without any circular imports or missing dependencies
    
    # Create game instance - this should not raise any exceptions
    game = Game()
    
    # Verify all components exist and are of correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Check that projectile starts as None
    assert game.projectile is None