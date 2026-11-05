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
    """
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """
    Test that the Tank class can perform movement.
    
    This verifies one small core rule related to tank functionality.
    """
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Call the move method - should not raise an exception
    tank.move()
    
    # Since move is currently a placeholder, we just verify it doesn't crash
    assert tank is not None


def test_projectile_movement():
    """
    Test that the Projectile class can perform movement.
    
    This verifies one small core rule related to projectile functionality.
    """
    # Create a projectile instance
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=5.0)
    
    # Call the move method - should not raise an exception
    projectile.move()
    
    # Since move is currently a placeholder, we just verify it doesn't crash
    assert projectile is not None


def test_collision_detection():
    """
    Test that the Collision class can perform collision detection.
    
    This verifies one small core rule related to collision handling.
    """
    # Create a collision instance
    collision = Collision()
    
    # Call the detect method - should not raise an exception
    result = collision.detect()
    
    # Since detect is currently a placeholder returning False, verify the result
    assert result is False


def test_state_update():
    """
    Test that the State class can update game state.
    
    This verifies one small core rule related to game state management.
    """
    # Create a state instance
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Call the update method
    state.update()
    
    # Get updated state
    updated_state = state.get_state()
    
    # Verify that score has increased
    assert updated_state["score"] == initial_state["score"] + 10
    
    # Verify that health remains unchanged
    assert updated_state["health"] == initial_state["health"]
    
    # Verify that level remains unchanged (since score < 100)
    assert updated_state["level"] == initial_state["level"]
    
    # Verify that game_over remains unchanged
    assert updated_state["game_over"] == initial_state["game_over"]
    
    # Verify that winner remains unchanged
    assert updated_state["winner"] == initial_state["winner"]


def test_game_run_method():
    """
    Test that the Game.run() method executes without errors.
    
    This verifies the basic runtime wiring by ensuring the main game loop
    can execute without throwing exceptions.
    """
    # Create a game instance
    game = Game()
    
    # Call the run method - should not raise an exception
    game.run()
    
    # Verify that the method executed without error
    assert game is not None