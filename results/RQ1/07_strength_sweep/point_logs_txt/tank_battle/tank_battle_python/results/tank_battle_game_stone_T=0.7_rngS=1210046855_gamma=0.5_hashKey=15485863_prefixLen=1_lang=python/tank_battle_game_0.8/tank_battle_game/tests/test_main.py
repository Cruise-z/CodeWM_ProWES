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
    """
    Test that the Game class can be initialized correctly.
    
    This test verifies that all required components are properly instantiated
    when creating a new Game object.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_returns_string():
    """
    Test that the Game.run() method returns a string.
    
    This test ensures that the core game loop method returns the expected type
    as specified in the design.
    """
    # Create a new game instance
    game = Game()
    
    # Call the run method and verify return type
    result = game.run()
    assert isinstance(result, str)


def test_tank_movement():
    """
    Test that the Tank class can move.
    
    This test verifies that the tank movement functionality exists
    and can be called without errors.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Call the move method - should not raise an exception
    tank.move()


def test_projectile_movement():
    """
    Test that the Projectile class can move.
    
    This test verifies that the projectile movement functionality exists
    and can be called without errors.
    """
    # Create a new projectile instance
    projectile = Projectile()
    
    # Call the move method - should not raise an exception
    projectile.move()


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This test verifies that the collision detection functionality exists
    and can be called without errors.
    """
    # Create a new collision instance
    collision = Collision()
    
    # Call the detect method - should not raise an exception
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update():
    """
    Test that the State class can update game state.
    
    This test verifies that the state update functionality exists
    and can be called without errors.
    """
    # Create a new state instance
    state = State()
    
    # Call the update method - should not raise an exception
    state.update()


def test_state_getters():
    """
    Test that the State class getters work correctly.
    
    This test verifies that the state management methods for retrieving
    game information work as expected.
    """
    # Create a new state instance
    state = State()
    
    # Verify initial state values
    assert state.get_score() == 0
    assert state.get_round() == 1
    assert state.is_game_over() is False
    
    # Test setting a winner
    state.set_winner("Player1")
    assert state.is_game_over() is True
    assert state.winner == "Player1"
    
    # Test resetting state
    state.reset()
    assert state.get_score() == 0
    assert state.get_round() == 1
    assert state.is_game_over() is False
    assert state.winner == ""