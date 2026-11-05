"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and core rule functionality of the tank battle game.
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
    
    # Verify all required components are initialized
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position changed correctly
    assert tank.x == initial_x + 1.0 * tank.direction
    assert tank.y == initial_y


def test_tank_firing():
    """Test that the Tank class can fire projectiles."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created and tank state updated
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert tank.is_firing is True
    assert tank.can_fire_flag is False


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed correctly
    assert projectile.y == initial_y + projectile.speed


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(tank.x, tank.y)
    
    # Verify collision detected when close enough
    assert collision.detect(tank, projectile) is True
    
    # Move projectile away and verify no collision
    projectile.x = tank.x + collision.collision_distance + 1.0
    projectile.y = tank.y + collision.collision_distance + 1.0
    assert collision.detect(tank, projectile) is False


def test_game_state_updates():
    """Test that the State class can update game state properly."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    
    # Verify score updated and game not over yet
    assert state.score == 1
    assert state.game_over is False
    
    # Fill up to max score
    for _ in range(state.max_score - 1):
        state.update_score()
    
    # Verify game over condition
    assert state.game_over is True


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a minimal game."""
    # This test ensures that all modules can be imported and connected
    game = Game()
    
    # Verify all components are accessible
    assert game.tank is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify game can be instantiated without errors
    assert isinstance(game, Game)