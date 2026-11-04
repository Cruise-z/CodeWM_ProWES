"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game protocol.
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
    
    # Verify that all required components are instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game running"


def test_tank_movement():
    """Test that the Tank class can be initialized and has movement method."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    
    # Verify initialization
    assert tank._position == (10.0, 20.0)
    assert tank._direction == 45.0
    
    # Verify that the move method exists
    assert hasattr(tank, 'move')
    # Since move is currently a stub, we just ensure it doesn't raise an exception
    tank.move()


def test_projectile_movement():
    """Test that the Projectile class can be initialized and has movement methods."""
    projectile = Projectile(position=(5.0, 15.0), velocity=(1.0, 2.0))
    
    # Verify initialization
    assert projectile._position == (5.0, 15.0)
    assert projectile._velocity == (1.0, 2.0)
    
    # Verify that the move and interact methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    
    # Since these are currently stubs, we just ensure they don't raise exceptions
    projectile.move()
    projectile.interact()


def test_collision_detection():
    """Test that the Collision class can be initialized and has detection method."""
    collision = Collision()
    
    # Verify that the detect method exists
    assert hasattr(collision, 'detect')
    
    # Since detect returns a boolean, we test that it returns a bool
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_management():
    """Test that the State class can be initialized and manages state properly."""
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    expected_initial = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert initial_state == expected_initial
    
    # Verify that update method exists and doesn't raise exceptions
    assert hasattr(state, 'update')
    state.update()
    
    # Verify that state was updated
    updated_state = state.get_state()
    assert updated_state["round"] == 2
    
    # Verify that reset method works
    assert hasattr(state, 'reset')
    state.reset()
    reset_state = state.get_state()
    assert reset_state == expected_initial