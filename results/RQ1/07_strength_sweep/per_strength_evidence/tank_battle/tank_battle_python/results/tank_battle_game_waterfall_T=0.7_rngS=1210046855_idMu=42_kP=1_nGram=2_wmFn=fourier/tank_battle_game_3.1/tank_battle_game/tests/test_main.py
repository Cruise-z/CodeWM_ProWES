"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized properly.
    
    This test verifies that all required components are correctly instantiated
    when creating a new Game object.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """
    Test that the Tank class can move properly.
    
    This test checks that the tank's position changes appropriately
    when the move method is called.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position changed appropriately
    assert tank.x == initial_x + 1.0 * tank.direction
    assert tank.y == initial_y


def test_projectile_creation_and_movement():
    """
    Test that Projectiles are created correctly and can move.
    
    This test ensures that projectiles are created at the correct position
    and can move as expected.
    """
    # Create a tank at a known position
    tank = Tank()
    tank.x = 100.0
    tank.y = 200.0
    
    # Fire a projectile
    projectile = Projectile(tank.x, tank.y)
    
    # Verify initial position
    assert projectile.x == 100.0
    assert projectile.y == 200.0
    
    # Move the projectile
    projectile.move()
    
    # Verify it moved correctly
    assert projectile.y == 200.0 + projectile.speed


def test_collision_detection():
    """
    Test that collision detection works correctly.
    
    This test verifies that the collision system can accurately detect
    when a tank and projectile are close enough to collide.
    """
    # Create a tank and projectile at known positions
    tank = Tank()
    tank.x = 0.0
    tank.y = 0.0
    
    projectile = Projectile(0.0, 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Verify collision detected when objects are at same position
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_management():
    """
    Test that game state can be managed properly.
    
    This test ensures that the state system can initialize, update score,
    and check game over conditions correctly.
    """
    # Create a new state instance
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    assert state.score == 1
    
    # Set game over
    state.set_game_over()
    assert state.game_over is True
    
    # Check game over condition
    assert state.is_game_over() is True
    
    # Get current score
    assert state.get_score() == 1


def test_runtime_wiring():
    """
    Test that all modules are properly wired together at runtime.
    
    This test ensures that the main components can work together
    as intended in the game's architecture.
    """
    # Create a complete game setup
    game = Game()
    
    # Verify all parts of the game are connected
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None
    
    # Test that we can access methods from all components
    # Tank methods
    tank = game.tank
    assert callable(tank.move)
    assert callable(tank.fire)
    assert callable(tank.can_fire)
    
    # Projectile methods (will be None initially, but method should exist)
    # Collision methods
    collision = game.collision
    assert callable(collision.detect)
    
    # State methods
    state = game.state
    assert callable(state.initialize)
    assert callable(state.update_score)
    assert callable(state.is_game_over)
    assert callable(state.get_score)