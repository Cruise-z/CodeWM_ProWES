"""
Protocol-level test for the tank battle game.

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
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """
    Test that the Game.run() method executes without errors.
    
    This verifies the basic execution flow of the game loop.
    """
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game is running"


def test_tank_movement():
    """
    Test that the Tank class can move without errors.
    
    This verifies one small core rule: tank movement functionality.
    """
    tank = Tank()
    
    # Store original positions
    original_x = tank._x_position
    original_y = tank._y_position
    
    # Execute movement
    tank.move()
    
    # Verify positions have changed (as per current implementation)
    assert tank._x_position == original_x + 1.0
    assert tank._y_position == original_y + 1.0


def test_projectile_interaction():
    """
    Test that the Projectile class can interact without errors.
    
    This verifies one small core rule: projectile interaction functionality.
    """
    projectile = Projectile()
    
    # Initially inactive
    assert not projectile._active
    
    # Set projectile to active state
    projectile._active = True
    
    # Execute interaction
    projectile.interact()
    
    # Verify that it becomes inactive after interacting (as per current implementation)
    assert not projectile._active


def test_collision_detection():
    """
    Test that the Collision class can detect without errors.
    
    This verifies one small core rule: collision detection functionality.
    """
    collision = Collision()
    
    # Execute collision detection
    result = collision.detect()
    
    # As per current implementation, it should return False
    assert result is False


def test_state_update():
    """
    Test that the State class can update without errors.
    
    This verifies one small core rule: game state update functionality.
    """
    state = State()
    
    # Store original round number
    original_round = state._round_number
    
    # Execute state update
    state.update()
    
    # Verify round number has incremented (as per current implementation)
    assert state._round_number == original_round + 1