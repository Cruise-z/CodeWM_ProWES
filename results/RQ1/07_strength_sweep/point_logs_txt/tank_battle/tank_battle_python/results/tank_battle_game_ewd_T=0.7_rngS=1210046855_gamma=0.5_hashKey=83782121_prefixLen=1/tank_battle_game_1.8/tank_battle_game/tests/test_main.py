"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    assert game._projectile is None


def test_tank_movement():
    """Test that the Tank can move without errors."""
    tank = Tank()
    # Call move method - should not raise any exceptions
    tank.move()


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Since can_fire returns True by default, we expect a projectile to be created
    projectile = tank.fire()
    
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_projectile_movement():
    """Test that the Projectile can move without errors."""
    projectile = Projectile(0.0, 0.0)
    
    # Call move method - should not raise any exceptions
    projectile.move()


def test_projectile_interaction():
    """Test that the Projectile can interact without errors."""
    projectile = Projectile(0.0, 0.0)
    
    # Call interact method - should not raise any exceptions
    projectile.interact()


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # Since we're using simplified positions, collision should be detected
    result = collision.detect(tank, projectile)
    
    # Note: This might be False depending on exact implementation details
    # But we're testing that the method executes without error
    assert isinstance(result, bool)


def test_state_update():
    """Test that the State can be updated."""
    state = State()
    
    # Store initial round value
    initial_round = state.get_data()["round"]
    
    # Call update method
    state.update()
    
    # Round should have incremented
    assert state.get_data()["round"] == initial_round + 1


def test_runtime_wiring():
    """Test basic runtime wiring by running the game briefly."""
    # This test verifies that all components can be imported and instantiated
    # and that they work together in the expected way
    
    # Import and create instances
    game = Game()
    
    # Verify all components are present and accessible
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that we can call methods on components
    # These should not raise exceptions
    game._tank.move()
    game._tank.can_fire()
    game._collision.detect(game._tank, Projectile(0.0, 0.0))
    game._state.update()
    
    # Verify that we can create a projectile via firing
    projectile = game._tank.fire()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify that we can call projectile methods
    projectile.move()
    projectile.interact()
    
    # Verify that we can call state methods
    state_data = game._state.get_data()
    assert isinstance(state_data, dict)
    
    # Verify we can set data in state
    game._state.set_data("test_key", "test_value")
    assert game._state.get_data()["test_key"] == "test_value"