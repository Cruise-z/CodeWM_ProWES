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
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Verify all components are properly initialized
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
    
    # Verify position changed
    assert tank.x == initial_x + 1.0
    assert tank.y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created and tank is no longer ready to fire
    assert isinstance(projectile, Projectile)
    assert tank.is_firing_ready is False
    
    # Verify projectile starts at tank's position
    assert projectile.x == tank.x
    assert projectile.y == tank.y


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed according to speed
    assert projectile.y == initial_y + projectile.speed


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank()
    projectile = Projectile(tank.x, tank.y)
    
    # Set projectile to be at tank's position
    projectile.x = tank.x
    projectile.y = tank.y
    
    collision = Collision()
    
    # Verify collision detected
    assert collision.detect(projectile, tank) is True


def test_game_state_updates():
    """Test that the State class updates correctly."""
    state = State()
    
    # Verify initial state
    assert state.score == 0
    assert state.round == 1
    assert state.game_over is False
    assert state.winner == ""
    assert state.last_event == ""
    
    # Update state with hit event
    state.update("hit")
    
    # Verify score updated
    assert state.score == 10
    assert state.last_event == "hit"
    
    # Update state with tick event
    state.update("tick")
    
    # Verify tick handled without error
    assert state.last_event == "tick"
    
    # Update state with end event
    state.update("end")
    
    # Verify game over flag and winner set
    assert state.game_over is True
    assert state.winner == "Player"


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a game instance."""
    # This test ensures that all modules can be imported and connected properly
    game = Game()
    
    # Verify all dependencies are correctly wired
    assert game.tank is not None
    assert game.projectile is None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify method calls work
    assert callable(game.tank.move)
    assert callable(game.tank.fire)
    assert callable(game.projectile.move if game.projectile else None)
    assert callable(game.collision.detect)
    assert callable(game.state.update)