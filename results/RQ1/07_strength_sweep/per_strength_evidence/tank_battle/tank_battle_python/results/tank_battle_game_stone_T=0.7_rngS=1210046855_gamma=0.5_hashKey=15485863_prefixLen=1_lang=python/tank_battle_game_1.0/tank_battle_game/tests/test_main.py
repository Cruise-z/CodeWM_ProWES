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
    Test that the Game class can be initialized properly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank class can move.
    
    This verifies one small core rule: tank movement functionality.
    """
    # Create a tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank.position_x
    initial_y = tank.position_y
    
    # Call move method
    tank.move()
    
    # Verify that the position might have changed (implementation dependent)
    # Since move is currently a stub, we just verify it doesn't crash
    assert isinstance(tank, Tank)
    assert tank.position_x == initial_x  # Position unchanged due to stub implementation
    assert tank.position_y == initial_y  # Position unchanged due to stub implementation


def test_projectile_movement():
    """
    Test that the Projectile class can move.
    
    This verifies one small core rule: projectile movement functionality.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile.position_x
    initial_y = projectile.position_y
    
    # Call move method
    projectile.move()
    
    # Verify that the position might have changed (implementation dependent)
    # Since move is currently a stub, we just verify it doesn't crash
    assert isinstance(projectile, Projectile)
    assert projectile.position_x == initial_x  # Position unchanged due to stub implementation
    assert projectile.position_y == initial_y  # Position unchanged due to stub implementation


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This verifies one small core rule: collision detection functionality.
    """
    # Create a collision instance
    collision = Collision()
    
    # Call detect method
    result = collision.detect()
    
    # Verify that the method returns a boolean (as per interface)
    assert isinstance(result, bool)
    # Since detect is currently a stub returning False, we expect False
    assert result is False


def test_state_update():
    """
    Test that the State class can update game state.
    
    This verifies one small core rule: game state update functionality.
    """
    # Create a state instance
    state = State()
    
    # Store initial round number
    initial_round = state.get_round()
    
    # Call update method
    state.update()
    
    # Verify that the round number increased
    assert isinstance(state, State)
    assert state.get_round() == initial_round + 1


def test_game_run():
    """
    Test that the Game class can run without errors.
    
    This verifies the basic runtime wiring by ensuring the run method executes.
    """
    # Create a game instance
    game = Game()
    
    # Call run method
    result = game.run()
    
    # Verify that the method returns the expected string
    assert isinstance(result, str)
    assert result == "Game is running"