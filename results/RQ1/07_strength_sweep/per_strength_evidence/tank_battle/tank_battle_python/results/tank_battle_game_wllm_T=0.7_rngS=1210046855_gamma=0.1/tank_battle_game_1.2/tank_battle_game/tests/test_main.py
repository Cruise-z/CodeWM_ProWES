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
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Verify that all required components are initialized
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Store initial position
    initial_x, initial_y = tank.get_position()
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    new_x, new_y = tank.get_position()
    assert new_x > initial_x
    assert new_y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify a projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify projectile starts at tank's position
    proj_x, proj_y = projectile.get_position()
    tank_x, tank_y = tank.get_position()
    assert proj_x == tank_x
    assert proj_y == tank_y


def test_projectile_movement():
    """Test that the Projectile class moves correctly."""
    tank = Tank()
    projectile = tank.fire()
    
    # Store initial position
    initial_x, initial_y = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    new_x, new_y = projectile.get_position()
    assert new_x == initial_x
    assert new_y > initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank()
    collision = Collision()
    
    # Fire a projectile from tank
    projectile = tank.fire()
    
    # Move projectile to tank's position to create a collision
    projectile._x, projectile._y = tank.get_position()
    
    # Check for collision
    collided = collision.detect(projectile, tank)
    
    # Verify collision occurred
    assert collided is True


def test_state_updates():
    """Test that the State class can update score and check game end condition."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Check initial score
    assert state.get_score() == 0
    
    # Update score
    state.update_score(10)
    
    # Check updated score
    assert state.get_score() == 10
    
    # Check that game is not over yet
    assert state.get_game_over() is False


def test_game_run():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This test mainly ensures the runtime wiring works
    # We don't actually run the full game loop since it would be infinite
    # But we verify the method exists and doesn't throw an exception
    result = game.run()
    
    # Verify the method returns expected string
    assert result == "Game finished"