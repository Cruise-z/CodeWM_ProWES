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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Check that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed appropriately
    assert tank.x == initial_x + 1.0 * tank.direction
    assert tank.y == initial_y


def test_projectile_creation():
    """Test that Projectiles are created with correct initial positions."""
    tank = Tank()
    projectile = Projectile(tank.x, tank.y)
    
    # Check that projectile is created with correct initial position
    assert projectile.x == tank.x
    assert projectile.y == tank.y


def test_collision_detection():
    """Test that collision detection works for a simple case."""
    tank = Tank()
    projectile = Projectile(tank.x, tank.y)
    
    # Create collision detector
    collision = Collision()
    
    # Check collision when tank and projectile are at the same position
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_updates():
    """Test that game state updates correctly."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Check initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    
    # Check updated state
    assert state.score == 10
    assert state.game_over is False
    
    # Update score to reach max
    state.update_score()
    state.update_score()
    state.update_score()
    state.update_score()
    state.update_score()
    state.update_score()
    state.update_score()
    state.update_score()
    state.update_score()
    state.update_score()
    
    # Check that game is over when max score is reached
    assert state.game_over is True


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running game components."""
    # Test that we can create all the components without error
    game = Game()
    
    # Verify all components exist and are of correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Test that individual components can be instantiated and used
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify basic functionality
    tank.move()
    assert tank.x == 0.0  # Default direction is 0.0, so no movement expected
    
    projectile.move()
    assert projectile.y == 5.0  # Default speed is 5.0
    
    # Check collision detection with same position
    result = collision.detect(tank, projectile)
    assert result is True  # Same position should always collide
    
    state.initialize()
    assert state.score == 0
    assert state.game_over is False
    
    state.update_score()
    assert state.score == 10