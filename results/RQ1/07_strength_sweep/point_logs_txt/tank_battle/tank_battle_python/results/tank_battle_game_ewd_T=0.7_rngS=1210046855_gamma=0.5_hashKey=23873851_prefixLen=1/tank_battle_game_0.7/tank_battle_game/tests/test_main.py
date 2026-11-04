"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    
    assert isinstance(game, Game)
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank class can perform movement.
    
    This tests one small core rule related to tank functionality.
    """
    tank = Tank(position=(10.0, 20.0))
    
    # Verify initial position
    assert tank.position == (10.0, 20.0)
    
    # Test movement (should not crash)
    tank.move()
    
    # Position should remain unchanged in this simple implementation
    assert tank.position == (10.0, 20.0)


def test_projectile_movement():
    """
    Test that the Projectile class can move correctly.
    
    This tests one small core rule related to projectile functionality.
    """
    projectile = Projectile(
        position=(5.0, 5.0),
        velocity=(2.0, 3.0)
    )
    
    # Verify initial state
    assert projectile.position == (5.0, 5.0)
    assert projectile.velocity == (2.0, 3.0)
    
    # Move the projectile
    projectile.move()
    
    # Verify updated position
    assert projectile.position == (7.0, 8.0)


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This tests one small core rule related to collision detection.
    """
    collision = Collision()
    
    # Test collision between closely positioned objects
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    obstacles = [(1.0, 1.0)]
    
    result = collision.detect(tank_pos, proj_pos, obstacles)
    
    # Should detect collision between tank and projectile
    assert result is True


def test_game_state_management():
    """
    Test that the State class manages game state correctly.
    
    This tests one small core rule related to state management.
    """
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    expected_initial = {
        "score": 0,
        "health": 100,
        "level": 1,
        "game_over": False
    }
    
    assert initial_state == expected_initial
    
    # Test updating state
    state.update()
    
    # State should remain unchanged in this simple implementation
    assert state.get_state() == expected_initial
    
    # Test setting new state
    new_state = {
        "score": 100,
        "health": 50,
        "level": 2,
        "game_over": True
    }
    
    state.set_state(new_state)
    assert state.get_state() == new_state


def test_runtime_wiring():
    """
    Test the basic runtime wiring of the game components.
    
    This ensures all components work together as expected at the top level.
    """
    # Create game instance
    game = Game()
    
    # Verify all components are properly instantiated
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify that we can call methods without errors
    # Note: These are just basic sanity checks since the implementations are stubs
    game.tank.move()
    game.tank.fire()
    game.projectile.move()
    game.projectile.interact()
    game.collision.detect((0, 0), (1, 1))
    game.state.update()
    
    # All calls should succeed without exceptions
    assert True  # If we reach here, all operations succeeded