"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_existence():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that Tank can perform movement."""
    tank = Tank()
    # Call move method - should not raise an exception
    tank.move()
    # The move method is currently a placeholder, so no assertions needed
    # beyond ensuring it doesn't crash


def test_tank_firing():
    """Test that Tank can fire a projectile."""
    tank = Tank()
    
    # Initially, tank should not be firing
    assert tank._is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # After firing, tank should be firing
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that Projectile can move."""
    projectile = Projectile()
    # Call move method - should not raise an exception
    projectile.move()
    # The move method is currently a placeholder, so no assertions needed
    # beyond ensuring it doesn't crash


def test_projectile_interaction():
    """Test that Projectile can interact with environment."""
    projectile = Projectile()
    # Call interact method - should not raise an exception
    projectile.interact()
    # The interact method is currently a placeholder, so no assertions needed
    # beyond ensuring it doesn't crash


def test_collision_detection():
    """Test that Collision can detect collisions."""
    collision = Collision()
    # Call detect method - should not raise an exception and return a boolean
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update():
    """Test that State can update game state."""
    state = State()
    # Call update method - should not raise an exception
    state.update()
    # The update method is currently a placeholder, so no assertions needed
    # beyond ensuring it doesn't crash


def test_state_get_and_set():
    """Test that State can get and set game state."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert isinstance(initial_state, dict)
    
    # Set new state
    new_state = {"score": 100, "health": 50, "game_over": True}
    state.set_state(new_state)
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state == new_state


def test_game_run_method():
    """Test that Game can run without errors."""
    game = Game()
    # Call run method - should not raise an exception
    # Note: This test doesn't verify actual game behavior,
    # just that the method executes without crashing
    game.run()


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and running one cycle."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they can be created
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    
    # Verify they have expected methods
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))
    assert callable(getattr(collision, 'detect'))
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_state'))
    assert callable(getattr(state, 'set_state'))
    
    # Test that they can be called without error
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    collision.detect()
    state.update()
    
    # Verify state can be retrieved
    retrieved_state = state.get_state()
    assert isinstance(retrieved_state, dict)
    
    # Verify state can be set
    test_state = {"test_key": "test_value"}
    state.set_state(test_state)
    assert state.get_state() == test_state