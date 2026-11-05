"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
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
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    assert game._projectile is None


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank class can fire projectiles correctly."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    assert projectile._x == 0.0
    assert projectile._y == 0.0


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile._x
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile._x == initial_x + 5.0


def test_projectile_interaction():
    """Test that the Projectile class can interact correctly."""
    projectile = Projectile(0.0, 0.0)
    
    # Move projectile far enough to deactivate
    for _ in range(25):  # Move 25 times to exceed 100.0
        projectile.move()
    
    # Verify projectile becomes inactive
    assert not projectile.is_active()


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # Move projectile close to tank (within collision distance)
    for _ in range(2):  # Move 2 times to get within 10 units
        projectile.move()
    
    # Verify collision detected
    assert collision.detect(tank, projectile)


def test_state_update():
    """Test that the State class can update correctly."""
    state = State()
    
    # Store initial data
    initial_data = state.get_data()
    
    # Update state
    state.update()
    
    # Verify state updated
    updated_data = state.get_data()
    assert updated_data["score"] == initial_data["score"] + 10
    assert updated_data["round"] == initial_data["round"] + 1
    assert updated_data["is_game_over"] == initial_data["is_game_over"]


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        assert False, "Game.run() should not raise an exception"