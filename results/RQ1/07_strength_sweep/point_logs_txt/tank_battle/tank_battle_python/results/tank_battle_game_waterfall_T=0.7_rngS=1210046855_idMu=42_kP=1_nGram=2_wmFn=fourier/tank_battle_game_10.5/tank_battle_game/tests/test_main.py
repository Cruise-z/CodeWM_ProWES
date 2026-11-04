"""
Protocol test for the tank battle game.

This module contains the automated test suite that validates
the basic runtime wiring and one small core rule of the game.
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
    
    This test ensures that all required components are correctly
    instantiated when creating a new Game object.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all expected components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """
    Test that the Tank class can move properly.
    
    This test verifies the basic movement functionality of the tank.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed appropriately
    # Since movement is forward in current direction (0.0), x should increase
    assert tank.x > initial_x
    assert tank.y == initial_y


def test_tank_firing():
    """
    Test that the Tank class can fire projectiles properly.
    
    This test ensures that firing works as expected and the fire flag is reset.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify that a projectile was created and returned
    assert isinstance(projectile, Projectile)
    assert projectile.x == tank.x
    assert projectile.y == tank.y
    assert projectile.direction == tank.direction
    
    # Verify that fire flag is reset
    assert not tank.can_fire()


def test_projectile_movement():
    """
    Test that the Projectile class can move properly.
    
    This test verifies the basic movement functionality of projectiles.
    """
    # Create a new projectile
    projectile = Projectile(0.0, 0.0, 1.0)  # Moving right
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed appropriately
    # Since speed is 2.0 and direction is 1.0, x should increase by 2.0
    assert projectile.x > initial_x
    assert projectile.y == initial_y
    assert projectile.x == initial_x + projectile.speed * projectile.direction


def test_collision_detection():
    """
    Test that the Collision class can detect collisions properly.
    
    This test ensures that collision detection logic works for simple cases.
    """
    # Create a tank and projectile
    tank = Tank()
    projectile = Projectile(tank.x + 0.5, tank.y + 0.5, 0.0)  # Close to tank
    
    # Create collision detector
    collision = Collision()
    
    # Check if collision is detected (should be true due to proximity)
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_management():
    """
    Test that the State class manages game state properly.
    
    This test ensures that game state initialization and score updating work correctly.
    """
    # Create a new state instance
    state = State()
    
    # Initialize game state
    state.initialize()
    
    # Verify initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    
    # Verify score increased
    assert state.score == 1
    
    # Check that game is not over
    assert state.is_game_over() is False


def test_runtime_wiring():
    """
    Test that the main runtime components are properly wired together.
    
    This test ensures that the fundamental components can work together as designed.
    """
    # Create a complete game setup
    game = Game()
    
    # Verify all components exist and are of correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None
    
    # Verify basic method existence
    assert hasattr(game.tank, 'move')
    assert hasattr(game.tank, 'fire')
    assert hasattr(game.projectile, 'move') if game.projectile else True
    assert hasattr(game.collision, 'detect')
    assert hasattr(game.state, 'initialize')
    assert hasattr(game.state, 'update_score')
    assert hasattr(game.state, 'is_game_over')
    assert hasattr(game.state, 'update')